

import java.util.LinkedList;
import java.util.Queue;

public class GrafoMatriz {

    int numVerts;
    private static final int MAX_VERTS = 20;
    Vertice[] verts;
    int[][] matAd;

    public GrafoMatriz() {
        this(MAX_VERTS);
    }

    public GrafoMatriz(int mx) {
        if (mx <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero");
        }

        matAd = new int[mx][mx];
        verts = new Vertice[mx];
        numVerts = 0;

        for (int i = 0; i < mx; i++) {
            for (int j = 0; j < mx; j++) {
                matAd[i][j] = 0;
            }
        }
    }

    public void nuevoVertice(String nom) {
        validarNombre(nom);
        boolean esta = numVertice(nom) >= 0;

        if (!esta) {
            if (numVerts == verts.length) {
                throw new IllegalStateException("Se alcanzo la capacidad maxima de vertices");
            }

            Vertice v = new Vertice(nom);
            v.asigVert(numVerts);
            verts[numVerts++] = v;
        }
    }

    public int numVertice(String vs) {
        if (vs == null) {
            return -1;
        }

        Vertice v = new Vertice(vs);
        boolean encontrado = false;
        int i = 0;

        while (i < numVerts && !encontrado) {
            encontrado = verts[i].equals(v);

            if (!encontrado) {
                i++;
            }
        }

        return (i < numVerts) ? i : -1;
    }

    public void nuevoArco(String a, String b) {

        int va = numVertice(a);
        int vb = numVertice(b);

        if (va < 0 || vb < 0) {
            throw new IllegalArgumentException("Vertice no existe");
        }

        matAd[va][vb] = 1;
    }

    public boolean adyacente(String a, String b) {

        int va = numVertice(a);
        int vb = numVertice(b);

        if (va < 0 || vb < 0) {
            throw new IllegalArgumentException("Vertice no existe");
        }

        return matAd[va][vb] == 1;
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del vertice no puede estar vacio");
        }
    }

    public void mostrarMatriz() {

        System.out.println("\nMATRIZ DE ADYACENCIA");

        for (int i = 0; i < numVerts; i++) {
            System.out.print("\t" + verts[i].nomVertice());
        }

        System.out.println();

        for (int i = 0; i < numVerts; i++) {

            System.out.print(verts[i].nomVertice());

            for (int j = 0; j < numVerts; j++) {
                System.out.print("\t" + matAd[i][j]);
            }

            System.out.println();
        }
    }

    public void bfs(String inicio) {

        int pos = numVertice(inicio);

        if (pos == -1) {
            throw new IllegalArgumentException("Vertice inicial no existe");
        }

        boolean[] visitado = new boolean[numVerts];

        Queue<Integer> cola = new LinkedList<>();

        visitado[pos] = true;
        cola.offer(pos);

        System.out.print("BFS: ");

        while (!cola.isEmpty()) {

            int v = cola.poll();

            System.out.print(verts[v].nomVertice() + " ");

            for (int i = 0; i < numVerts; i++) {

                if (matAd[v][i] == 1 && !visitado[i]) {

                    visitado[i] = true;
                    cola.offer(i);
                }
            }
        }

        System.out.println();
    }

    public void dfs(String inicio) {

        boolean[] visitado = new boolean[numVerts];

        int pos = numVertice(inicio);
        if (pos == -1) {
            throw new IllegalArgumentException("Vertice inicial no existe");
        }

        System.out.print("DFS: ");

        dfsRec(pos, visitado);

        System.out.println();
    }

    private void dfsRec(int v, boolean[] visitado) {

        visitado[v] = true;

        System.out.print(verts[v].nomVertice() + " ");

        for (int i = 0; i < numVerts; i++) {

            if (matAd[v][i] == 1 && !visitado[i]) {
                dfsRec(i, visitado);
            }
        }
    }
}