import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeProperty;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.TerminalNode;
import java.util.HashMap;
import java.util.Map;

public class CompShSemanticCheck extends CompShBaseVisitor<Void> {
    private final ParseTreeProperty<String> types = new ParseTreeProperty<>();
    private final Map<String, String> symbolTable = new HashMap<>();
    private boolean hasErrors = false;

    // Helper methods (mantidos os mesmos)
    private void error(ParserRuleContext ctx, String message) {
        System.err.println("Error at line " + ctx.start.getLine() + ": " + message);
        hasErrors = true;
    }

    private boolean isNumericType(String type) {
        return type.equals("integer") || type.equals("real");
    }

    private boolean isTextType(String type) {
        return type.equals("text");
    }

    private boolean isProgramType(String type) {
        return type.equals("program");
    }

    // Override visitor methods for semantic checks
    @Override
    public Void visitDeclaration(CompShParser.DeclarationContext ctx) {
        String id = ctx.ID().getText();
        String type = ctx.TYPE().getText().toLowerCase();
        
        if (symbolTable.containsKey(id)) {
            error(ctx, "Variable '" + id + "' already declared");
        } else {
            symbolTable.put(id, type);
            types.put(ctx, type);
        }
        return null;
    }

    @Override
    public Void visitAssignmentDeclare(CompShParser.AssignmentDeclareContext ctx) {
        String id = ctx.ID().getText();
        String declaredType = ctx.TYPE().getText().toLowerCase();
        
        // Para AssignmentDeclare, apenas declaramos a variável sem atribuição de valor
        if (symbolTable.containsKey(id)) {
            error(ctx, "Variable '" + id + "' already declared");
        } else {
            symbolTable.put(id, declaredType);
        }
        return null;
    }

    @Override
    public Void visitAssignmentExpr(CompShParser.AssignmentExprContext ctx) {
        String id = ctx.ID().getText();
        visit(ctx.expr());
        String exprType = types.get(ctx.expr());
        
        if (!symbolTable.containsKey(id)) {
            error(ctx, "Variable '" + id + "' not declared");
            return null;
        }
        
        String varType = symbolTable.get(id);
        
        if (!varType.equals(exprType)) {
            if (!(isNumericType(varType) && isNumericType(exprType))) {
                error(ctx, "Type mismatch in assignment: cannot assign " + exprType + " to " + varType);
            }
        }
        return null;
    }

    @Override
    public Void visitExprInt(CompShParser.ExprIntContext ctx) {
        types.put(ctx, "integer");
        return null;
    }

    @Override
    public Void visitExprFloat(CompShParser.ExprFloatContext ctx) {
        types.put(ctx, "real");
        return null;
    }

    @Override
    public Void visitExprStr(CompShParser.ExprStrContext ctx) {
        types.put(ctx, "text");
        return null;
    }

    @Override
    public Void visitExprId(CompShParser.ExprIdContext ctx) {
        String id = ctx.ID().getText();
        
        if (!symbolTable.containsKey(id)) {
            error(ctx, "Variable '" + id + "' not declared");
            types.put(ctx, "error");
        } else {
            types.put(ctx, symbolTable.get(id));
        }
        return null;
    }

    @Override
    public Void visitExprUnary(CompShParser.ExprUnaryContext ctx) {
        visit(ctx.expr());
        String exprType = types.get(ctx.expr());
        
        if (!isNumericType(exprType)) {
            error(ctx, "Unary operator '" + ctx.sign.getText() + "' requires numeric operand");
            types.put(ctx, "error");
        } else {
            types.put(ctx, exprType);
        }
        return null;
    }

    @Override
    public Void visitExprMulDiv(CompShParser.ExprMulDivContext ctx) {
        visit(ctx.expr(0));
        visit(ctx.expr(1));
        String leftType = types.get(ctx.expr(0));
        String rightType = types.get(ctx.expr(1));
        
        if (!isNumericType(leftType) || !isNumericType(rightType)) {
            error(ctx, "Operator '" + ctx.op.getText() + "' requires numeric operands");
            types.put(ctx, "error");
        } else {
            // If either is real, result is real
            types.put(ctx, leftType.equals("real") || rightType.equals("real") ? "real" : "integer");
        }
        return null;
    }

