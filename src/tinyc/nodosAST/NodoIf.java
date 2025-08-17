package tinyc.nodosAST;

public class NodoIf extends NodoBase {

    private NodoBase condicion;   // Expresión que se evalúa
    private NodoBase bloqueThen;  // Bloque si la condición es verdadera
    private NodoBase bloqueElse;  // Bloque si la condición es falsa (opcional)

    public NodoIf(NodoBase condicion, NodoBase bloqueThen, NodoBase bloqueElse) {
        super();
        this.condicion = condicion;
        this.bloqueThen = bloqueThen;
        this.bloqueElse = bloqueElse;
    }

    public NodoIf(NodoBase condicion, NodoBase bloqueThen) {
        super();
        this.condicion = condicion;
        this.bloqueThen = bloqueThen;
        this.bloqueElse = null;
    }

    public NodoBase getCondicion() {
        return condicion;
    }

    public void setCondicion(NodoBase condicion) {
        this.condicion = condicion;
    }

    public NodoBase getBloqueThen() {
        return bloqueThen;
    }

    public void setBloqueThen(NodoBase bloqueThen) {
        this.bloqueThen = bloqueThen;
    }

    public NodoBase getBloqueElse() {
        return bloqueElse;
    }

    public void setBloqueElse(NodoBase bloqueElse) {
        this.bloqueElse = bloqueElse;
    }
}