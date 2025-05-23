import java.io.IOException;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import org.stringtemplate.v4.*;

public class CompShMain {
    public static void main(String[] args) {
        try {
            CharStream input = CharStreams.fromStream(System.in);
            CompShLexer lexer = new CompShLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            CompShParser parser = new CompShParser(tokens);
            ParseTree tree = parser.program();

            if (parser.getNumberOfSyntaxErrors() == 0) {
                // print LISP-style tree:
                // System.out.println(tree.toStringTree(parser));
                
                //CompShSemanticCheck visitor0 = new CompShSemanticCheck();
                //visitor0.visit(tree);
    
                //CompShExecutor executor = new CompShExecutor();
                //executor.visit(tree);
    
                VisitorStringTemplate visitor1 = new VisitorStringTemplate();
                ST program = visitor1.visit(tree);
                System.out.println(program.render());
             }

            // CompShSemanticCheck checker = new CompShSemanticCheck();
            // checker.visit(tree);
            
            // if (checker.hasErrors()) {
            //     System.err.println("Semantic errors found. Compilation aborted.");
            //     return;
            // }
            // System.out.println("Semantic analysis completed successfully - no errors found");
            

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
