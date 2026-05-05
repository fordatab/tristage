package tiger.cli;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import tiger.antlr.tigerLexer;
import tiger.antlr.tigerParser;

public class tigerCLI {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.err.println("usage: java tigerCLI <file.tiger>");
            System.exit(1);
        }

        CharStream input = CharStreams.fromFileName(args[0]);
        tigerLexer  lexer  = new tigerLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tigerParser parser = new tigerParser(tokens);

        ErrorCollector listener = new ErrorCollector();
        lexer.removeErrorListeners();
        parser.removeErrorListeners();

        lexer.addErrorListener(listener);
        parser.addErrorListener(listener);

        parser.tiger_program();

        if (listener.hadError) {
            System.exit(1);
        } else {
            System.out.println("successful");
        }
    }

    /** Collects and prints lexing or parsing errors in required format */
    private static final class ErrorCollector extends BaseErrorListener {
        boolean hadError = false;
        @Override public void syntaxError(Recognizer<?,?> rec, Object offending,
                                          int line, int col, String msg, RecognitionException e) {
            hadError = true;
            System.err.printf("line %d:%d %s%n", line, col, msg);
        }
    }
}
