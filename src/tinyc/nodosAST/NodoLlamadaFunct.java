package tinyc.nodosAST;

import java.util.List;

/** Llamada a función: nombre y argumentos */
public class NodoLlamadaFunct extends NodoBase {

    private String nombre;
    private List<NodoBase> argumentos;

    public NodoLlamadaFunct(String nombre, List<NodoBase> argumentos) {
        this.nombre = nombre;
        this.argumentos = argumentos;
    }

    public String getNombre() {
        return nombre;
    }

    public List<NodoBase> getArgumentos() {
        return argumentos;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setArgumentos(List<NodoBase> argumentos) {
        this.argumentos = argumentos;
    }
}