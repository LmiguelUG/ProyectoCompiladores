package tinyc.nodosAST;



public class NodoParam extends NodoBase {

    private String nombre;
    private boolean vector;

    public NodoParam(String nombre, boolean vector) {
        this.nombre = nombre;
        this.vector = vector;
    }

    public NodoParam(String nombre) {
        this(nombre, false);
    }

    public boolean isVector() {
        return vector;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}