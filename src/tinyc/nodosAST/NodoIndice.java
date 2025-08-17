package tinyc.nodosAST;

public class NodoIndice extends NodoBase {

    private String nombre;     // identificador del arreglo
    private NodoBase indice;   // expresión que representa el índice

    public NodoIndice(String nombre, NodoBase indice) {
        super();
        this.nombre = nombre;
        this.indice = indice;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public NodoBase getIndice() {
        return indice;
    }

    public void setIndice(NodoBase indice) {
        this.indice = indice;
    }
}