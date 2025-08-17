package tinyc.nodosAST;

import java.util.List;

public class NodoFuncionDecl extends NodoBase {

    private String nombre;
    private List<NodoParam> parametros;   // lista ordenada de parámetros
    private NodoBase cuerpo;

    public NodoFuncionDecl(String nombre, List<NodoParam> parametros, NodoBase cuerpo) {
        this.nombre = nombre;
        this.parametros = parametros;
        this.cuerpo = cuerpo;
    }

    public String getNombre() {
        return nombre;
    }

    public List<NodoParam> getParametros() {
        return parametros;
    }

    public NodoBase getCuerpo() {
        return cuerpo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setParametros(List<NodoParam> parametros) {
        this.parametros = parametros;
    }

    public void setCuerpo(NodoBase cuerpo) {
        this.cuerpo = cuerpo;
    }
}