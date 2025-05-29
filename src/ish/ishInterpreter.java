import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.io.IOException;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import javax.management.RuntimeErrorException;

@SuppressWarnings("CheckReturnValue")
public class ishInterpreter extends CompShBaseVisitor<Value> {

   private final Map<String, Value> memory = new HashMap<>();
   private Value pipedValue = null;

   // @Override public Value visitProgram(CompShParser.ProgramContext ctx) {
   // Value res = null;
   // return visitChildren(ctx);
   // //return res;
   // }

   // @Override public Value
   // visitStatDeclaration(CompShParser.StatDeclarationContext ctx) {
   // Value res = null;
   // return visitChildren(ctx);
   // //return res;
   // }

   // @Override public Value visitStatExpr(CompShParser.StatExprContext ctx) {
   // Value res = null;
   // return visitChildren(ctx);
   // //return res;
   // }

   // @Override
   // public Value visitStatLoop(CompShParser.StatLoopContext ctx) {
   // Value res = null;
   // return visitChildren(ctx);
   // // return res;
   // }

   // @Override
   // public Value visitStatIf(CompShParser.StatIfContext ctx) {
   // Value res = null;
   // return visitChildren(ctx);
   // // return res;
   // }

   @Override
   public Value visitLoopHead(CompShParser.LoopHeadContext ctx) {
      // execute a 'loop' 'while' expr 'do' (stat ';'?)* 'end'

      Value condition = visit(ctx.expr());

      if (!(condition instanceof BooleanValue)) {
         throw new RuntimeException("Loop condition must be of type boolean");
      }

      while (((BooleanValue) condition).value()) {
         for (CompShParser.StatContext statCtx : ctx.stat()) {
            // visit each stat inside the loop
            visit(statCtx);
         }

         // update condition
         condition = visit(ctx.expr());

         if (!(condition instanceof BooleanValue)) {
            throw new RuntimeException("Loop condition must be of type boolean");
         }
      }

      return null;
   }

   @Override
   public Value visitLoopTail(CompShParser.LoopTailContext ctx) {
      // execute a 'loop' (stat ';'?)* 'until' expr 'end'
      Value condition;

      // run at least once
      do {
         for (CompShParser.StatContext statCtx : ctx.stat()) {
            // visit each stat inside the loop
            visit(statCtx);
         }

         // evaluate condition
         condition = visit(ctx.expr());
         if (!(condition instanceof BooleanValue)) {
            throw new RuntimeException("Loop condition must be of type boolean");
         }
      } while (!((BooleanValue) condition).value());

      return null;
   }

   @Override
   public Value visitLoopMiddle(CompShParser.LoopMiddleContext ctx) {
      // execute a 'loop' (stat ';'?)* 'while' expr 'do' (stat ';'?)* 'end'
      Value condition;

      // execute first block of stats before while loop
      for (CompShParser.StatContext statCtx : ctx.preStats().stat()) {
         visit(statCtx);
      }

      // evaluate condition and loop through it
      while (true) {
         condition = visit(ctx.expr());

         if (!(condition instanceof BooleanValue)) {
            throw new RuntimeException("Loop condition must be of type boolean");
         }

         BooleanValue boolCond = (BooleanValue) condition;

         // if loop condition is false --break
         if (!boolCond.value()) {
            break;
         }

         // execute stats after do
         for (CompShParser.StatContext statCtx : ctx.postStats().stat()) {
            visit(statCtx);
         }
      }
   }

   @Override
   public Value visitIf(CompShParser.IfContext ctx) {
      // execute a 'if' expr 'then' (stat ';'?)* ('else' (stat ';'?)*)? 'end'

      // evaluate if condtion
      Value condition = visit(ctx.expr());
      if (!(condition instanceof BooleanValue)) {
         throw new RuntimeException("If condition must be of type boolean");
      }

      BooleanValue boolCond = (BooleanValue) condition;

      // if the condition is true --execute first block if stats
      if (boolCond.value()) {
         for (CompShParser.StatContext statCtx : ctx.preStats().stat()) {
            visit(statCtx);
         }
      } else {
         if (ctx.postStats() != null) {
            // execute second block of stats
            for (CompShParser.StatContext statCtx : ctx.postStats().stat()) {
               visit(statCtx);
            }
         }
      }

      return null;

   }

   @Override
   public Value visitDeclaration(CompShParser.DeclarationContext ctx) {
      // declare (a set of) variables
      String type = ctx.TYPE().getText();

      for (TerminalNode idNode : ctx.ID()) {
         String id = idNode.getText();
         Value val;

         switch (type) {
            case "text":
               val = new TextValue();
               break;
            case "integer":
               val = new IntegerValue();
               break;
            case "real":
               val = new RealValue();
               break;
            case "program":
               val = new Program();
               break;
            default:
               throw new RuntimeException("Unknown type: " + type);
         }

         if (this.memory.containsKey(id)) {
            throw new RuntimeException("Variable '" + id + "' already declared.");
         }

         this.memory.put(id, val);
      }

      return null;
   }

