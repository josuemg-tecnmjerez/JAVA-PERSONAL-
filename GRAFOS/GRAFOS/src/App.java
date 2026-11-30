import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GrafoMatriz grafoMatriz = new GrafoMatriz();
        GrafoAdcia grafoLista = new GrafoAdcia();
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=========================");
            System.out.println("       TDA GRAFOS");
            System.out.println("=========================");
            System.out.println("1. Matriz de Adyacencia");
            System.out.println("2. Lista de Adyacencia");
            System.out.println("3. Salir");

            Integer opcion = leerOpcion(sc, "Opcion: ");
            if (opcion == null) {
                break;
            }

            switch (opcion) {
                case 1:
                    menuMatriz(sc, grafoMatriz);
                    break;
                case 2:
                    menuLista(sc, grafoLista);
                    break;
                case 3:
                    salir = true;
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        }

        System.out.println("Fin del programa.");
        sc.close();
    }

    private static void menuMatriz(Scanner sc, GrafoMatriz grafo) {
        boolean regresar = false;

        while (!regresar) {
            System.out.println("\n===== MATRIZ DE ADYACENCIA =====");
            mostrarOpcionesGrafo();
            Integer opcion = leerOpcion(sc, "Opcion: ");
            if (opcion == null) {
                return;
            }

            try {
                switch (opcion) {
                    case 1: {
                        String nombre = leerDato(sc, "Nombre del vertice: ");
                        if (nombre == null) {
                            return;
                        }
                        boolean existe = grafo.numVertice(nombre) >= 0;
                        grafo.nuevoVertice(nombre);
                        System.out.println(existe ? "El vertice ya existe." : "Vertice agregado.");
                        break;
                    }
                    case 2: {
                        String origen = leerDato(sc, "Vertice origen: ");
                        String destino = leerDato(sc, "Vertice destino: ");
                        if (origen == null || destino == null) {
                            return;
                        }
                        grafo.nuevoArco(origen, destino);
                        System.out.println("Arco agregado.");
                        break;
                    }
                    case 3: {
                        String origen = leerDato(sc, "Vertice origen: ");
                        String destino = leerDato(sc, "Vertice destino: ");
                        if (origen == null || destino == null) {
                            return;
                        }
                        System.out.println(grafo.adyacente(origen, destino)
                                ? "Existe un arco entre los vertices."
                                : "No existe un arco entre los vertices.");
                        break;
                    }
                    case 4:
                        grafo.mostrarMatriz();
                        break;
                    case 5: {
                        String inicio = leerDato(sc, "Vertice inicial: ");
                        if (inicio == null) {
                            return;
                        }
                        grafo.bfs(inicio);
                        break;
                    }
                    case 6: {
                        String inicio = leerDato(sc, "Vertice inicial: ");
                        if (inicio == null) {
                            return;
                        }
                        grafo.dfs(inicio);
                        break;
                    }
                    case 7:
                        regresar = true;
                        break;
                    default:
                        System.out.println("Opcion invalida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void menuLista(Scanner sc, GrafoAdcia grafo) {
        boolean regresar = false;

        while (!regresar) {
            System.out.println("\n===== LISTA DE ADYACENCIA =====");
            mostrarOpcionesGrafo();
            Integer opcion = leerOpcion(sc, "Opcion: ");
            if (opcion == null) {
                return;
            }

            try {
                switch (opcion) {
                    case 1: {
                        String nombre = leerDato(sc, "Nombre del vertice: ");
                        if (nombre == null) {
                            return;
                        }
                        boolean existe = grafo.numVertice(nombre) >= 0;
                        grafo.nuevoVertice(nombre);
                        System.out.println(existe ? "El vertice ya existe." : "Vertice agregado.");
                        break;
                    }
                    case 2: {
                        String origen = leerDato(sc, "Vertice origen: ");
                        String destino = leerDato(sc, "Vertice destino: ");
                        if (origen == null || destino == null) {
                            return;
                        }
                        grafo.nuevoArco(origen, destino);
                        System.out.println("Arco agregado.");
                        break;
                    }
                    case 3: {
                        String origen = leerDato(sc, "Vertice origen: ");
                        String destino = leerDato(sc, "Vertice destino: ");
                        if (origen == null || destino == null) {
                            return;
                        }
                        System.out.println(grafo.adyacente(origen, destino)
                                ? "Existe un arco entre los vertices."
                                : "No existe un arco entre los vertices.");
                        break;
                    }
                    case 4:
                        grafo.mostrarLista();
                        break;
                    case 5: {
                        String inicio = leerDato(sc, "Vertice inicial: ");
                        if (inicio == null) {
                            return;
                        }
                        grafo.bfs(inicio);
                        break;
                    }
                    case 6: {
                        String inicio = leerDato(sc, "Vertice inicial: ");
                        if (inicio == null) {
                            return;
                        }
                        grafo.dfs(inicio);
                        break;
                    }
                    case 7:
                        regresar = true;
                        break;
                    default:
                        System.out.println("Opcion invalida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void mostrarOpcionesGrafo() {
        System.out.println("1. Agregar vertice");
        System.out.println("2. Agregar arco");
        System.out.println("3. Consultar adyacencia");
        System.out.println("4. Mostrar estructura");
        System.out.println("5. Recorrido en anchura (BFS)");
        System.out.println("6. Recorrido en profundidad (DFS)");
        System.out.println("7. Regresar");
    }

    private static Integer leerOpcion(Scanner sc, String mensaje) {
        while (true) {
            String entrada = leerDato(sc, mensaje);
            if (entrada == null) {
                return null;
            }
            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero valido.");
            }
        }
    }

    private static String leerDato(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        return sc.hasNextLine() ? sc.nextLine() : null;
    }
}
