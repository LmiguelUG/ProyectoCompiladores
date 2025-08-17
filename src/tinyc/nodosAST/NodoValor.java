package tinyc.nodosAST;

public class NodoValor extends NodoBase {
    private Integer valor;

    public NodoValor(Integer valor) {
        super();
        this.valor = valor;
    }

    public Integer getValor() {
        return valor;
    }

    public void setValor(Integer valor) {
        this.valor = valor;
    }
}