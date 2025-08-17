package tinyc;

import java.io.FileReader;

import java_cup.runtime.Symbol;
import java_cup.runtime.ComplexSymbolFactory;

public class TestLexico {
    public static void main(String[] args) throws Exception {
        ComplexSymbolFactory sf = new ComplexSymbolFactory();
        Lexico lexico = new Lexico(new FileReader("prueba.tny"), sf);

        Symbol token;
        while ((token = lexico.next_token()).sym != sym.EOF) {
            System.out.println("Token: " + sym.terminalNames[token.sym] +
                    " | Valor: " + token.value);
        }
    }
}