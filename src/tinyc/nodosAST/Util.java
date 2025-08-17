package tinyc.nodosAST;

public class Util {

    static int sangria = 0;

    // Imprime recursivamente el AST con sangria
    public static void imprimirAST(NodoBase raiz){
        // Si la raíz NO es un nodo real (es solo un contenedor), empezamos por su hijo derecho
        if (raiz != null && !(raiz instanceof NodoIf) &&
                !(raiz instanceof NodoRepeat) &&
                !(raiz instanceof NodoAsignacion) &&
                !(raiz instanceof NodoLeer) &&
                !(raiz instanceof NodoEscribir) &&
                !(raiz instanceof NodoOperacion) &&
                !(raiz instanceof NodoValor) &&
                !(raiz instanceof NodoIdentificador))
        {
            // Saltamos directamente al primer hermano real
            raiz = raiz.getHermanoDerecha();
        }

        sangria += 2;
        while (raiz != null) {
            printSpaces();

            if (raiz instanceof NodoIf)
                System.out.println("IF");
            else if (raiz instanceof NodoRepeat)
                System.out.println("REPEAT");
            else if (raiz instanceof NodoAsignacion)
                System.out.println("ASIGNACION a: "+((NodoAsignacion)raiz).getIdentificador().getNombre());
            else if (raiz instanceof NodoLeer)
                System.out.println("READ "+((NodoLeer)raiz).getIdentificador().getNombre());
            else if (raiz instanceof NodoEscribir)
                System.out.println("WRITE");
            else if (raiz instanceof NodoOperacion
                    || raiz instanceof NodoValor
                    || raiz instanceof NodoIdentificador )
                imprimirNodo(raiz);
            else if (raiz instanceof NodoDeclaracion)
                System.out.println("DECLARACION: "+ ((NodoDeclaracion)raiz).getIdentificador().getNombre());
            else if (raiz instanceof NodoFor)
                System.out.println("FOR");
            else if (raiz instanceof NodoReturn)
                System.out.println("RETURN");
            else if (raiz instanceof NodoFuncionDecl)
                System.out.println("FUNCTION "+((NodoFuncionDecl)raiz).getNombre());
            else
                System.out.println("<<NodoBase vacio>>");

            // Recorrido recursivo
            if (raiz instanceof NodoIf) {
                printSpaces(); System.out.println(" THEN:");
                imprimirAST(((NodoIf)raiz).getBloqueThen());
                if(((NodoIf)raiz).getBloqueElse()!=null){
                    printSpaces(); System.out.println(" ELSE:");
                    imprimirAST(((NodoIf)raiz).getBloqueElse());
                }
            }
            else if (raiz instanceof NodoRepeat) {
                printSpaces(); System.out.println(" BODY:");
                imprimirAST(((NodoRepeat)raiz).getCuerpo());
                printSpaces(); System.out.println(" UNTIL:");
                imprimirAST(((NodoRepeat)raiz).getPrueba());
            }
            else if (raiz instanceof NodoAsignacion) {
                imprimirAST(((NodoAsignacion)raiz).getExpresion());
            }
            else if (raiz instanceof NodoEscribir) {
                imprimirAST(((NodoEscribir)raiz).getExpresion());
            }
            else if (raiz instanceof NodoOperacion) {
                printSpaces(); System.out.println(" LEFT:");
                imprimirAST(((NodoOperacion)raiz).getOpIzquierdo());
                printSpaces(); System.out.println(" RIGHT:");
                imprimirAST(((NodoOperacion)raiz).getOpDerecho());
            }


            raiz = raiz.getHermanoDerecha();
        }
        sangria -= 2;
    }

    static void printSpaces(){
        for(int i=0;i<sangria;i++) System.out.print(" ");
    }

    static void imprimirNodo(NodoBase raiz){
        if(raiz instanceof NodoValor){
            System.out.println("NUM("+ ((NodoValor)raiz).getValor()+")");
        }
        else if (raiz instanceof NodoIdentificador){
            System.out.println("ID("+ ((NodoIdentificador)raiz).getNombre()+")");
        }
        else if (raiz instanceof NodoOperacion){
            tipoOp op=((NodoOperacion)raiz).getOperacion();
            System.out.println("OP("+op+")");
        }
    }
}