

import java.util.LinkedList;
import java.util.Queue;

public class GrafoAdcia {

    int numVerts;

    private static final int MAX_VERTS = 20;

    VerticeAdy[] tablAdc;

    public GrafoAdcia() {
        this(MAX_VERTS);
    }

    public GrafoAdcia(int mx) {
        if (mx <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero");
        }

        tablAdc = new VerticeAdy[mx];
        numVerts = 0;
    }

    public void nuevoVertice(String nom) {
        validarNombre(nom);

        if (numVertice(nom) == -1) {
            if (numVerts == tablAdc.length) {
                throw new IllegalStateException("Se alcanzo la capacidad maxima de vertices");
            }

            VerticeAdy v = new VerticeAdy(nom);

            v.asigVert(numVerts);

            tablAdc[numVerts++] = v;
        }
    }

    public int numVertice(String nombre) {
        if (nombre == null) {
            return -1;
        }

        for (int i = 0; i < numVerts; i++) {

            if (tablAdc[i].nomVertice().equals(nombre)) {
                return i;
            }
        }

        return -1;
    }

    public void nuevoArco(String origen, String destino) {

        int vo = numVertice(origen);
        int vd = numVertice(destino);

        if (vo == -1 || vd == -1) {
            throw new IllegalArgumentException("Vertice inexistente");
        }

        if (!tablAdc[vo].listaAdy.contains(vd)) {
            tablAdc[vo].listaAdy.add(vd);
        }
    }

    public boolean adyacente(String origen, String destino) {
        int vo = numVertice(origen);
        int vd = numVertice(destino);

        if (vo == -1 || vd == -1) {
            throw new IllegalArgumentException("Vertice inexistente");
        }

        return tablAdc[vo].listaAdy.contains(vd);
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del vertice no puede estar vacio");
        }
    }

    public void mostrarLista() {

        System.out.println("\nLISTA DE ADYACENCIA");

        for (int i = 0; i < numVerts; i++) {

            System.out.print(
                    tablAdc[i].nomVertice() + " -> ");

            for (Integer vecino :
                    tablAdc[i].listaAdy) {

                System.out.print(
                        tablAdc[vecino].nomVertice()
                                + " ");
            }

            System.out.println();
        }
    }

    public void bfs(String inicio) {

        int pos = numVertice(inicio);

        if (pos == -1) {
            throw new IllegalArgumentException("Vertice inicial no existe");
        }

        boolean[] visitado =
                new boolean[numVerts];

        Queue<Integer> cola =
                new LinkedList<>();

        cola.offer(pos);

        visitado[pos] = true;

        System.out.print("BFS: ");

        while (!cola.isEmpty()) {

            int actual = cola.poll();

            System.out.print(
                    tablAdc[actual].nomVertice()
                            + " ");

            for (Integer vecino :
                    tablAdc[actual].listaAdy) {

                if (!visitado[vecino]) {

                    visitado[vecino] = true;

                    cola.offer(vecino);
                }
            }
        }

        System.out.println();
    }

    public void dfs(String inicio) {

        int pos = numVertice(inicio);
        if (pos == -1) {
            throw new IllegalArgumentException("Vertice inicial no existe");
        }

        boolean[] visitado =
                new boolean[numVerts];

        System.out.print("DFS: ");

        dfsRec(pos, visitado);

        System.out.println();
    }

    private void dfsRec(int v,
                        boolean[] visitado) {

        visitado[v] = true;

        System.out.print(
                tablAdc[v].nomVertice()
                        + " ");

        for (Integer vecino :
                tablAdc[v].listaAdy) {

            if (!visitado[vecino]) {

                dfsRec(vecino, visitado);
            }
        }
    }
}