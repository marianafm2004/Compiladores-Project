import java.io.IOException;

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

    @Override public ST visitStatDeclaration(CompShParser.StatDeclarationContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitStatExpr(CompShParser.StatExprContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitDeclaration(CompShParser.DeclarationContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitExprParens(CompShParser.ExprParensContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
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

        ST res = allTemplates.getInstanceOf("exprPipeExpr");
        ST leftExpr = visit(ctx.expr(0));
        pipeVar = ctx.expr(0).varName;
        ST rightExpr = visit(ctx.expr(1));
        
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
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitExprMulDiv(CompShParser.ExprMulDivContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitExprUnary(CompShParser.ExprUnaryContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitExprPipeAssignement(CompShParser.ExprPipeAssignementContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitExprExecute(CompShParser.ExprExecuteContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitExprStdin(CompShParser.ExprStdinContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitExprTypeCast(CompShParser.ExprTypeCastContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override
    public ST visitExprStdout(CompShParser.ExprStdoutContext ctx) {
        ST res = allTemplates.getInstanceOf("printStdout");

        res.add("value", pipeVar);
        return res;
    }


    @Override public ST visitExprNL(CompShParser.ExprNLContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitExprId(CompShParser.ExprIdContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitExprPlusMinus(CompShParser.ExprPlusMinusContext ctx) {
        
        ST res = allTemplates.getInstanceOf("exprPlusMinus");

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

    @Override public ST visitDollarChannel(CompShParser.DollarChannelContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitStdoutChannel(CompShParser.StdoutChannelContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitStderrChannel(CompShParser.StderrChannelContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }

    @Override public ST visitExitChannel(CompShParser.ExitChannelContext ctx) {
        ST res = null;
        return visitChildren(ctx);
        //return res;
    }
}
