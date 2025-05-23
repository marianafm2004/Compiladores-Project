import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import org.stringtemplate.v4.ST;
import org.stringtemplate.v4.STGroup;
import org.stringtemplate.v4.STGroupFile;


@SuppressWarnings("CheckReturnValue")
public class VisitorStringTemplate extends CompShBaseVisitor<ST> {

    private STGroup allTemplates = new STGroupFile("java.stg");

    private int varCount = 0;

    private String newVarName() {
        varCount++;
        return "v" + varCount;
    }

    private String pipeVar;

    @Override public ST visitProgram(CompShParser.ProgramContext ctx) {
        ST res = allTemplates.getInstanceOf("main");
        res.add("name", "Output");
        if (ctx.stat() != null) {
            for(CompShParser.StatContext stat: ctx.stat())
                res.add("stat", visit(stat));
        }
        return res;
    }

    // CORRIGIR !!!!!!!!!!!!!!!!!!!!!!!!
// guarda variáveis declaradas
    Set<String> declaredVars = new HashSet<>();

    @Override
    public ST visitStatDeclaration(CompShParser.StatDeclarationContext ctx) {
        ST res = allTemplates.getInstanceOf("statDeclaration");

        String id = ctx.declaration().ID().getText();
        String type = ctx.declaration().TYPE().getText();
        String mappedType = mapType(type);

        declaredVars.add(id);

        res.add("ID", id);
        res.add("TYPE", mappedType);

        return res;
    }

    @Override
    public ST visitStatExpr(CompShParser.StatExprContext ctx) {
        return visit(ctx.expr());
    }


