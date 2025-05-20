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


   @Override public ST visitProgram(CompShParser.ProgramContext ctx) {
      
      ST res = allTemplates.getInstanceOf("main");
      res.add("name", "Output");

      for (CompShParser.StatContext stat : ctx.stat()) {
         ST st = visit(stat);
         res.add("stat", st); // junta cada stat ao main
      }

      return res;
   }

   @Override public ST visitStatDeclaration(CompShParser.StatDeclarationContext ctx) {
      
      String id = ctx.declaration().ID().getText();
      String type = ctx.declaration().TYPE().getText();

      ST res = allTemplates.getInstanceOf("StatDeclaration");

      res.add("ID", id);
      res.add("TYPE", type);

      return res;
   }

   @Override public ST visitStatAssignment(CompShParser.StatAssignmentContext ctx) {
      
      if (ctx.assignment() instanceof CompShParser.AssignmentDefaultContext) {
         return visitAssignmentDefault((CompShParser.AssignmentDefaultContext) ctx.assignment());
      }
      
      else if (ctx.assignment() instanceof CompShParser.AssignmentDeclareContext) {
         return visitAssignmentDeclare((CompShParser.AssignmentDeclareContext) ctx.assignment());
      }

      else if (ctx.assignment() instanceof CompShParser.AssignmentExprContext) {
         return visitAssignmentExpr((CompShParser.AssignmentExprContext) ctx.assignment());
      }

      return null;
   }

   @Override public ST visitStatExpr(CompShParser.StatExprContext ctx) {
      
      ST exprCode = visit(ctx.expr());  

      ST res = allTemplates.getInstanceOf("print");
      res.add("stat", exprCode.render());                     
      res.add("value", exprCode.render());          

      return res;
   }

   @Override public ST visitDeclaration(CompShParser.DeclarationContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public ST visitAssignmentDefault(CompShParser.AssignmentDefaultContext ctx) {
      
      String id = ctx.ID().getText();

      ST res = allTemplates.getInstanceOf("ExprPipeAssignmentDefault");
      
      res.add("ID", id);
      
      return res;
   }

   @Override public ST visitAssignmentDeclare(CompShParser.AssignmentDeclareContext ctx) {
      
      String id = ctx.ID().getText();
      String type = ctx.TYPE().getText();

      ST res = allTemplates.getInstanceOf("ExprPipeAssignmentDeclare"); 

      res.add("ID", id);
      res.add("TYPE", type);
      
      return res;
   }

   @Override public ST visitAssignmentExpr(CompShParser.AssignmentExprContext ctx) {
      
      String id = ctx.ID().getText();
      ST expr = visit(ctx.expr());
      
      ST res = allTemplates.getInstanceOf("ExprPipeAssignmentExpr");
      
      res.add("ID", id);
      res.add("expr", expr.render());

      return res;
   }

   @Override
   public ST visitExprPipeAssignment(CompShParser.ExprPipeAssignmentContext ctx) {
     
      ST expr = visit(ctx.expr());
      String pipe = "|";
      String channel = ctx.channel() != null ? ctx.channel().getText() : "";
      ST assignment = visit(ctx.assignment());


      ST res = allTemplates.getInstanceOf("ExprPipeAssignment");
   
      res.add("expr", expr.render());
      res.add("pipe", pipe);
      res.add("channel", channel);
      res.add("assignment", assignment.render());


      return res;
   }
   
   @Override public ST visitExprConvert(CompShParser.ExprConvertContext ctx) {
      String typeText = ctx.TYPE().getText();
      ST expr = visit(ctx.expr());

      if (typeText == null) {
        System.err.println("Erro: TYPE é null em visitExprConvert");
        return null;
      } else if (expr == null) {
         System.err.println("Erro: expr é null em visitExprConvert");
         return null;
      }

      ST res = allTemplates.getInstanceOf("ExprConvert");

      res.add("TYPE", typeText);
      res.add("expr", expr);

      return res;
   }

   @Override public ST visitExprParens(CompShParser.ExprParensContext ctx) {
      
      ST expr = visit(ctx.expr());

      ST res = allTemplates.getInstanceOf("exprParens");

      res.add("value", expr);

      return res;
   }

   @Override public ST visitExprInt(CompShParser.ExprIntContext ctx) {
      
      String intLiteral = ctx.getText();  
      ST res = allTemplates.getInstanceOf("exprInt");
      res.add("value", intLiteral);

      return res;
   }

   @Override public ST visitExprPipeCast(CompShParser.ExprPipeCastContext ctx) {
      
      ST cast = visit(ctx.cast());
      String pipe = "|";
      ST assignment = visit(ctx.assignment());

      ST res = allTemplates.getInstanceOf("ExprPipeCast");

      res.add("cast", cast.render());
      res.add("pipe", pipe);
      res.add("assignment", assignment.render());

      return res;
   }

   @Override public ST visitExprFloat(CompShParser.ExprFloatContext ctx) {
      
      String floatLiteral = ctx.getText();  
      ST res = allTemplates.getInstanceOf("exprFloat");
      res.add("value", floatLiteral);

      return res;
   }

   @Override public ST visitPipePrograma(CompShParser.PipeProgramaContext ctx) {
      ST program_expr = visit(ctx.program_expr());
      String pipe = "|";
      String channel = ctx.channel() != null ? ctx.channel().getText() : "";
      ST output = visit(ctx.output());

      ST res = allTemplates.getInstanceOf("PipePrograma");

      res.add("program_expr", program_expr.render());
      res.add("pipe", pipe);
      res.add("channel", channel);
      res.add("output", output.render());

      return res;
   }

   @Override public ST visitExprPipeInputCast(CompShParser.ExprPipeInputCastContext ctx) {
      ST input = visit(ctx.input());
      ST res = allTemplates.getInstanceOf("ExprPipeInputCast");

      res.add("input", input.render());

      return res;
   }

   @Override public ST visitExprPipeInputOuput(CompShParser.ExprPipeInputOuputContext ctx) {
      
      ST input = visit(ctx.input());
      String pipe = "|";
      ST output = visit(ctx.output());

      ST res = allTemplates.getInstanceOf("ExprPipeInputOutput");

      res.add("input", input.render());
      res.add("pipe", pipe);
      res.add("output", output.render());

      return res;
   }

   @Override public ST visitExprStr(CompShParser.ExprStrContext ctx) {
      
      String strLiteral = ctx.getText();
      ST res = allTemplates.getInstanceOf("exprStr");
      res.add("value", strLiteral);

      return res;
   }

   @Override public ST visitExprPipeOutput(CompShParser.ExprPipeOutputContext ctx) {
      
      ST expr = visit(ctx.expr());
      String pipe = "|";
      String channel = ctx.channel() != null ? ctx.channel().getText() : "";
      ST output = visit(ctx.output());
      
      ST res = allTemplates.getInstanceOf("ExprPipeOutput");

      res.add("expr", expr.render());
      res.add("pipe", '|');
      res.add("channel", channel);
      res.add("output", output.render());

      return res;
   }

   @Override public ST visitExprMulDiv(CompShParser.ExprMulDivContext ctx) {
      
      ST left = visit(ctx.expr(0));
      ST right = visit(ctx.expr(1));
      String op = ctx.op.getText();

      ST res = allTemplates.getInstanceOf("exprMulDiv");

      res.add("value1", left.render());
      res.add("op", op);
      res.add("value2", right.render());

      return res;
   }

   @Override public ST visitExprPipeExpr(CompShParser.ExprPipeExprContext ctx) {
      
      ST res = allTemplates.getInstanceOf("exprPipeExpr");

      ST expr1 = visit(ctx.expr(0));
      ST expr2 = visit(ctx.expr(1));
      String pipe = "|";
      String channel = ctx.channel() != null ? ctx.channel().getText() : "";

      res.add("expr1", expr1.render());
      res.add("pipe", pipe);
      res.add("channel", channel);
      res.add("expr2", expr2.render());

      return res;
   }

   @Override public ST visitPipeSimples(CompShParser.PipeSimplesContext ctx) {
      ST res = allTemplates.getInstanceOf("PipeSimples");

      ST expr = visit(ctx.expr());
      ST output = visit(ctx.output());
      String pipe = "|";

      res.add("expr", expr.render());
      res.add("pipe", pipe);
      res.add("output", output.render());

      return res;
   }

   @Override public ST visitExprUnary(CompShParser.ExprUnaryContext ctx) {
      
      String signal = ctx.getChild(0).getText();     
      ST value = visit(ctx.expr());

      ST res = allTemplates.getInstanceOf("exprUnary");

      res.add("signal", signal);
      res.add("value", value.render());

      return res;
   }

   @Override public ST visitExprExecute(CompShParser.ExprExecuteContext ctx) {
      
      ST res = allTemplates.getInstanceOf("bangExpression");

      CompShParser.ExprContext innerExpr = ctx.expr();
      String exprText;

      if (innerExpr instanceof CompShParser.ExprStrContext) {
         exprText = innerExpr.getText(); // exemplo: "\"ls\""
         String comando = exprText.substring(1, exprText.length() - 1); // remove aspas

      } else if (innerExpr instanceof CompShParser.ExprIdContext) {
         exprText = innerExpr.getText(); // exemplo: prog
         // Aqui poderias executar também, se fizer sentido no teu projeto.
      } else {
         throw new RuntimeException("Erro: expressão dentro de !expr! deve ser STRING ou ID.");
      }

      res.add("exprText", innerExpr.getText());
      
      return res;
   }

   @Override public ST visitExprNL(CompShParser.ExprNLContext ctx) {
      
      ST res = allTemplates.getInstanceOf("ExprNL");
      return res;
   }

   @Override public ST visitExprId(CompShParser.ExprIdContext ctx) {
      
      String idName = ctx.getText();
      ST res = allTemplates.getInstanceOf("exprId");
      
      res.add("name", idName);
      
      return res;
   }

   @Override public ST visitExprPlusMinus(CompShParser.ExprPlusMinusContext ctx) {
      
      ST left = visit(ctx.expr(0));
      ST right = visit(ctx.expr(1));
      String op = ctx.op.getText();

      ST res = allTemplates.getInstanceOf("exprPlusMinus");


      res.add("value1", left.render());
      res.add("op", op);
      res.add("value2", right.render());
      
      return res;
   }

   @Override public ST visitProgramCreation(CompShParser.ProgramCreationContext ctx) {
      String bang = "!";
      ST expr = visit(ctx.expr());

      ST res = allTemplates.getInstanceOf("ProgramCreation");

      res.add("bang1", bang);
      res.add("expr", expr.render());
      res.add("bang2", bang);

      return res;
   }

   @Override public ST visitProgramVariable(CompShParser.ProgramVariableContext ctx) {
      String idName = ctx.getText();
      ST res = allTemplates.getInstanceOf("exprId");

      res.add("name", idName);

      return res;
   }


   @Override public ST visitDollarChannel(CompShParser.DollarChannelContext ctx) {
      
      ST res = allTemplates.getInstanceOf("DollarChannel");
      return res;
   }

   @Override public ST visitStdoutChannel(CompShParser.StdoutChannelContext ctx) {
      
      ST res = allTemplates.getInstanceOf("StdoutChannel");
      return res;
   }

   @Override public ST visitStderrChannel(CompShParser.StderrChannelContext ctx) {
      
      ST res = allTemplates.getInstanceOf("StderrChannel");
      return res;
   }

   @Override public ST visitExitChannel(CompShParser.ExitChannelContext ctx) {
      
      ST res = allTemplates.getInstanceOf("ExitChannel");
      return res;
   }

   @Override public ST visitStdout(CompShParser.StdoutContext ctx) {
      
      ST res = allTemplates.getInstanceOf("Stdout");
      return res;
   }

   @Override public ST visitStderr(CompShParser.StderrContext ctx) {
      
      ST res = allTemplates.getInstanceOf("Stderr");
      return res;
   }

   @Override public ST visitStdin(CompShParser.StdinContext ctx) {
      
      ST res = allTemplates.getInstanceOf("Stdin");
      return res;
   }

   @Override public ST visitTypeCast(CompShParser.TypeCastContext ctx) {
      
      String type = ctx.TYPE().getText();
      ST expr = visit(ctx.expr());

      ST res = allTemplates.getInstanceOf("TypeCast");

      res.add("TYPE", type);
      res.add("expr", expr.render());

      return res;
   }
}