   @Override
   public Value visitExprBoolFalse(CompShParser.ExprBoolFalseContext ctx) {
      // returns a new BooleanValue with value = false
      return new BooleanValue(false);
   }

   // @Override
   // public Value visitExprExecuteIsh(CompShParser.ExprExecuteIshContext ctx) {
   // Value res = null;
   // return visitChildren(ctx);
   // // return res;
   // }

   @Override
   public Value visitExprFloat(CompShParser.ExprFloatContext ctx) {
      // return a new real type
      return new RealValue(Double.parseDouble(ctx.getText()));
   }

   @Override
   public Value visitExprStderr(CompShParser.ExprStderrContext ctx) {
      // print to stderr
      if (this.pipedValue == null) {
         throw new RuntimeException("Don't know what to print!");
      }
      // print actual value to stdout
      System.err.print(this.pipedValue.value());
      return null;
   }

   @Override
   public Value visitExprPipe(CompShParser.ExprPipeContext ctx) {
      // store the value of expr into piped value so it can be used later
      Value left = visit(ctx.expr(0));

      // make sure left side is a program variable
      Program pipe;
      if (left instanceof Program) {
         pipe = (Program) left;
      } else {
         // TODO CHECK WITH MOS
         // wrap non-program values into program treating them as stdout by default
         String output = left.value().toString();
         pipe = new Program(output, "", 0, left);
      }

      // handle channels --default stdout
      String channel = ctx.channel() != null ? ctx.channel().getText() : "|";
      String pipeInput;

      switch (channel) {
         case "$":
            pipeInput = pipe.value().toString();
            break;
         case "|":
            pipeInput = pipe.stdout();
            break;
         case "&":
            pipeInput = pipe.stderr();
            break;
         case "?":
            pipeInput = Integer.toString(pipe.exitValue());
            break;
         default:
            throw new RuntimeException("Unknown channel");
      }

      // store actual piped value for later access
      Value prevPipe = this.pipedValue;

      // store piped value in global variable for right side expr access
      this.pipedValue = new TextValue(pipeInput);

      // visit right side expr
      Value result = visit(ctx.expr(1));

      // restore previous piped value
      this.pipedValue = prevPipe;

      return result;
   }

