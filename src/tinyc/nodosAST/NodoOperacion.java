package tinyc.nodosAST;

/**
 * NodoOperacion
 * Representa operaciones aritméticas, relacionales y lógicas.
 * Soporta operadores binarios (izq op der) y unarios (op expr), p.ej. -x, !x.
 */
public class NodoOperacion extends NodoBase {

    private NodoBase opIzquierdo;
    private NodoBase opDerecho;
    private tipoOp   operacion;
    private boolean esUnaria;       // true para -x, !x

    /** Operación binaria: (izq op der) */
    public NodoOperacion(NodoBase opIzquierdo, tipoOp tipoOperacion, NodoBase opDerecho) {
        super();
        this.opIzquierdo = opIzquierdo;
        this.operacion = tipoOperacion;
        this.opDerecho = opDerecho;
        this.esUnaria = false;
    }

    /** Operación unaria: (op expr) — por ejemplo NOT x o -x */
    public NodoOperacion(tipoOp tipoOperacion, NodoBase unico) {
        super();
        /* this.opIzquierdo = null; */
        this.operacion = tipoOperacion;
        this.opDerecho = unico;
        this.esUnaria = true;
    }

    public NodoBase getOpIzquierdo() {
        return opIzquierdo;
    }

    public void setOpIzquierdo(NodoBase opIzquierdo) {
        this.opIzquierdo = opIzquierdo;
    }

    public NodoBase getOpDerecho() {
        return opDerecho;
    }

    public void setOpDerecho(NodoBase opDerecho) {
        this.opDerecho = opDerecho;
    }

    public tipoOp getOperacion() {
        return operacion;
    }

    public boolean getEsUnaria() {
        return esUnaria;
    }

    public void setEsUnaria(boolean esUnaria) {
        this.esUnaria = esUnaria;
    }
}