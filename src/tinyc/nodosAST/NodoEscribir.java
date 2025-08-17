package tinyc.nodosAST;

public class NodoEscribir extends NodoBase {

    private NodoBase expresion;

    public NodoEscribir(NodoBase expresion) {
        super();
        this.expresion = expresion;
    }

    public NodoEscribir() {
        super();
        this.expresion = null;
    }

    public NodoBase getExpresion() {
        return expresion;
    }

    public void setExpresion(NodoBase expresion) {
        this.expresion = expresion;
    }
}