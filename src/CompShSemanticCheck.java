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
        String id = ctx.declaration().ID().getText();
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

    // Se já foi declarada antes, confirmar se o tipo coincide
    if (typeSystem.symbolExists(id)) {
        Type existingType = typeSystem.getSymbolType(id);
        if (declaredType != null && declaredType != existingType) {
            System.out.println("tentativa de reatribuição com tipo diferente para '" + id + "'.");
            return Type.ERROR;
        }
        // Se já existe e tipo é igual, consideramos válido
        return Type.VOID;
    }

    // Se ainda não foi declarada, TYPE é obrigatório
    if (declaredType == null) {
        System.out.println("atribuição via 'store in' requer tipo explícito.");
        return Type.ERROR;
    }

    // Adiciona à tabela de símbolos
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

        // Verificação básica de tipos (sem checar conteúdo)
        if (!typeSystem.isValidConversion(targetType, exprType)) {
            System.err.printf("Erro semântico: não é possível converter de %s para %s.%n", exprType, targetType);
            return Type.ERROR;
        }

        return targetType;
    }


    @Override
    public Type visitExprExecute(CompShParser.ExprExecuteContext ctx) {
        Type inner = visit(ctx.expr());

        // ⚠️ Corrigir: se a expressão for um ID do tipo TEXT, também é válido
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
        // Caso especial: store in
        if (ctx.expr(1) instanceof CompShParser.ExprPipeAssignementContext) {
            Type left = visit(ctx.expr(0));
            String targetVar = ((CompShParser.ExprPipeAssignementContext) ctx.expr(1)).ID().getText();
            Type targetType = typeSystem.getSymbolType(targetVar);
            
            // Verifica compatibilidade de tipos em vez de restringir a PROGRAM
            if (targetType != Type.ERROR && !typeSystem.isValidAssignment(targetType, left)) {
                System.err.printf("Erro semântico: não é possível armazenar %s em variável do tipo %s%n",
                                left, targetType);
                return Type.ERROR;
        }
        
        visit(ctx.expr(1)); // processa a atribuição
        return Type.VOID;
    }


    Type left = visit(ctx.expr(0));
    Type right = visit(ctx.expr(1));

    // Permitir exceções (como NL | stdout)
    boolean rightIsOutput =
        ctx.expr(1) instanceof CompShParser.ExprStdoutContext ||
        ctx.expr(1) instanceof CompShParser.ExprStderrContext ||
        ctx.expr(1) instanceof CompShParser.ExprNLContext ||
        ctx.expr(1) instanceof CompShParser.ExprStdinContext;

    // Verificação do lado esquerdo
    if (left != Type.PROGRAM && !(left == Type.TEXT && rightIsOutput)) {
        System.err.println("Erro semântico: lado esquerdo do pipe tem de ser 'program'.");
        return Type.ERROR;
    }

    // Verificação do lado direito
    if (!rightIsOutput && right != Type.TEXT && right != Type.VOID) {
        System.err.printf("Erro semântico: lado direito inválido no pipe: %s%n", right);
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
    @Override public Type visitExprParen(CompShParser.ExprParenContext ctx) { return visit(ctx.expr()); }
    @Override public Type visitExprNL(CompShParser.ExprNLContext ctx)         { return Type.TEXT; }
}