    @Override
    public Void visitExprPlusMinus(CompShParser.ExprPlusMinusContext ctx) {
        visit(ctx.expr(0));
        visit(ctx.expr(1));
        String leftType = types.get(ctx.expr(0));
        String rightType = types.get(ctx.expr(1));

        if (isProgramType(leftType) || isProgramType(rightType)) {
            error(ctx, "Cannot perform arithmetic operations with program type");
            types.put(ctx, "error");
            return null;
        }
            
        if (leftType.equals("text") || rightType.equals("text")) {
            // Only allow text concatenation with +
            if (ctx.op.getText().equals("+") && (leftType.equals("text") || rightType.equals("text"))) {
                types.put(ctx, "text");
            } else {
                error(ctx, "Operator '" + ctx.op.getText() + "' cannot be applied to text");
                types.put(ctx, "error");
            }
        } else if (!isNumericType(leftType) || !isNumericType(rightType)) {
            error(ctx, "Operator '" + ctx.op.getText() + "' requires numeric operands");
            types.put(ctx, "error");
        } else {
            // If either is real, result is real
            types.put(ctx, leftType.equals("real") || rightType.equals("real") ? "real" : "integer");
        }
        return null;
    }

    @Override
    public Void visitExprConvert(CompShParser.ExprConvertContext ctx) {
        visit(ctx.expr());
        String targetType = ctx.TYPE().getText().toLowerCase();
        String sourceType = types.get(ctx.expr());

        if (sourceType == null) {
            throw new RuntimeException("Tipo não encontrado para a expressão: " + ctx.expr().getText());
        }
        
        // Check valid type conversions
        if (targetType.equals("integer")) {
            if (!sourceType.equals("text") && !sourceType.equals("real") && !sourceType.equals("integer")) {
                error(ctx, "Cannot convert from " + sourceType + " to integer");
            }
        } else if (targetType.equals("real")) {
            if (!sourceType.equals("text") && !sourceType.equals("real") && !sourceType.equals("integer")) {
                error(ctx, "Cannot convert from " + sourceType + " to real");
            }
        } else if (targetType.equals("text")) {
            // Can convert from anything to text
        } else {
            error(ctx, "Invalid target type for conversion: " + targetType);
        }
        
        types.put(ctx, targetType);
        return null;
    }

    @Override
    public Void visitExprExecute(CompShParser.ExprExecuteContext ctx) {
        visit(ctx.expr());
        String exprType = types.get(ctx.expr());
        
        if (!exprType.equals("text")) {
            error(ctx, "Program execution requires a text expression (command)");
        }
        
        types.put(ctx, "program");
        return null;
    }

    @Override
    public Void visitExprPipeExpr(CompShParser.ExprPipeExprContext ctx) {
        visit(ctx.expr(0));
        visit(ctx.expr(1));
        String leftType = types.get(ctx.expr(0));
        String channel = ctx.channel() != null ? ctx.channel().getText() : null;
        String rightType = types.get(ctx.expr(1));
        
        checkPipeSemantics(ctx, leftType, channel, rightType);
        return null;
    }

    @Override
    public Void visitExprPipeAssignment(CompShParser.ExprPipeAssignmentContext ctx) {
        visit(ctx.expr());
        String leftType = types.get(ctx.expr());
        String channel = ctx.channel() != null ? ctx.channel().getText() : null;
        
        // For assignment, we need to check if the left side is compatible with the channel
        if (channel != null) {
            if (isProgramType(leftType)) {
                // Valid program channels: | (stdout), & (stderr), ? (exit value)
                if (!channel.equals("|") && !channel.equals("&") && !channel.equals("?")) {
                    error(ctx, "Invalid channel '" + channel + "' for program type");
                }
            } else {
                error(ctx, "Channel selection only allowed for program types");
            }
        } else {
            // No channel - direct assignment
            if (!leftType.equals("text") && !leftType.equals("integer") && !leftType.equals("real")) {
                error(ctx, "Cannot assign from type " + leftType);
            }
        }
        return null;
    }

