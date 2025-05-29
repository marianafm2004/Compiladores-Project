import org.antlr.v4.runtime.tree.*;
import org.antlr.v4.runtime.ParserRuleContext;

public class CompShSemanticCheck extends CompShBaseVisitor<Type> {
    private final TypeSystem typeSystem = new TypeSystem();

    public TypeSystem getTypeSystem() {
        return typeSystem;
    }

    @Override
    public Type visitProgram(CompShParser.ProgramContext ctx) {
        for (var stat : ctx.stat()) {
            Type t = visit(stat);
            if (t == Type.ERROR) return Type.ERROR;
        }
        return Type.VOID;
    }

    @Override
    public Type visitStatDeclaration(CompShParser.StatDeclarationContext ctx) {
        String id = ctx.declaration().ID(0).getText();
        Type declaredType = Type.fromString(ctx.declaration().TYPE().getText());

        if (typeSystem.symbolExists(id)) {
            System.err.println("Erro semântico: variável '" + id + "' já foi declarada.");
            return Type.ERROR;
        }

        typeSystem.addSymbol(id, declaredType);
        return Type.VOID;
    }

    @Override
    public Type visitExprPipeAssignement(CompShParser.ExprPipeAssignementContext ctx) {
        String id = ctx.ID().getText();
        Type declaredType = ctx.TYPE() != null ? Type.fromString(ctx.TYPE().getText()) : null;

        if (typeSystem.symbolExists(id)) {
            Type existingType = typeSystem.getSymbolType(id);
            if (declaredType != null && declaredType != existingType) {
                System.out.println("tentativa de reatribuição com tipo diferente para '" + id + "'.");
                return Type.ERROR;
            }
            return Type.VOID;
        }

        if (declaredType == null) {
            System.out.println("atribuição via 'store in' requer tipo explícito.");
            return Type.ERROR;
        }

        typeSystem.addSymbol(id, declaredType);
        return Type.VOID;
    }

    @Override public Type visitExprStr(CompShParser.ExprStrContext ctx)     { return Type.TEXT; }
    @Override public Type visitExprInt(CompShParser.ExprIntContext ctx)     { return Type.INTEGER; }
    @Override public Type visitExprFloat(CompShParser.ExprFloatContext ctx) { return Type.REAL; }

    @Override
    public Type visitExprId(CompShParser.ExprIdContext ctx) {
        String id = ctx.getText();
        if (!typeSystem.symbolExists(id)) {
            System.err.println("Erro semântico: variável '" + id + "' não foi declarada.");
            return Type.ERROR;
        }
        return typeSystem.getSymbolType(id);
    }

    @Override
    public Type visitExprTypeCast(CompShParser.ExprTypeCastContext ctx) {
        Type targetType = Type.fromString(ctx.TYPE().getText());
        Type exprType = visit(ctx.expr());

        if (!typeSystem.isValidConversion(targetType, exprType)) {
            System.err.printf("Erro semântico: não é possível converter de %s para %s.%n", exprType, targetType);
            return Type.ERROR;
        }

        return targetType;
    }

    @Override
    public Type visitExprExecute(CompShParser.ExprExecuteContext ctx) {
        Type inner = visit(ctx.expr(0));

        if (inner != Type.TEXT) {
            System.err.println("Erro semântico: execução (!) requer texto.");
            return Type.ERROR;
        }

        return Type.PROGRAM;
    }

    @Override
    public Type visitExprExecuteIsh(CompShParser.ExprExecuteIshContext ctx) {
        Type inner = visit(ctx.expr());

        if (inner != Type.TEXT) {
            System.err.println("Erro semântico: execução ISH (!!) requer texto.");
            return Type.ERROR;
        }

        return Type.PROGRAM;
    }

    @Override
    public Type visitExprPipe(CompShParser.ExprPipeContext ctx) {
        Type left = visit(ctx.expr(0));
        Type right = visit(ctx.expr(1));

        boolean rightIsOutput =
            ctx.expr(1) instanceof CompShParser.ExprStdoutContext ||
            ctx.expr(1) instanceof CompShParser.ExprStderrContext ||
            ctx.expr(1) instanceof CompShParser.ExprNLContext ||
            ctx.expr(1) instanceof CompShParser.ExprStdinContext ||
            ctx.expr(1) instanceof CompShParser.ExprPipeAssignementContext;

        boolean pipeContinua =
            ctx.expr(1) instanceof CompShParser.ExprPipeContext;

        if (left != Type.PROGRAM && !(left == Type.TEXT && rightIsOutput)) {
            System.err.println("Erro semântico: lado esquerdo do pipe tem de ser 'program'.");
            return Type.ERROR;
        }

        if (!rightIsOutput && right != Type.TEXT && right != Type.VOID && !pipeContinua) {
            System.err.printf("Erro semântico: lado direito do pipe não aceita valor de entrada.%n");
            return Type.ERROR;
        }

        return Type.VOID;
    }


