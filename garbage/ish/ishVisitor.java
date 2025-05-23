import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import javax.management.RuntimeErrorException;

public class ishVisitor extends CompShBaseVisitor<Value> {

   private final Map<String, Value> memory = new HashMap<>();
   private Value pipedValue = null;

   @Override
   public Value visitProgram(CompShParser.ProgramContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitStatDeclaration(CompShParser.StatDeclarationContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitStatAssignment(CompShParser.StatAssignmentContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitStatExpr(CompShParser.StatExprContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitDeclaration(CompShParser.DeclarationContext ctx) {
      // declare variable - add to memory
      String id = ctx.ID().getText();
      String type = ctx.TYPE().getText();

      memory.put(id, new Value(type, null));
      return Value.VOID; // null (unitialized) value
   }

   @Override
   public Value visitAssignmentDefault(CompShParser.AssignmentDefaultContext ctx) {
      String id = ctx.ID().getText();

      if (this.pipedValue == null) {
         throw new RuntimeException("Don't know where to store " + id);
      }

      memory.put(id, this.pipedValue);
      return memory.get(id);
   }

   @Override
   public Value visitAssignmentDeclare(CompShParser.AssignmentDeclareContext ctx) {
      String id = ctx.ID().getText();
      String type = ctx.TYPE().getText();

      if (this.pipedValue == null) {
         throw new RuntimeException("Don't know where to store " + id);
      }

      Value casted = this.pipedValue.convertTo(type);

      memory.put(id, casted);
      return casted;
   }

   @Override
   public Value visitAssignmentExpr(CompShParser.AssignmentExprContext ctx) {
      // just assign value to id in memory
      String id = ctx.ID().getText();
      Value val = visit(ctx.expr());

      memory.put(id, val);
      return val;
   }

   @Override
   public Value visitExprPipeAssignment(CompShParser.ExprPipeAssignmentContext ctx) {

      Value expr_val = visit(ctx.expr());

      // if channel is present and inputVal is a program, extract the proper
      // field
      if (ctx.channel() != null && expr_val.getType().equals("program")) {
         ProgramResult pr = (ProgramResult) expr_val.getValue();
         switch (ctx.channel().getText()) {
            case "|":
               expr_val = new Value("text", pr.stdout);
               break;
            case "&":
               expr_val = new Value("text", pr.stderr);
               break;
            case "?":
               expr_val = new Value("integer", pr.exitValue);
               break;
            default:
               throw new RuntimeException("Unknown channel: " + ctx.channel().getText());
         }
      }

      this.pipedValue = expr_val;

      // assign value to variable in memory
      visit(ctx.assignment());

      return expr_val;
   }

   @Override
   public Value visitExprConvert(CompShParser.ExprConvertContext ctx) {
      String targetType = ctx.TYPE().getText();
      Value val = visit(ctx.expr());
      return val.convertTo(targetType);
   }

   @Override
   public Value visitExprParens(CompShParser.ExprParensContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitExprInt(CompShParser.ExprIntContext ctx) {
      // return a new integer type
      return new Value("integer", Integer.parseInt(ctx.getText()));
   }

   @Override
   public Value visitExprPipeCast(CompShParser.ExprPipeCastContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitExprFloat(CompShParser.ExprFloatContext ctx) {
      // return a new real type
      return new Value("real", Double.parseDouble(ctx.getText()));
   }

   @Override
   public Value visitPipePrograma(CompShParser.PipeProgramaContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitExprPipeInputCast(CompShParser.ExprPipeInputCastContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitExprPipeInputOuput(CompShParser.ExprPipeInputOuputContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitExprStr(CompShParser.ExprStrContext ctx) {
      // return a new text type
      String original = ctx.getText(); // contains ""
      return new Value("text", original.substring(1, original.length() - 1));
   }

   @Override
   public Value visitExprPipeOutput(CompShParser.ExprPipeOutputContext ctx) {
      // print to stdout or stderr
      Value val = visit(ctx.expr());
      String channel = ctx.output().getText();

      if (channel.equals("stdout")) {
         System.out.println(val);
      } else {
         System.err.println(val);
      }
      return Value.VOID;
   }

   @Override
   public Value visitExprMulDiv(CompShParser.ExprMulDivContext ctx) {
      Value op1 = visit(ctx.expr(0));
      Value op2 = visit(ctx.expr(1));
      String op = ctx.op.getText();

      if (op.equals("*")) {
         return op1.multiply(op2);
      } else {
         return op1.divide(op2);
      }
   }

   @Override
   public Value visitExprPipeExpr(CompShParser.ExprPipeExprContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitPipeSimples(CompShParser.PipeSimplesContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitExprUnary(CompShParser.ExprUnaryContext ctx) {
      String sign = ctx.sign.getText();
      Value val = visit(ctx.expr());
      return val.unary(sign);
   }

   @Override
   public Value visitExprExecute(CompShParser.ExprExecuteContext ctx) {
      Value exprVal = visit(ctx.expr());

      // only allow text types
      if (!exprVal.getType().equals("text")) {
         throw new RuntimeException("Only text expressions can be executed with !expr!");
      }

      String externalProgram = (String) exprVal.getValue();

      try {
         // support "ls -la" kind of commands
         String[] command = externalProgram.split("\\s+");

         ProcessBuilder pb = new ProcessBuilder(command);
         Process process = pb.start();

         // capture output streams
         String stdout = new String(process.getInputStream().readAllBytes());
         String stderr = new String(process.getErrorStream().readAllBytes());
         int exitCode = process.waitFor();

         ProgramResult result = new ProgramResult(stdout, stderr, exitCode);
         return new Value("program", result);

      } catch (Exception e) {
         e.printStackTrace();
         return Value.VOID;
      }
   }

   @Override
   public Value visitExprNL(CompShParser.ExprNLContext ctx) {
      // create a new text value with /n
      return new Value("text", "\n");
   }

   @Override
   public Value visitExprId(CompShParser.ExprIdContext ctx) {
      // return the id's value in memory map
      String id = ctx.getText();

      if (!memory.containsKey(id)) {
         throw new RuntimeException("Undefined variable: " + id);
      }

      return memory.get(id);
   }

   @Override
   public Value visitExprPlusMinus(CompShParser.ExprPlusMinusContext ctx) {
      Value op1 = visit(ctx.expr(0));
      Value op2 = visit(ctx.expr(1));
      String op = ctx.op.getText();

      if (op.equals("+")) {
         return op1.add(op2);
      } else {
         return op1.subtract(op2);
      }
   }

   @Override
   public Value visitProgramCreation(CompShParser.ProgramCreationContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitProgramVariable(CompShParser.ProgramVariableContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitStdoutChannel(CompShParser.StdoutChannelContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitStderrChannel(CompShParser.StderrChannelContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitExitChannel(CompShParser.ExitChannelContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitStdout(CompShParser.StdoutContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitStderr(CompShParser.StderrContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitStdin(CompShParser.StdinContext ctx) {
      // handle input from the user

      // show prompt
      System.out.print(ctx.STRING().getText().replace("\"", ""));

      // read from stdin
      Scanner sc = new Scanner(System.in);
      String line = sc.nextLine();

      CharStream input = CharStreams.fromString(line);
      CompShLexer lexer = new CompShLexer(input);
      CommonTokenStream tokens = new CommonTokenStream(lexer);
      CompShParser parser = new CompShParser(tokens);

      ParseTree tree = parser.program();
      if (parser.getNumberOfSyntaxErrors() == 0) {
         // print LISP-style tree:
         // System.out.println(tree.toStringTree(parser));
         ishVisitor visitor0 = new ishVisitor();
         visitor0.visit(tree);
      }

      return new Value("text", line);
   }

   @Override
   public Value visitTypeCast(CompShParser.TypeCastContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }
}
