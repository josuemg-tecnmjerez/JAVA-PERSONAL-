public class ArbolBinario {

    NodoArbol raiz;

    public ArbolBinario() {
        raiz = null;
    }

    // Metodo para insertar un nodo en el arbol
    public void agregarNodo(int d, String nom) {

        NodoArbol nuevo = new NodoArbol(d, nom);

        if (raiz == null) {
            raiz = nuevo;
        } else {

            NodoArbol auxiliar = raiz;
            NodoArbol padre;

            while (true) {

                padre = auxiliar;

                if (d < auxiliar.dato) {

                    auxiliar = auxiliar.hijoIzquierdo;

                    if (auxiliar == null) {
                        padre.hijoIzquierdo = nuevo;
                        return;
                    }

                } else {

                    auxiliar = auxiliar.hijoDerecho;

                    if (auxiliar == null) {
                        padre.hijoDerecho = nuevo;
                        return;
                    }
                }
            }
        }
    }

    // Metodo para saber cuando el arbol esta vacio
    public boolean estaVacio() {
        return raiz == null;
    }

    // Metodo para recorrer el arbol en Inorden
    public void inOrden(NodoArbol r) {

        if (r != null) {
            inOrden(r.hijoIzquierdo);
            System.out.println(r);
            inOrden(r.hijoDerecho);
        }
    }

    // Metodo para recorrer el arbol en Preorden
    public void preOrden(NodoArbol r) {

        if (r != null) {
            System.out.println(r);
            preOrden(r.hijoIzquierdo);
            preOrden(r.hijoDerecho);
        }
    }

    // Metodo para recorrer el arbol en Postorden
    public void postOrden(NodoArbol r) {

        if (r != null) {
            postOrden(r.hijoIzquierdo);
            postOrden(r.hijoDerecho);
            System.out.println(r);
        }
    }

    // Metodo para buscar un dato
    public NodoArbol buscarNodo(int d) {

        NodoArbol auxiliar = raiz;

        while (auxiliar != null) {

            if (auxiliar.dato == d) {
                return auxiliar;
            }

            if (d < auxiliar.dato) {
                auxiliar = auxiliar.hijoIzquierdo;
            } else {
                auxiliar = auxiliar.hijoDerecho;
            }
        }

        return null;
    }

    // Metodo para mostrar el dato menor
    public NodoArbol mostrarMenor() {

        if (raiz == null) {
            return null;
        }

        NodoArbol auxiliar = raiz;

        while (auxiliar.hijoIzquierdo != null) {
            auxiliar = auxiliar.hijoIzquierdo;
        }

        return auxiliar;
    }

    // Metodo para mostrar el dato mayor
    public NodoArbol mostrarMayor() {

        if (raiz == null) {
            return null;
        }

        NodoArbol auxiliar = raiz;

        while (auxiliar.hijoDerecho != null) {
            auxiliar = auxiliar.hijoDerecho;
        }

        return auxiliar;
    }

    // Metodo para eliminar un nodo
    public boolean eliminarNodo(int d) {

        NodoArbol auxiliar = raiz;
        NodoArbol padre = raiz;

        boolean esHijoIzquierdo = true;

        // Buscar el nodo que queremos eliminar
        while (auxiliar.dato != d) {

            padre = auxiliar;

            if (d < auxiliar.dato) {
                esHijoIzquierdo = true;
                auxiliar = auxiliar.hijoIzquierdo;
            } else {
                esHijoIzquierdo = false;
                auxiliar = auxiliar.hijoDerecho;
            }

            // El dato no se encontro
            if (auxiliar == null) {
                return false;
            }
        }

        // Caso 1: El nodo no tiene hijos
        if (auxiliar.hijoIzquierdo == null
                && auxiliar.hijoDerecho == null) {

            if (auxiliar == raiz) {
                raiz = null;
            } else if (esHijoIzquierdo) {
                padre.hijoIzquierdo = null;
            } else {
                padre.hijoDerecho = null;
            }
        }

        // Caso 2: El nodo solamente tiene hijo izquierdo
        else if (auxiliar.hijoDerecho == null) {

            if (auxiliar == raiz) {
                raiz = auxiliar.hijoIzquierdo;
            } else if (esHijoIzquierdo) {
                padre.hijoIzquierdo = auxiliar.hijoIzquierdo;
            } else {
                padre.hijoDerecho = auxiliar.hijoIzquierdo;
            }
        }

        // Caso 3: El nodo solamente tiene hijo derecho
        else if (auxiliar.hijoIzquierdo == null) {

            if (auxiliar == raiz) {
                raiz = auxiliar.hijoDerecho;
            } else if (esHijoIzquierdo) {
                padre.hijoIzquierdo = auxiliar.hijoDerecho;
            } else {
                padre.hijoDerecho = auxiliar.hijoDerecho;
            }
        }

        // Caso 4: El nodo tiene dos hijos
        else {

            NodoArbol reemplazo = obtenerReemplazo(auxiliar);

            if (auxiliar == raiz) {
                raiz = reemplazo;
            } else if (esHijoIzquierdo) {
                padre.hijoIzquierdo = reemplazo;
            } else {
                padre.hijoDerecho = reemplazo;
            }

            reemplazo.hijoIzquierdo = auxiliar.hijoIzquierdo;
        }

        return true;
    }

    // Metodo para obtener el nodo que reemplazara al eliminado
    public NodoArbol obtenerReemplazo(NodoArbol nodoReemplazo) {

        NodoArbol padreReemplazo = nodoReemplazo;
        NodoArbol reemplazo = nodoReemplazo;
        NodoArbol auxiliar = nodoReemplazo.hijoDerecho;

        while (auxiliar != null) {

            padreReemplazo = reemplazo;
            reemplazo = auxiliar;
            auxiliar = auxiliar.hijoIzquierdo;
        }

        if (reemplazo != nodoReemplazo.hijoDerecho) {

            padreReemplazo.hijoIzquierdo = reemplazo.hijoDerecho;
            reemplazo.hijoDerecho = nodoReemplazo.hijoDerecho;
        }

        return reemplazo;
    }
}
