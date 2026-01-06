public class ArbolesBinarios {

    static void imprimirArbol(Nodo nodo, int nivel) {
        if (nodo != null) {
            imprimirArbol(nodo.derecha, nivel + 1);
            for (int i = 0; i < nivel; i++) {
                System.out.print("             ");
            }
            System.out.println(nodo.dato);
            imprimirArbol(nodo.izquierdo, nivel + 1);
        }
    }

    // Recorrido Inorden (izquierda, raiz, derecha)
    static void inorden(Nodo nodo) {
        if (nodo != null) {
            inorden(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            inorden(nodo.derecha);
        }
    }

    // Recorrido Preorden (raiz, izquierd, derecha)
    static void preorden(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            preorden(nodo.izquierdo);
            preorden(nodo.derecha);
        }
    }

    // Recorrido Postorden (izquierad, derecha, raiz)
    static void postorden(Nodo nodo) {
        if (nodo != null) {
            postorden(nodo.izquierdo);
            postorden(nodo.derecha);
            System.out.print(nodo.dato + " ");
        }
    }

    public static void main(String[] args) {
        Nodo arbolVacio = null;

        Nodo raiz = new Nodo("8");

        raiz.izquierdo = new Nodo("3");

        raiz.derecha = new Nodo("10");

        raiz.izquierdo.izquierdo = new Nodo("1");
        raiz.izquierdo.derecha = new Nodo("6");

        raiz.izquierdo.izquierdo.izquierdo = new Nodo("4");
        raiz.izquierdo.izquierdo.derecha = new Nodo("7");

        raiz.izquierdo.izquierdo.izquierdo.izquierdo = new Nodo("15");
        raiz.izquierdo.izquierdo.izquierdo.derecha = new Nodo("16");

        raiz.izquierdo.izquierdo.izquierdo.izquierdo.izquierdo = new Nodo("17");
        raiz.izquierdo.izquierdo.izquierdo.izquierdo.derecha = new Nodo("18");

        raiz.izquierdo.izquierdo.izquierdo.izquierdo.izquierdo.izquierdo = new Nodo("19");
        raiz.izquierdo.izquierdo.izquierdo.izquierdo.izquierdo.derecha = new Nodo("20");

        raiz.derecha.derecha = new Nodo("14");

        imprimirArbol(raiz, 0);
        System.out.println("\nInorden: ");
        inorden(raiz);
        System.out.println("\nPreorden: ");
        preorden(raiz);
        System.out.println("\nPostorden: ");
        postorden(raiz);
    }
}
