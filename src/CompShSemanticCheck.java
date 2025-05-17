import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.util.HashMap;
import java.util.Map;

public class CompShSemanticCheck extends CompShBaseVisitor<Value> {
    private Map<String, Value> symbolTable = new HashMap<>();
    private boolean hasErrors = false;
    
    @Override
    public Value visitProgram(CompShParser.ProgramContext ctx) {
        // Visita todas as declarações primeiro
        for (CompShParser.StatContext stat : ctx.stat()) {
            if (stat.getChild(0) instanceof CompShParser.DeclarationContext) {
                visitDeclaration((CompShParser.DeclarationContext) stat.getChild(0));
            }
        }
        
        // Depois visita o resto
        for (CompShParser.StatContext stat : ctx.stat()) {
            if (!(stat.getChild(0) instanceof CompShParser.DeclarationContext)) {
                visit(stat);
            }
        }
        return null;
    }
    
    @Override
    public Value visitDeclaration(CompShParser.DeclarationContext ctx) {
        String varName = ctx.ID().getText();
        String type = ctx.TYPE().getText().toLowerCase();
        
        if (symbolTable.containsKey(varName)) {
            error(ctx.ID().getSymbol(), "Variável '" + varName + "' já declarada");
            return null;
        }
        
        symbolTable.put(varName, new Value(type, null));
        return null;
    }
    
    @Override
    public Value visitAssignmentDefault(CompShParser.AssignmentDefaultContext ctx) {
        String varName = ctx.ID().getText();
        
        if (!symbolTable.containsKey(varName)) {
            error(ctx.ID().getSymbol(), "Variável '" + varName + "' não declarada");
            return null;
        }
        
        return null;
    }
    
    @Override
    public Value visitAssignmentDeclare(CompShParser.AssignmentDeclareContext ctx) {
        String varName = ctx.ID().getText();
        String type = ctx.TYPE().getText().toLowerCase();
        
        if (symbolTable.containsKey(varName)) {
            error(ctx.ID().getSymbol(), "Variável '" + varName + "' já declarada");
            return null;
        }
        
        symbolTable.put(varName, new Value(type, null));
        return null;
    }
    
    @Override
    public Value visitExprUnary(CompShParser.ExprUnaryContext ctx) {
        Value exprValue = visit(ctx.expr());
        
        if (!exprValue.isNumeric()) {
            error(ctx.sign, "Operador unário aplicado a tipo não numérico");
            return null;
        }
        
        return exprValue;
    }
    
    @Override
    public Value visitExprMulDiv(CompShParser.ExprMulDivContext ctx) {
        Value left = visit(ctx.expr(0));
        Value right = visit(ctx.expr(1));
        
        if (!left.isNumeric()) {
            error(ctx.op, "Operando esquerdo deve ser numérico");
            return null;
        }
        
        if (!right.isNumeric()) {
            error(ctx.op, "Operando direito deve ser numérico");
            return null;
        }
        
        // Se algum for real, o resultado é real
        String resultType = (left.type.equals("real") || right.type.equals("real")) ? "real" : "integer";
        return new Value(resultType, null);
    }
    
    
    @Override
    public Value visitExprPlusMinus(CompShParser.ExprPlusMinusContext ctx) {
        Value left = visit(ctx.expr(0));
        Value right = visit(ctx.expr(1));


        if (left == null) {
            error(ctx.expr(0).start, "Expressão inválida no lado esquerdo da operação");
            return null;
        }
        if (right == null) {
            error(ctx.expr(1).start, "Expressão inválida no lado direito da operação");
            return null;
        }
        
        // Verificação explícita para operações com programas
        if (left.isProgram() || right.isProgram()) {
            error(ctx.op, "Não é possível realizar operações com programas");
            return null;
        }
    
        String op = ctx.op.getText();
    
        // Caso válido: concatenação de strings
        if (op.equals("+") && left.isText() && right.isText()) {
            return new Value("text", null);
        }
    
        // Caso inválido: mistura de tipos
        if ((left.isText() && !right.isText()) || (!left.isText() && right.isText())) {
            error(ctx.op, "Operação inválida entre " + left.getTypeName() + " e " + right.getTypeName());
            return null;
        }
    
        // Verificação para operadores numéricos
        if (!left.isNumeric() || !right.isNumeric()) {
            error(ctx.op, "Operandos devem ser ambos numéricos");
            return null;
        }
    
        return new Value(left.type.equals("real") || right.type.equals("real") ? "real" : "integer", null);
    }
    
    
    
