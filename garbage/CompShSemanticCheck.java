@SuppressWarnings("CheckReturnValue")
public class CompShSemanticCheck extends CompShParserBaseVisitor<Value> {

    @Override
    public Value visitAdd(CompShParser.AddContext ctx) {

      // visits both sides of the expression
      Value left = visit(ctx.exprAdd());
      Value right = visit(ctx.exprMult());


      // option 1 -> numeric sum
      if (left.isNumeric() && right.isNumeric()) {

        // in case one of the sides is real
        // converts each side to String and then transforms in Double
        if (left.type.equals("real") || right.type.equals("real")) {

          double left_d = Double.parseDouble(left.value.toString());
          double right_d = Double.parseDouble(right.value.toString());
          
          return new Value("real", left_d + right_d);
        }


        // in case the first doesn't happen, it means that both sides are Integer
        else {

          int left_i = (Integer) left.value;
          int right_i = (Integer) right.value;

          return new Value("integer", left_i + right_i);
        }
      }


      // option 2 -> text concatenation
      else if (left.isText() || right.isText()) {

        String left_s = left.value.toString();
        String right_s = right.value.toString();

        return new Value("text", left_s + right_s);
      }



      // option 3 -> errors
      else {
        System.err.println("Error: invalid operator '+' between " + left.type + " and " + right.type);
        return null;
      }
    }




    @Override
    public Value visitSub(CompShParser.SubContext ctx) {
      
      Value left = visit(ctx.exprAdd());
      Value right = visit(ctx.exprMult());


      // in sub, both sides have to be numeric
      if (left.isNumeric() && right.isNumeric()) {

        if (left.type.equals("real") || right.type.equals("real")) {

          double left_d = Double.parseDouble(left.value.toString());
          double right_d = Double.parseDouble(right.value.toString());
          
          return new Value("real", left_d - right_d);
        }

        else {

          int left_i = (Integer) left.value;
          int right_i = (Integer) right.value;

          return new Value("integer", left_i - right_i);
        }
      }

      else {
        System.err.println("Error: invalid operator '-' between " + left.type + " and " + right.type);
        return null;
      }

    }



    @Override
    public Value visitToMult(CompShParser.ToMultContext ctx) {
      
      return visit(ctx.exprMult());
    }




    @Override
    public Value visitMul(CompShParser.MulContext ctx) {
      
      Value left = visit(ctx.exprMult());
      Value right = visit(ctx.exprAtom());


      // in mul, both sides have to be numeric
      if (left.isNumeric() && right.isNumeric()) {

        if (left.type.equals("real") || right.type.equals("real")) {

          double left_d = Double.parseDouble(left.value.toString());
          double right_d = Double.parseDouble(right.value.toString());
          
          return new Value("real", left_d * right_d);
        }

        else {

          int left_i = (Integer) left.value;
          int right_i = (Integer) right.value;

          return new Value("integer", left_i * right_i);
        }
      }

      else {
        System.err.println("Error: invalid operator '*' between " + left.type + " and " + right.type);
        return null;
      }
    }



    @Override
    public Value visitDiv(CompShParser.DivContext ctx) {
      
      Value left = visit(ctx.exprMult());
      Value right = visit(ctx.exprAtom());


      // in div, both sides have to be numeric
      if (left.isNumeric() && right.isNumeric()) {

        if (left.type.equals("real") || right.type.equals("real")) {

          double left_d = Double.parseDouble(left.value.toString());
          double right_d = Double.parseDouble(right.value.toString());
          
          return new Value("real", left_d / right_d);
        }

        else {

          int left_i = (Integer) left.value;
          int right_i = (Integer) right.value;

          return new Value("integer", left_i / right_i);
        }
      }

      else {
        System.err.println("Error: invalid operator '/' between " + left.type + " and " + right.type);
        return null;
      }
    }




    @Override
    public Value visitToAtom(CompShParser.ToAtomContext ctx) {
      
      return visit(ctx.exprAtom());
    }



    @Override
    public Value visitParens(CompShParser.ParensContext ctx) {
      
      return visit(ctx.expr());
    }



    @Override
    public Value visitInteger(CompShParser.IntegerContext ctx) {
      int val = Integer.parseInt(ctx.INT().getText());
      return new Value("integer", val);
    }


    @Override
    public Value visitReal(CompShParser.RealContext ctx) {
      double val = Double.parseDouble(ctx.REAL().getText());
      return new Value("real", val);
    }


    @Override
    public Value visitText(CompShParser.TextContext ctx) {
      String val = ctx.STRING().getText();
      val = val.substring(1, val.length() - 1);  // remove as aspas
      return new Value("text", val);
    }


}