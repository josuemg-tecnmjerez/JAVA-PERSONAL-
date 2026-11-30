

import java.util.LinkedList;

public class VerticeAdy {

    String nombre;
    int numVertice;

    LinkedList<Integer> listaAdy;

    public VerticeAdy(String x) {
        nombre = x;
        numVertice = -1;
        listaAdy = new LinkedList<>();
    }

    public String nomVertice() {
        return nombre;
    }

    public void asigVert(int n) {
        numVertice = n;
    }

    public boolean equals(VerticeAdy v) {
        return nombre.equals(v.nombre);
    }

    @Override
    public String toString() {
        return nombre;
    }
}