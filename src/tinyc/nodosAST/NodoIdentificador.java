package tinyc.nodosAST;

public class NodoIdentificador extends NodoBase {

    private String nombre;

    public NodoIdentificador(String nombre) {
        super();
        this.nombre = nombre;
    }

    public NodoIdentificador() {
        super();
        this.nombre = "";
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
