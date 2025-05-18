import java.io.IOException;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

public class CompShMain {
    public static void main(String[] args) {
        try {
            CharStream input = CharStreams.fromStream(System.in);
            CompShLexer lexer = new CompShLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            CompShParser parser = new CompShParser(tokens);
            ParseTree tree = parser.program();

            CompShSemanticCheck checker = new CompShSemanticCheck();
            checker.visit(tree);
            
            if (checker.hasErrors()) {
                System.err.println("Semantic errors found. Compilation aborted.");
                return;
            }
            System.out.println("Semantic analysis completed successfully - no errors found");
            

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
