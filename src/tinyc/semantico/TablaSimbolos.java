package tinyc.semantico;

import tinyc.nodosAST.*;
import java.util.*;

public class TablaSimbolos {
    private Stack<Map<String,InfoSimbolo>> pila;        /* Pila de ámbitos: cada uno es un Map(nombre → RegistroSimbolo) */
    private int direccion;                              /* Contador de las localidades de memoria asignadas a la tabla */

    public TablaSimbolos() {
        super();
        pila = new Stack<>();
        pila.push(new HashMap<>());                      /* Creamcón del ámbito global */
        direccion = 0;
    }

    /* ambitos */
    public void nuevoAmbito() {
        pila.push(new HashMap<>());
    }

    public void cerrarAmbito() {
        if (pila.size() > 1) {
            pila.pop();
        }
    }

    /* true si el simbolo es nuevo en el ambito; no existe se insertará; false ya existe en el ambito; no se vuelve a insertar */
    public boolean InsertarSimbolo(String identificador, String tipo, boolean esVector){
        Map<String,InfoSimbolo> ambitoActual = pila.peek();

        if (ambitoActual.containsKey(identificador)) {
            return false;
        }

        ambitoActual.put(identificador, new InfoSimbolo(tipo, direccion++, esVector));
        return true;
    }

    /* Busca un símbolo recorriendo los ámbitos desde el más interno. */
    public InfoSimbolo BuscarSimbolo(String identificador){
        for (int i = pila.size() - 1; i >= 0; i--) {
            Map<String, InfoSimbolo> ambito = pila.get(i);
            if (ambito.containsKey(identificador)) {
                return ambito.get(identificador);
            }
        }
        return null;
    }

    public void cargarTabla(NodoBase raiz){
        while (raiz != null) {

            if (raiz instanceof NodoIdentificador) {
                if (BuscarSimbolo(((NodoIdentificador) raiz).getNombre()) == null) {
                    InsertarSimbolo(((NodoIdentificador) raiz).getNombre(), "INT", false);
                }
            }

            /* Hacemos el recorrido recursivo */
            if (raiz instanceof  NodoIf){
                cargarTabla(((NodoIf)raiz).getCondicion());
                cargarTabla(((NodoIf)raiz).getBloqueThen());

                if(((NodoIf)raiz).getBloqueElse()!=null){
                    cargarTabla(((NodoIf)raiz).getBloqueElse());
                }
            }
            else if (raiz instanceof  NodoRepeat){
                cargarTabla(((NodoRepeat)raiz).getCuerpo());
                cargarTabla(((NodoRepeat)raiz).getPrueba());
            }
            else if (raiz instanceof  NodoAsignacion)
                cargarTabla(((NodoAsignacion)raiz).getExpresion());

            else if (raiz instanceof  NodoEscribir)
                cargarTabla(((NodoEscribir)raiz).getExpresion());

            else if (raiz instanceof NodoOperacion){
                cargarTabla(((NodoOperacion)raiz).getOpIzquierdo());
                cargarTabla(((NodoOperacion)raiz).getOpDerecho());
            }
            else if (raiz instanceof NodoIndice) {
                String nombreVec = ((NodoIndice) raiz).getNombre();
                InfoSimbolo info = BuscarSimbolo(nombreVec);
                if (info == null) {
                    // no estaba → lo insertamos como INT y marcamos que es vector
                    InsertarSimbolo(nombreVec, "INT", true);
                } else {
                    // ya existía como escalar → lo marcamos como vector
                    info.setVector(true);
                }
            }
            if (raiz instanceof NodoFuncionDecl) {
                nuevoAmbito();                    // entramos a función

                // Insertamos los parámetros en la tabla como variables locales
                NodoFuncionDecl f = (NodoFuncionDecl) raiz;
                for (NodoParam p : f.getParametros()) {
                    if (BuscarSimbolo(p.getNombre()) == null) {
                        InsertarSimbolo(p.getNombre(),"INT", p.isVector());

                    }
                }

                cargarTabla(f.getCuerpo());
                cerrarAmbito();                   // salimos de la función
            }

            // Recorremos el siguiente hermano
            raiz = raiz.getHermanoDerecha();
        }
    }

    /** Muestra todos los ámbitos y sus símbolos */
    public void imprimirTabla(){
        System.out.println("*** Tabla de Símbolos ***");
        for (int i = 0; i < pila.size(); i++) {
            Map<String,InfoSimbolo> amb = pila.get(i);
            System.out.println("ambito "+ i + " : ");
            for (String nombre : amb.keySet()) {
                InfoSimbolo info = amb.get(nombre);
                System.out.println("  " + nombre + " -> dir=" + info.getDireccionMemoria()
                        + "  tipo=" + info.getTipo()
                        + (info.isVector()? " (vector)" : ""));
            }
        }
    }

    public int getDireccion(String Clave) {
        return BuscarSimbolo(Clave).getDireccionMemoria();
    }
}