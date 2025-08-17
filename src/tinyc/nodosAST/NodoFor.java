package tinyc.nodosAST;

public class NodoFor extends NodoBase {

    private NodoIdentificador variableControl;
    private NodoBase expresionInicio;
    private NodoBase expresionFin;
    private NodoBase cuerpo;

    public NodoFor(NodoIdentificador variableControl, NodoBase expresionInicio, NodoBase expresionFin, NodoBase cuerpo) {
        super();
        this.variableControl = variableControl;
        this.expresionInicio = expresionInicio;
        this.expresionFin = expresionFin;
        this.cuerpo = cuerpo;
    }

    public NodoFor() {
        super();
    }

    public NodoIdentificador getVariableControl() {
        return variableControl;
    }

    public void setVariableControl(NodoIdentificador variableControl) {
        this.variableControl = variableControl;
    }

    public NodoBase getExpresionInicio() {
        return expresionInicio;
    }

    public void setExpresionInicio(NodoBase expresionInicio) {
        this.expresionInicio = expresionInicio;
    }

    public NodoBase getExpresionFin() {
        return expresionFin;
    }

    public void setExpresionFin(NodoBase expresionFin) {
        this.expresionFin = expresionFin;
    }

    public NodoBase getCuerpo() {
        return cuerpo;
    }

    public void setCuerpo(NodoBase cuerpo) {
        this.cuerpo = cuerpo;
    }
}