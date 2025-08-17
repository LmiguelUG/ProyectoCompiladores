package tinyc.nodosAST;

public class NodoLeer extends NodoBase {

    private NodoIdentificador  identificador;

    public NodoLeer(NodoIdentificador identificador) {
        super();
        this.identificador = identificador;
    }

    public NodoLeer() {
        super();
        this.identificador = null;
    }

    public NodoIdentificador getIdentificador() {
        return identificador;
    }

    public void setIdentificador(NodoIdentificador identificador) {
        this.identificador = identificador;
    }

}