    @Override
    public Value visitExprExecute(CompShParser.ExprExecuteContext ctx) {
        Value expr = visit(ctx.expr());

        if (expr == null) return null;

        if (!expr.isText() && !expr.isProgram()) {
            error(ctx.expr().start, "Só é possível executar expressões do tipo 'text' ou 'program'");
            return null;
        }

        return new Value("program", null);
    }

    @Override
    public Value visitExprStr(CompShParser.ExprStrContext ctx) {
        return new Value("text", ctx.STRING().getText());
    }

    @Override
    public Value visitExprInt(CompShParser.ExprIntContext ctx) {
        return new Value("integer", Integer.parseInt(ctx.INT().getText()));
    }

    @Override
    public Value visitExprFloat(CompShParser.ExprFloatContext ctx) {
        return new Value("real", Float.parseFloat(ctx.FLOAT().getText()));
    }

    @Override
    public Value visitExprConvert(CompShParser.ExprConvertContext ctx) {
        Value expr = visit(ctx.expr());
        if (expr == null) return null;

        String targetType = ctx.TYPE().getText().toLowerCase();
        String sourceType = expr.type;

        if (targetType.equals("integer")) {
            if (!sourceType.equals("text") && !sourceType.equals("real")) {
                error(ctx.TYPE().getSymbol(), "Não é possível converter de " + sourceType + " para integer");
                return null;
            }
        } else if (targetType.equals("real")) {
            if (!sourceType.equals("text") && !sourceType.equals("integer")) {
                error(ctx.TYPE().getSymbol(), "Não é possível converter de " + sourceType + " para real");
                return null;
            }
        } else if (targetType.equals("text")) {
            return new Value("text", null);
        } else if (targetType.equals("program")) {
            error(ctx.TYPE().getSymbol(), "Não é possível converter para program");
            return null;
        }

        return new Value(targetType, null);
    }

    @Override
    public Value visitExprPipeExpr(CompShParser.ExprPipeExprContext ctx) {
        Value left = visit(ctx.expr(0));
        Value right = visit(ctx.expr(1));
    
        if (left == null || right == null) return null;
    
        if (!left.isProgram()) {
            error(ctx.expr(0).start, "Pipe só pode ser aplicado a expressões do tipo 'program' (esquerda)");
            return null;
        }
    
        // Verificação que o lado direito é uma expressão que ativa canal de entrada válido
        if (!isInputActiveExpr(right)) {
            error(ctx.expr(1).start, "Depois do pipe só podem aparecer expressões com canal de entrada ativo (stdin, stdout, stderr, ou variável atribuível)");
            return null;
        }
    
        return new Value("program", null);
    }
    

    
    @Override
    public Value visitExprId(CompShParser.ExprIdContext ctx) {
        String varName = ctx.ID().getText();
        if (!symbolTable.containsKey(varName)) {
            error(ctx.ID().getSymbol(), "Variável '" + varName + "' não declarada");
            return null;
        }
        return symbolTable.get(varName);
    }
    

    
    private void error(Token token, String message) {
        int line = token.getLine();
        int column = token.getCharPositionInLine();
        System.err.printf("Erro semântico na linha %d:%d - %s%n", line, column, message);
        hasErrors = true;
    }
    
    public boolean hasErrors() {
        return hasErrors;
    }

    private boolean isInputActiveExpr(Value val) {
 
        return val != null && (val.isProgram() || val.isText() || val.isNumeric());
    }
    
    @Override
    public Value visitInput(CompShParser.InputContext ctx) {
        String inputChannel = ctx.getText(); // Vai ser algo como "stdin" "stdin" + texto

        // Verifica que o canal é 'stdin'
        if (!inputChannel.startsWith("stdin")) {
            error(ctx.getStart(), "Leitura só pode ser feita a partir de 'stdin'");
            return null;
        }

        return new Value("text", null);
    }

   
    @Override
    public Value visitExprPipeOutput(CompShParser.ExprPipeOutputContext ctx) {
        Value left = visit(ctx.expr());
        if (left == null) return null;
    
        if (!left.isProgram()) {
            error(ctx.expr().start, "Pipe só pode ser aplicado a expressões do tipo 'program' (esquerda)");
            return null;
        }
    
        if (ctx.channel() == null) {
            error(ctx.getStart(), "Canal de saída esperado");
            return null;
        }
    
        String canal = ctx.channel().getText();
        if (!canal.equals("stdout") && !canal.equals("stderr")) {
            error(ctx.channel().getStart(), "Canal de saída deve ser 'stdout' ou 'stderr'");
            return null;
        }
    
        return new Value("program", null);
    }
    


} 