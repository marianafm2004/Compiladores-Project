public class ProgramResult {
  public final String stdout;
  public final String stderr;
  public final int exitValue;

  public ProgramResult(String out, String err, int code) {
    this.stdout = out;
    this.stderr = err;
    this.exitValue = code;
  }

  @Override
  public String toString() {
    return stdout; // default: show only stdout
  }
}
