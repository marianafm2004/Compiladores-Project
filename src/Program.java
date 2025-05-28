import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Program {
    private String stdout;
    private String stderr;
    private String exit;

    public Program(String command) {
        StringBuilder out = new StringBuilder();
        StringBuilder err = new StringBuilder();
        String exitCode = "-1";

        try {
            ProcessBuilder pb = new ProcessBuilder(command.split(" "));
            Process proc = pb.start();
            BufferedReader outReader = new BufferedReader(new InputStreamReader(proc.getInputStream()));
            BufferedReader errReader = new BufferedReader(new InputStreamReader(proc.getErrorStream()));

            String line;
            while ((line = outReader.readLine()) != null) {
                out.append(line).append("\n");
            }
            while ((line = errReader.readLine()) != null) {
                err.append(line).append("\n");
            }

            proc.waitFor();
            exitCode = String.valueOf(proc.exitValue());

        } catch (Exception e) {
            err.append("Erro ao executar comando: ").append(e.getMessage());
        }

        this.stdout = out.toString().trim();
        this.stderr = err.toString().trim();
        this.exit = exitCode;
    }

    public String getStdout() {
        return stdout;
    }

    public String getStderr() {
        return stderr;
    }

    public String getExit() {
        return exit;
    }

    @Override
    public String toString() {
        return stdout;
    }
}