   @Override
   public Value visitExprAndOr(CompShParser.ExprAndOrContext ctx) {
      // perform 'and' or 'or' operation in 2 bool types
      Value op1 = visit(ctx.expr(0));
      String op = ctx.getChild(1).getText();
      Value op2 = visit(ctx.expr(1));

      // check if operands are boolean type
      if (!(op1 instanceof BooleanValue) || !(op2 instanceof BooleanValue)) {
         throw new RuntimeException("Operands must be of type boolean");
      }

      BooleanValue op1Bool = (BooleanValue) op1;
      BooleanValue op2Bool = (BooleanValue) op2;

      Value result;
      switch (op) {
         case "and":
            result = op1Bool.and(op2Bool);
            break;
         case "or":
            result = op1Bool.or(op2Bool);
            break;
         default:
            break;
      }
      return result;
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
   public Value visitExprBoolTrue(CompShParser.ExprBoolTrueContext ctx) {
      // returns a new BooleanValue with value = true
      return new BooleanValue(true);
   }

   @Override
   public Value visitExprPipeAssignement(CompShParser.ExprPipeAssignementContext ctx) {
      String id = ctx.ID().getText();
      Value valueToStore;

      if (this.pipedValue == null) {
         throw new RuntimeException("Don't know where to store " + id);
      }

      if (ctx.TYPE() == null) {
         // store in without declaration of new variable
         valueToStore = this.pipedValue;
      } else {
         // store in with declaration of a new variable
         String typeStr = ctx.TYPE().getText();
         Type type = Type.fromString(typeStr);
         valueToStore = this.pipedValue.convertTo(type);
      }

      memory.put(id, valueToStore);
      return valueToStore;
   }

   @Override
   public Value visitExprStdout(CompShParser.ExprStdoutContext ctx) {
      // print to stdout
      if (this.pipedValue == null) {
         throw new RuntimeException("Don't know what to print!");
      }
      // print actual value to stdout
      System.out.print(this.pipedValue.value());
      return null;
   }

   @Override
   public Value visitExprNL(CompShParser.ExprNLContext ctx) {
      // create a new text value with /n
      return new TextValue("\n");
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
   public Value visitExprPrefix(CompShParser.ExprPrefixContext ctx) {
      // inject a prefix into a TextValue
      Value input = visit(ctx.expr());

      // make sure input is a text value
      if (!(input instanceof TextValue)) {
         throw new RuntimeException("Prefix can only be applied to Text");
      }

      String prefix = input.value().toString();

      if (this.pipedValue == null) {
         throw new RuntimeException("No piped value to apply a prefix to");
      }

      String[] lines = this.pipedValue.value().toString().split("\n");
      StringBuilder result = new StringBuilder();
      for (String line : lines) {
         result.append(prefix).append(line).append("\n");
      }

      return new TextValue(result.toString().stripTrailing());

   }

   @Override
   public Value visitExprParens(CompShParser.ExprParensContext ctx) {
      return visit(ctx.expr());
   }

   @Override
   public Value visitExprInt(CompShParser.ExprIntContext ctx) {
      // return a new integer type
      return new IntegerValue(Integer.parseInt(ctx.getText()));
   }

   @Override
   public Value visitExprSuffix(CompShParser.ExprSuffixContext ctx) {
      // inject a sufix into a TextValue

      Value input = visit(ctx.expr());

      // make sure input is a text value
      if (!(input instanceof TextValue)) {
         throw new RuntimeException("Prefix can only be applied to Text");
      }

      String sufix = input.value().toString();

      if (this.pipedValue == null) {
         throw new RuntimeException("No piped value to apply a prefix to");
      }

      String[] lines = this.pipedValue.value().toString().split("\n");
      StringBuilder result = new StringBuilder();
      for (String line : lines) {
         result.append(line).append(sufix).append("\n");
      }

      return new TextValue(result.toString().stripTrailing());

   }

   @Override
   public Value visitExprRelational(CompShParser.ExprRelationalContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitExprStr(CompShParser.ExprStrContext ctx) {
      // return a new text type
      String original = ctx.getText(); // contains ""
      return new TextValue(original.substring(1, original.length() - 1));
   }

   @Override
   public Value visitExprListLiteral(CompShParser.ExprListLiteralContext ctx) {
      // create a new ListValue
      List<Value> values = new ArrayList<>();

      // add first expr
      values.add(visit(ctx.expr(0)));

      // add other exprs separated by commas
      for (int i = 1; i < ctx.expr().size(); i++) {
         values.add(visit(ctx.expr(i)));
      }

      return new ListValue(values);

   }

   @Override
   public Value visitExprRedirection(CompShParser.ExprRedirectionContext ctx) {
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
      // if it is a program go fetch the actual value
      if (exprVal.isProgram()) {
         Value programValue = (Value) exprVal.value();
         exprVal = (Value) programValue.value();
         System.out.println("in here: " + exprVal);
      }

      if (!exprVal.isText()) {
         throw new RuntimeException("Expected a text expression to execute as a command.");
      }

      String commandText = ((TextValue) exprVal).value();

      try {
         String[] command = commandText.split("\\s+");
         ProcessBuilder pb = new ProcessBuilder(command);
         Process process = pb.start();

         // read output
         String stdout = new String(process.getInputStream().readAllBytes());
         String stderr = new String(process.getErrorStream().readAllBytes());
         int exitCode = process.waitFor();

         // create and return new Program variable with output from all channels + actual
         // value (program asked to be executed)
         return new Program(stdout, stderr, exitCode, exprVal);

      } catch (IOException | InterruptedException e) {
         throw new RuntimeException("Failed to execute command: " + e.getMessage(), e);
      }
   }

   @Override
   public Value visitExprStdin(CompShParser.ExprStdinContext ctx) {
      // handle input from the user

      // show prompt
      System.out.print(ctx.expr().getText().replace("\"", ""));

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
         ishInterpreter visitor0 = new ishInterpreter();
         visitor0.visit(tree);
      }

      return new TextValue(line);
   }

   @Override
   public Value visitExprFilter(CompShParser.ExprFilterContext ctx) {
      // apply grep-like filter
      Value patternValue = visit(ctx.expr(1));
      if (!(patternValue instanceof TextValue)) {
         throw new RuntimeException("Grep filter can only be applied to Text");
      }

      String pattern = patternValue.value().toString();

      if (this.pipedValue == null) {
         throw new RuntimeException("No piped value to apply grep filter");
      }

      String[] lines = this.pipedValue.value().toString().split("\n");
      StringBuilder result = new StringBuilder();
      for (String line : lines) {
         if (line.contains(pattern)) {
            result.append(line).append("\n");
         }
      }

      return new TextValue(result.toString().stripTrailing());
   }

   @Override
   public Value visitExprTypeCast(CompShParser.ExprTypeCastContext ctx) {
      String typeStr = ctx.TYPE().getText();
      Type targetType = Type.fromString(typeStr);
      Value val = visit(ctx.expr());
      return val.convertTo(targetType);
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
   public Value visitDollarChannel(CompShParser.DollarChannelContext ctx) {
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
   public Value visitAllChannels(CompShParser.AllChannelsContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }

   @Override
   public Value visitNoChannel(CompShParser.NoChannelContext ctx) {
      Value res = null;
      return visitChildren(ctx);
      // return res;
   }
}