    @Override public ST visitDeclaration(CompShParser.DeclarationContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override
    public ST visitExprParen(CompShParser.ExprParenContext ctx) {
        ST res = allTemplates.getInstanceOf("exprParen");

        ST inner = visit(ctx.expr());
        res.add("expr", inner);

        ctx.varName = ctx.expr().varName;

        return res;
    }


    @Override public ST visitExprInt(CompShParser.ExprIntContext ctx) {
        ST res = allTemplates.getInstanceOf("decl");
        ctx.varName = newVarName();
        res.add("type", "Integer");
        res.add("var", ctx.varName);
        res.add("value", ctx.INT().getText());
        return res;
    }

    @Override public ST visitExprFloat(CompShParser.ExprFloatContext ctx) {
        ST res = allTemplates.getInstanceOf("decl");
        ctx.varName = newVarName();
        res.add("type", "Double");
        res.add("var", ctx.varName);
        res.add("value", ctx.FLOAT().getText());
        return res;
    }

    @Override public ST visitExprStderr(CompShParser.ExprStderrContext ctx) {
        ST res = allTemplates.getInstanceOf("printStderr");

        res.add("value", pipeVar);
        return res;
    }

    @Override 
    public ST visitExprPipe(CompShParser.ExprPipeContext ctx) {
        ST leftExpr = visit(ctx.expr(0));
        String leftVar = ctx.expr(0).varName;
        pipeVar = leftVar;

        ST rightExpr = visit(ctx.expr(1));
        String rightVar = ctx.expr(1).varName;

        // Se a variável do lado direito já foi declarada: fazer só atribuição
        if (ctx.channel() == null && declaredVars.contains(rightVar)) {
            ST assign = allTemplates.getInstanceOf("assign");
            assign.add("var", rightVar);
            assign.add("value", leftVar);

            ST combined = allTemplates.getInstanceOf("block");
            combined.add("stat", leftExpr);
            combined.add("stat", assign);
            return combined;
        }

        // Pipe normal
        ST res = allTemplates.getInstanceOf("exprPipeExpr");
        ctx.varName = newVarName();

        res.add("type", "Program");
        res.add("var", ctx.varName);
        res.add("expr1", leftExpr);
        res.add("pipe", "|");
        res.add("channel", ctx.channel() != null ? ctx.channel().getText() : "");
        res.add("expr2", rightExpr);

        return res;
    }


    @Override public ST visitExprStr(CompShParser.ExprStrContext ctx) {
        ST res = allTemplates.getInstanceOf("decl");
        ctx.varName = newVarName();
        res.add("type", "String");
        res.add("var", ctx.varName);
        res.add("value", ctx.STRING().getText());
        return res;
    }

    @Override public ST visitExprMulDiv(CompShParser.ExprMulDivContext ctx) {
        ST res = allTemplates.getInstanceOf("exprMulDiv");

        String varName = newVarName();
        ctx.varName = varName;

        res.add("type", "Double");
        res.add("var", varName);
        res.add("stat", visit(ctx.expr(0)));
        res.add("stat", visit(ctx.expr(1)));
        res.add("value1", ctx.expr(0).varName);
        res.add("op", ctx.op.getText());
        res.add("value2", ctx.expr(1).varName);

        return res;
    }

    @Override public ST visitExprUnary(CompShParser.ExprUnaryContext ctx) {
        
        ST res = allTemplates.getInstanceOf("exprUnary");

        ctx.varName = newVarName();
    
        String numericValue = ctx.expr().getText();
        String signal = ctx.sign.getText();
    
        res.add("type", "Double");
        res.add("var", ctx.varName);
        res.add("value", signal + numericValue);

        return res;
    }

    @Override public ST visitExprPipeAssignement(CompShParser.ExprPipeAssignementContext ctx) {
    
        ST res;

    String id = ctx.ID().getText();
    String type = (ctx.TYPE() != null) ? ctx.TYPE().getText() : null;

    if (type != null) {
        declaredVars.add(id); // guarda que foi declarada
        res = allTemplates.getInstanceOf("pipeAssignDeclare");
        res.add("type", mapType(type));
        res.add("id", id);
        res.add("value", pipeVar);
    } else {
        res = allTemplates.getInstanceOf("pipeAssignment");
        res.add("id", id);
        res.add("value", pipeVar);
    }

    return res;
    
    }

    @Override public ST visitExprExecute(CompShParser.ExprExecuteContext ctx) {
        ST res = allTemplates.getInstanceOf("bangExpression");

        ST inner = visit(ctx.expr());
        String var = newVarName();
        ctx.varName = var;

        res.add("var", var);
        res.add("expr", ctx.expr().varName);
        res.add("stat", inner);

        return res;
        }

    @Override public ST visitExprExecuteIsh(CompShParser.ExprExecuteIshContext ctx) {
        ST res = allTemplates.getInstanceOf("exprExecuteIsh");
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitExprStdin(CompShParser.ExprStdinContext ctx) {
        ST res = allTemplates.getInstanceOf("exprStdin");

        CompShParser.ExprContext parentLeft = ((CompShParser.ExprPipeContext) ctx.getParent()).expr(0);
        ST leftExpr = visit(parentLeft);
        String valueVar = parentLeft.varName;

        ST targetExpr = visit(ctx.expr()); // o programa de destino
        String programVar = ctx.expr().varName;

        res.add("stat", leftExpr);       // gera: String v1 = ...
        res.add("program", programVar);  // ex: prog
        res.add("value", valueVar);      // v1

        return res;
    }

    @Override public ST visitExprTypeCast(CompShParser.ExprTypeCastContext ctx) {
        
        ST res = allTemplates.getInstanceOf("ExprCast");

        ST innerExpr = visit(ctx.expr());
        String valueVar = ctx.expr().varName;
        ctx.varName = newVarName();

        String type = ctx.TYPE().getText(); // Ex: integer, text, real, program

        res.add("TYPE", type);
        res.add("expr", valueVar);
        res.add("var", ctx.varName);

        res.add("stat", innerExpr); // inclui o código da expressão original

        return res;
        }

    @Override
    public ST visitExprStdout(CompShParser.ExprStdoutContext ctx) {
        ST res = allTemplates.getInstanceOf("printStdout");

        res.add("value", pipeVar);
        return res;
    }


    @Override public ST visitExprNL(CompShParser.ExprNLContext ctx) {
        ST res = allTemplates.getInstanceOf("ExprNL");

        return res;
    }

    @Override public ST visitExprId(CompShParser.ExprIdContext ctx) {
        ST res = allTemplates.getInstanceOf("exprId");

        String idText = ctx.ID().getText();
        ctx.varName = idText; // associa o nome da variável

        res.add("id", idText);
        return res;
    }


    @Override public ST visitExprPlusMinus(CompShParser.ExprPlusMinusContext ctx) {
        
        ST res = allTemplates.getInstanceOf("exprPlusMinus");

        String varName = newVarName();
        ctx.varName = varName;

        if (ctx.op.getText().equals("+") && 
        (ctx.expr(0) instanceof CompShParser.ExprStrContext || 
         ctx.expr(1) instanceof CompShParser.ExprStrContext)) {
        res.add("type", "String");
        } 
        else {
            res.add("type", "Double");
        }

        res.add("var", varName);
        res.add("stat", visit(ctx.expr(0)));
        res.add("stat", visit(ctx.expr(1)));
        res.add("value1", ctx.expr(0).varName);
        res.add("op", ctx.op.getText());
        res.add("value2", ctx.expr(1).varName);

        return res;
    }

    @Override public ST visitDollarChannel(CompShParser.DollarChannelContext ctx) {
         ST res = allTemplates.getInstanceOf("DollarChannel");
        res.add("value", pipeVar);
        return res;
    }

    @Override public ST visitStdoutChannel(CompShParser.StdoutChannelContext ctx) {
        ST res = allTemplates.getInstanceOf("StdoutChannel");
        return res;
    }

    @Override public ST visitStderrChannel(CompShParser.StderrChannelContext ctx) {
        ST res = allTemplates.getInstanceOf("StdeerChannel");
        return res;
    }

    @Override public ST visitExitChannel(CompShParser.ExitChannelContext ctx) {
        ST res = allTemplates.getInstanceOf("ExitChannel");
        return res;
    }

    private String mapType(String yourType) {
    switch(yourType) {
        case "text": return "String";
        case "integer": return "int";
        case "real": return "double";
        case "program": return "Program";
        default: return "Object";
    }
}
}
