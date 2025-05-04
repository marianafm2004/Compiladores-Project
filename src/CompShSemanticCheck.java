@SuppressWarnings("CheckReturnValue")
public class CompShSemanticCheck extends CompShParserBaseVisitor<Boolean> {

  @Override
  public Boolean visitProgram(CompShParser.ProgramContext ctx) {
    Boolean res = null;
    return visitChildren(ctx);
    // return res;
  }

  @Override
  public Boolean visitStatExecute(CompShParser.StatExecuteContext ctx) {
    Boolean res = true;

    if (ctx.execute() == null) {
      return false;
    }

    res = visit(ctx.execute());

    if (!res || res == null) {
      return false;
    }

    return true;
  }

  @Override
  public Boolean visitExecuteString(CompShParser.ExecuteStringContext ctx) {
    Boolean res = true;

    String externalProgram = ctx.string.getText();
    externalProgram = externalProgram.substring(1, externalProgram.length() - 1); // remove "" from string

    try {
      // support "ls -la" kind of commands
      String[] command = externalProgram.split("\\s+");

      ProcessBuilder pb = new ProcessBuilder(command);
      pb.inheritIO(); // pass output/error to the console

      Process process = pb.start();
      int exitCode = process.waitFor();

      return exitCode == 0;

    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }

  }

  @Override
  public Boolean visitExecuteId(CompShParser.ExecuteIdContext ctx) {
    Boolean res = null;
    return visitChildren(ctx);
    // return res;
  }
}
