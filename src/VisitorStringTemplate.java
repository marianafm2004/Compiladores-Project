@SuppressWarnings("CheckReturnValue")
public class VisitorStringTemplate extends CompShBaseVisitor<Object> {


   private STGroup allTemplates = new STGroupFile("java.stg");

   private int varCount = 0;

   private String newVarName() {
      varCount++;
      return "v" + varCount;
   }


   @Override public Object visitProgram(CompShParser.ProgramContext ctx) {
      
      ST res = allTemplates.getInstanceOf("main");
      res.add("name", "Output");

      for (CompShParser.StatContext stat : ctx.stat()) {
         ST st = visit(stat);
         res.add("stat", st); // junta cada stat ao main
      }

      return res;
   }

   @Override public Object visitStatDeclaration(CompShParser.StatDeclarationContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitStatAssignment(CompShParser.StatAssignmentContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitStatExpr(CompShParser.StatExprContext ctx) {
      
      ST exprCode = visit(ctx.expr());  

      ST res = allTemplates.getInstanceOf("print");
      res.add("stat", exprCode.render());                     
      res.add("value", exprCode.render());          

      return res;
   }

   @Override public Object visitDeclaration(CompShParser.DeclarationContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitAssignmentDefault(CompShParser.AssignmentDefaultContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitAssignmentDeclare(CompShParser.AssignmentDeclareContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitAssignmentExpr(CompShParser.AssignmentExprContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitExprPipeAssignment(CompShParser.ExprPipeAssignmentContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitExprConvert(CompShParser.ExprConvertContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitExprParens(CompShParser.ExprParensContext ctx) {
      
      T expr = visit(ctx.expr());

      ST res = allTemplates.getInstanceOf("exprParens");

      res.add("value", expr);

      return res;
   }

   @Override public Object visitExprInt(CompShParser.ExprIntContext ctx) {
      
      String intLiteral = ctx.getText();  
      ST st = allTemplates.getInstanceOf("exprInt");
      st.add("value", intLiteral);
      return st;
   }

   @Override public Object visitExprPipeCast(CompShParser.ExprPipeCastContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitExprFloat(CompShParser.ExprFloatContext ctx) {
      
      String floatLiteral = ctx.getText();  
      ST st = allTemplates.getInstanceOf("exprFloat");
      st.add("value", floatLiteral);
      return st;
   }

   @Override public Object visitPipePrograma(CompShParser.PipeProgramaContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitExprPipeInputCast(CompShParser.ExprPipeInputCastContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitExprPipeInputOuput(CompShParser.ExprPipeInputOuputContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitExprStr(CompShParser.ExprStrContext ctx) {
      
      String strLiteral = ctx.getText();
      ST st = allTemplates.getInstanceOf("exprStr");
      st.add("value", strLiteral);
      return st;
   }

   @Override public Object visitExprPipeOutput(CompShParser.ExprPipeOutputContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitExprMulDiv(CompShParser.ExprMulDivContext ctx) {
      
      ST left = visit(ctx.expr(0));
      ST right = visit(ctx.expr(1));
      String op = ctx.op.getText();

      ST res = allTemplates.getInstanceOf("exprMulDiv");

      res.add("value1", left.render());
      res.add("op", op);
      res.add("value2", right.render());

      return res;
   }

   @Override public Object visitExprPipeExpr(CompShParser.ExprPipeExprContext ctx) {
      
      ST res = allTemplates.getInstanceOf("exprPipeExpr");

      ST expr1 = visit(ctx.expr(0));
      ST expr2 = visit(ctx.expr(1));
      String channel = ctx.channel() != null ? ctx.channel().getText() : "";

      res.add("expr1", expr1);
      res.add("pipe", "|");
      res.add("channel", channel);
      res.add("expr2", expr2);

      return res;
   }

   @Override public Object visitPipeSimples(CompShParser.PipeSimplesContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitExprUnary(CompShParser.ExprUnaryContext ctx) {
      
      String signal = ctx.getChild(0).getText();     
      ST value = visit(ctx.expr());

      ST res = allTemplates.getInstanceOf("exprUnary");

      res.add("signal", signal);
      res.add("value", value.render());

      return res;
   }

   @Override public Object visitExprExecute(CompShParser.ExprExecuteContext ctx) {
      
      ST res = allTemplates.getInstanceOf("bangExpression");

      CompShParser.ExprContext innerExpr = ctx.expr();
      String exprText;

      if (innerExpr instanceof CompShParser.ExprStrContext) {
         exprText = innerExpr.getText(); // exemplo: "\"ls\""
         String comando = exprText.substring(1, exprText.length() - 1); // remove aspas

      //    try {
      //       Process p = new ProcessBuilder(comando.split(" ")).inheritIO().start();
      //   } catch (IOException e) {
      //   }

      } else if (innerExpr instanceof CompShParser.ExprIdContext) {
         exprText = innerExpr.getText(); // exemplo: prog
         // Aqui poderias executar também, se fizer sentido no teu projeto.
      } else {
         throw new RuntimeException("Erro: expressão dentro de !expr! deve ser STRING ou ID.");
      }

      res.add("exprText", innerExpr.getText());
      return res;
   }

   @Override public Object visitExprNL(CompShParser.ExprNLContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitExprId(CompShParser.ExprIdContext ctx) {
      
      String idName = ctx.getText();
      ST st = allTemplates.getInstanceOf("exprId");
      st.add("name", idName);
      return st;
   }

   @Override public Object visitExprPlusMinus(CompShParser.ExprPlusMinusContext ctx) {
      
      ST left = visit(ctx.expr(0));
      ST right = visit(ctx.expr(1));
      String op = ctx.op.getText();

      ST res = allTemplates.getInstanceOf("exprPlusMinus");
      
      res.add("value1", left.render());
      res.add("op", op);
      res.add("value2", right.render());
      
      return res;
   }

   @Override public Object visitProgramCreation(CompShParser.ProgramCreationContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitProgramVariable(CompShParser.ProgramVariableContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitStdoutChannel(CompShParser.StdoutChannelContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitStderrChannel(CompShParser.StderrChannelContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitExitChannel(CompShParser.ExitChannelContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitStdout(CompShParser.StdoutContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitStderr(CompShParser.StderrContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitStdin(CompShParser.StdinContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public Object visitTypeCast(CompShParser.TypeCastContext ctx) {
      Object res = null;
      return visitChildren(ctx);
      //return res;
   }
}
