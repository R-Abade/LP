package org.example;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 * Ponto de entrada para análise léxica e sintática da linguagem MiniLang.
 */
public class Main {

    /**
     * Executa o parser da MiniLang a partir de um arquivo (via argumento) ou da entrada padrão.
     *
     * @param args argumentos de linha de comando; opcionalmente o caminho de um arquivo fonte.
     */
    public static void main(String[] args) {
        CharStream inputStream = readInput(args);
        if (inputStream == null) {
            return;
        }

        MiniLangLexer lexer = new MiniLangLexer(inputStream);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        MiniLangParser parser = new MiniLangParser(tokens);

        ParseTree tree = parser.program();
        System.out.println(tree.toStringTree(parser));
    }

    private static CharStream readInput(String[] args) {
        if (args.length > 0) {
            try {
                return CharStreams.fromPath(Path.of(args[0]));
            } catch (IOException e) {
                System.err.println("Erro ao ler o arquivo: " + e.getMessage());
                return null;
            }
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite uma expressão: ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            return CharStreams.fromString(scanner.nextLine());
        }
    }
}
