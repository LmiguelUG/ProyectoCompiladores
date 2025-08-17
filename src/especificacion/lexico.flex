package tinyc;

import java_cup.runtime.Symbol;
import java_cup.runtime.SymbolFactory;
import java_cup.runtime.ComplexSymbolFactory;
import java_cup.runtime.ComplexSymbolFactory.Location;
import java.io.Reader;

%%
%cup           /* Integra con CUP (usa sym) para el analizador sintactico    */
%line          /* rastrear número de línea (yyline, base 0)  de analisis CUP */
%column        /* rastrear columna (yycolumn, base 0) de analisis CUP        */
%class Lexico  /* Nombre de la clase generada por el analizador Lexico       */

/* Estado léxico para comentarios de bloque */
%x COMMENT
/* -------------------- CÓDIGO JAVA -------------------- */
%{
	public Lexico(Reader r, SymbolFactory sfArg){ /* Constructor */
        this(r);


        if (sfArg instanceof ComplexSymbolFactory) {
            this.sf = (ComplexSymbolFactory) sfArg;
        } else {
            this.sf = new ComplexSymbolFactory();
        }

		lineanum = 0;
		debug = true;
	}

    private ComplexSymbolFactory sf;
	private int lineanum;
	private boolean debug;

	/** Helpers para fabricar símbolos con o sin valor */
    private Symbol sym(int id) {
        return sf.newSymbol(
            sym.terminalNames[id],
            id,
            new Location(yyline+1, yycolumn+1),
            new Location(yyline+1, yycolumn+yylength())
        );
    }

    private Symbol sym(int id, Object val) {
        return sf.newSymbol(
            sym.terminalNames[id],
            id,
            new Location(yyline+1, yycolumn+1),
            new Location(yyline+1, yycolumn+yylength()),
            val
        );
    }


    /** Mapa de palabras reservadas */
    private java.util.Map<String,Integer> KW = new java.util.HashMap<>();
    {
        /** Base Tiny */
        KW.put("read",     sym.READ);
        KW.put("write",    sym.WRITE);
        KW.put("if",       sym.IF);
        KW.put("then",     sym.THEN);
        KW.put("else",     sym.ELSE);
        KW.put("repeat",   sym.REPEAT);
        KW.put("until",    sym.UNTIL);
        KW.put("end",      sym.END);

        /** Instrucción extra sugerida */
        KW.put("for",      sym.FOR);
        KW.put("to",       sym.TO);
        KW.put("do",       sym.DO);

        /** Variables-funciones */
        KW.put("var",      sym.VAR);
        KW.put("function", sym.FUNCTION);
        KW.put("return",   sym.RETURN);

    }

    /** Decidamos si es keyword o identificador */
    private Symbol keywordOrId(String text) {
        Integer t = KW.get(text);
        return (t != null) ? sym(t) : sym(sym.ID, text);
    }

%}

/* -------------------- DEFINICIONES REGEX -------------------- */

/* Dígito único (0-9) */
DIG           = [0-9]

/* Número entero positivo (uno o más dígitos) */
INT           = {DIG}+

/* Letra inicial para identificadores (A-Z, a-z, y guion bajo) */
ID_START      = [A-Za-z_]

/* Parte interna de un identificador (letra, dígito o guion bajo) */
ID_PART       = [A-Za-z_0-9]

/* Identificador completo: empieza con letra o _, luego letras/dígitos/_ */
ID            = {ID_START}{ID_PART}*

/* Letra */
LETTER = [a-zA-Z]

/* Identificador solo letras */
ID_LETTERS = {LETTER}+

/* Secuencia de salto de línea (varias formas según SO) */
NL = \r|\n|\r\n

/* Espacio en blanco (espacio, tab) */
WS = [ \t]+

/* -------------------- REGLAS LÉXICAS -------------------- */
%%

/* --------- espacios y comentarios (se ignoran) --------- */
{WS}                               { /* skip */ }
"//".*                             { /* comentario de línea */ }
"/*"                               { yybegin(COMMENT); }
<COMMENT>"*/"                      { yybegin(YYINITIAL); }
<COMMENT>{NL}                      { /* mantener contador de líneas/columnas */ }
<COMMENT>.                         { /* consumir comentario */ }

/* ---------------- palabras reservadas / identificadores ---------------- */
{ID}                               { return keywordOrId(yytext()); }

/* ---------------- números ---------------- */
{INT}                              { return sym(sym.NUM, yytext()); }

/* ---------------- operadores y signos ---------------- */
/* Asignación Tiny */
":="                               { return sym(sym.ASSIGN); }

/* Relacionales completos */
"=="                               { return sym(sym.EQ); }
"!="                               { return sym(sym.NEQ); }
"<="                               { return sym(sym.LE); }
">="                               { return sym(sym.GE); }
"<"                                { return sym(sym.LT); }
">"                                { return sym(sym.GT); }

/* Aritméticos completos */
"+"                                { return sym(sym.PLUS); }
"-"                                { return sym(sym.MINUS); }
"*"                                { return sym(sym.TIMES); }
"/"                                { return sym(sym.OVER); }
"%"                                { return sym(sym.MOD); }
"^"                                { return sym(sym.POW); }

/* Lógicos (por si los usamos en condiciones) */
"&&"                               { return sym(sym.AND); }
"||"                               { return sym(sym.OR);  }
"!"                                { return sym(sym.NOT); }

/* Separadores / agrupadores */
"("                                { return sym(sym.LPAREN); }
")"                                { return sym(sym.RPAREN); }
"["                                { return sym(sym.LBRACKET); }  /* vectores 1D */
"]"                                { return sym(sym.RBRACKET); }
"{"                                { return sym(sym.LBRACE); }    /* opcional, útil para bloques */
"}"                                { return sym(sym.RBRACE); }
";"                                { return sym(sym.SEMI); }
","                                { return sym(sym.COMMA); }

/* ---------------- fin de archivo ---------------- */
<<EOF>>                            { return sym(sym.EOF); }

/* ---------------- errores léxicos ---------------- */
{NL}                               { /* actualizar línea/columna */ }
.                                  {
                                     throw new Error(
                                       "Caracter inesperado '"+yytext()+
                                       "' en línea "+(yyline+1)+", columna "+(yycolumn+1));
                                   }