    @Override
    public Void visitExprPipeOutput(CompShParser.ExprPipeOutputContext ctx) {
        visit(ctx.expr());
        String leftType = types.get(ctx.expr());
        String output = ctx.output().getText();
        
        if (isProgramType(leftType)) {
            // Programas podem ser piped diretamente para stdout/stderr
            if (output.equals("stdout") || output.equals("stderr")) {
                return null;  // Válido
            }
            error(ctx, "Program output must be to stdout or stderr");
        } else if (!leftType.equals("text") && !leftType.equals("integer") && !leftType.equals("real")) {
            error(ctx, "Cannot output type " + leftType);
        }
        return null;
    }

    @Override
    public Void visitPipePrograma(CompShParser.PipeProgramaContext ctx) {
        visit(ctx.program_expr());
        String leftType = types.get(ctx.program_expr());
        String channel = ctx.channel() != null ? ctx.channel().getText() : null;
        
        if (!isProgramType(leftType)) {
            error(ctx, "Pipe with channel selection requires program type on left side");
            return null;
        }
        
        if (channel == null) {
            error(ctx, "Pipe with program requires channel selection");
            return null;
        }
        
        // Check valid channels for program type
        if (!channel.equals("|") && !channel.equals("&") && !channel.equals("?")) {
            error(ctx, "Invalid channel '" + channel + "' for program type");
        }
        return null;
    }

    @Override
    public Void visitExprPipeInputOuput(CompShParser.ExprPipeInputOuputContext ctx) {
        visit(ctx.input());
        String inputType = types.get(ctx.input());
        visit(ctx.output());
        
        if (!inputType.equals("text")) {
            error(ctx, "Input expression must be of type text");
        }
        return null;
    }

    @Override
    public Void visitExprPipeInputCast(CompShParser.ExprPipeInputCastContext ctx) {
        visit(ctx.input()); // Garante que visitamos 'stdin "..."'
        types.put(ctx, "text"); // O resultado de input é sempre texto
        return null;
    }

    @Override
    public Void visitStdin(CompShParser.StdinContext ctx) {
        types.put(ctx, "text");
        return null;
    }

    @Override
    public Void visitStdout(CompShParser.StdoutContext ctx) {
        // Output nodes don't have a type themselves
        return null;
    }

    @Override
    public Void visitStderr(CompShParser.StderrContext ctx) {
        // Output nodes don't have a type themselves
        return null;
    }

    private void checkPipeSemantics(ParserRuleContext ctx, String leftType, String channel, String rightType) {
        if (channel != null) {
            // Verificação para pipes com canal explícito (|, &, ?)
            if (isProgramType(leftType)) {
                // Canais válidos para programas: stdout (|), stderr (&), exit value (?)
                if (!channel.equals("|") && !channel.equals("&") && !channel.equals("?")) {
                    error(ctx, "Invalid channel '" + channel + "' for program type");
                }
            } else {
                error(ctx, "Channel selection only allowed for program types");
            }
        } else {
            // Verificação para pipes sem canal explícito
            if (isProgramType(leftType)) {
                // Programas podem ser piped para:
                // 1. stdout/stderr diretamente
                // 2. Variáveis inteiras (para exit code)
                String destination = ctx.getChild(2).getText();
                if (destination.equals("stdout") || destination.equals("stderr")) {
                    // Saída direta válida
                    return;
                } else if (symbolTable.containsKey(destination) && symbolTable.get(destination).equals("integer")) {
                    // Pipe para variável inteira válido
                    return;
                }
                error(ctx, "Program output must be piped to stdout, stderr or integer variables");
            } else if (leftType.equals("text") && !rightType.equals("text")) {
                error(ctx, "Cannot pipe text to non-text type");
            } else if (isNumericType(leftType) && !isNumericType(rightType)) {
                error(ctx, "Cannot pipe numeric to non-numeric type");
            }
        }
    }

    public boolean hasErrors() {
        return hasErrors;
    }
}