    @Override
    public Type visitExprPlusMinus(CompShParser.ExprPlusMinusContext ctx) {
        Type left = visit(ctx.expr(0));
        Type right = visit(ctx.expr(1));
        String op = ctx.op.getText();

        Type result = typeSystem.checkBinaryOperation(left, op, right);
        if (result == Type.ERROR) {
            System.err.printf("Erro semântico: operação '%s' inválida entre %s e %s.%n", op, left, right);
        }

        return result;
    }

    @Override
    public Type visitExprMulDiv(CompShParser.ExprMulDivContext ctx) {
        Type left = visit(ctx.expr(0));
        Type right = visit(ctx.expr(1));
        String op = ctx.op.getText();

        Type result = typeSystem.checkBinaryOperation(left, op, right);
        if (result == Type.ERROR) {
            System.err.printf("Erro semântico: operação '%s' inválida entre %s e %s.%n", op, left, right);
        }

        return result;
    }

    @Override public Type visitExprUnary(CompShParser.ExprUnaryContext ctx) {
        return visit(ctx.expr());
    }

    @Override public Type visitExprStdout(CompShParser.ExprStdoutContext ctx) { return Type.TEXT; }
    @Override public Type visitExprStderr(CompShParser.ExprStderrContext ctx) { return Type.TEXT; }
    @Override public Type visitExprStdin(CompShParser.ExprStdinContext ctx)   { return Type.TEXT; }
    @Override public Type visitExprParens(CompShParser.ExprParensContext ctx) { return visit(ctx.expr()); }
    @Override public Type visitExprNL(CompShParser.ExprNLContext ctx)         { return Type.TEXT; }

    @Override public Type visitExprBoolTrue(CompShParser.ExprBoolTrueContext ctx) { return Type.BOOLEAN; }
    @Override public Type visitExprBoolFalse(CompShParser.ExprBoolFalseContext ctx) { return Type.BOOLEAN; }

    @Override
    public Type visitExprRelational(CompShParser.ExprRelationalContext ctx) {
        Type left = visit(ctx.expr(0));
        Type right = visit(ctx.expr(1));
        String op = ctx.op.getText();

        if (op.equals("=") || op.equals("/=")) {
            if (left != right) {
                System.err.println("Erro semântico: comparação de igualdade requer operandos do mesmo tipo.");
                return Type.ERROR;
            }
        } else {
            if (!left.isNumeric() || !right.isNumeric()) {
                System.err.println("Erro semântico: comparações de ordem só são válidas para valores numéricos.");
                return Type.ERROR;
            }
        }

        return Type.BOOLEAN;
    }


    @Override
    public Type visitExprAndOr(CompShParser.ExprAndOrContext ctx) {
        Type left = visit(ctx.expr(0));
        Type right = visit(ctx.expr(1));

        if (left != Type.BOOLEAN || right != Type.BOOLEAN) {
            System.err.println("Erro semântico: operadores 'and' e 'or' só aceitam valores booleanos.");
            return Type.ERROR;
        }

        return Type.BOOLEAN;
    }

    @Override
    public Type visitStatIf(CompShParser.StatIfContext ctx) {
        var ifCtx = ctx.if_(); // acede à sub-regra 'if'

        Type condType = visit(ifCtx.expr());
        if (condType != Type.BOOLEAN) {
            System.err.println("Erro semântico: expressão condicional (if) requer valor booleano.");
            return Type.ERROR;
        }

        // visita o bloco do 'then'
        for (var stat : ifCtx.preStats.stat()) {
            if (visit(stat) == Type.ERROR) return Type.ERROR;
        }

        // visita o bloco do 'else', se existir
        if (ifCtx.postStats != null) {
            for (var stat : ifCtx.postStats.stat()) {
                if (visit(stat) == Type.ERROR) return Type.ERROR;
            }
        }

        return Type.VOID;
    }   

    @Override
    public Type visitLoopHead(CompShParser.LoopHeadContext ctx) {
        Type cond = visit(ctx.expr());
        if (cond != Type.BOOLEAN) {
            System.err.println("Erro semântico: condição do loop 'while' requer valor booleano.");
            return Type.ERROR;
        }

        for (var s : ctx.stat()) {
            if (visit(s) == Type.ERROR) return Type.ERROR;
        }

        return Type.VOID;
    }

    @Override
    public Type visitLoopTail(CompShParser.LoopTailContext ctx) {
        Type cond = visit(ctx.expr());
        if (cond != Type.BOOLEAN) {
            System.err.println("Erro semântico: condição do loop 'until' requer valor booleano.");
            return Type.ERROR;
        }

        for (var s : ctx.stat()) {
            if (visit(s) == Type.ERROR) return Type.ERROR;
        }

        return Type.VOID;
    }

    @Override
    public Type visitLoopMiddle(CompShParser.LoopMiddleContext ctx) {
        Type cond = visit(ctx.expr());
        if (cond != Type.BOOLEAN) {
            System.err.println("Erro semântico: condição do loop intermédio requer valor booleano.");
            return Type.ERROR;
        }

        for (var s : ctx.preStats.stat()) {
            if (visit(s) == Type.ERROR) return Type.ERROR;
        }
        for (var s : ctx.postStats.stat()) {
            if (visit(s) == Type.ERROR) return Type.ERROR;
        }

        return Type.VOID;
    }

    


}
