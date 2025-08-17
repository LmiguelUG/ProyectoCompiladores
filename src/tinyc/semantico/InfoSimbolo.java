package tinyc.semantico;

public class InfoSimbolo {
    private String tipo;
    private int DireccionMemoria;
    private boolean vector;

    public InfoSimbolo(String tipo, int DireccionMemoria, boolean vector) {
        super();
        this.tipo = tipo;
        this.DireccionMemoria = DireccionMemoria;
        this.vector = vector;
    }

    public String getTipo() {
        return tipo;
    }

    public int getDireccionMemoria() {
        return DireccionMemoria;
    }

    public boolean isVector() {
        return vector;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDireccionMemoria(int DireccionMemoria) {
        this.DireccionMemoria = DireccionMemoria;
    }

    public void setVector(boolean vector) {
        this.vector = vector;
    }
}