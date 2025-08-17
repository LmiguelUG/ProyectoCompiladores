package tinyc.nodosAST;

public class NodoDeclaracion extends NodoBase {
    private NodoIdentificador id;

    public NodoDeclaracion(NodoIdentificador id) {
        this.id = id;
    }

    public NodoIdentificador getIdentificador() {
        return id;
    }
}