import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        int[] datos = new int[100];
        for (int i = 0; i < datos.length; i++) {
            datos[i] = i;
        }

        Scanner scanner = new Scanner(System.in);

        System.out.println("===================================");
        System.out.println("= BIENVENIDO A LA APP DE BUSQUEDA =");
        System.out.println("===================================");
        System.out.println("1. Busqueda binaria");
        System.out.println("2. Busqueda por interpolacion");
        System.out.println("3. Busqueda por funciones hash");
        System.out.print("Selecciona un metodo: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Opcion invalida: ingresa un numero entero.");
            scanner.close();
            return;
        }
        int opcion = scanner.nextInt();

        if (opcion < 1 || opcion > 3) {
            System.out.println("Opcion invalida, vuelve a intentar.");
            scanner.close();
            return;
        }

        System.out.print("Ingresa el numero que deseas buscar: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Busqueda invalida: ingresa un numero entero.");
            scanner.close();
            return;
        }
        int busqueda = scanner.nextInt();
        scanner.close();

        int posicion;
        long inicio = System.nanoTime();

        switch (opcion) {
            case 1: {
                System.out.println("HAS SELECCIONADO BUSQUEDA BINARIA");
                BusquedaBinaria algoritmo = new BusquedaBinaria();
                posicion = algoritmo.binarySearch(datos, busqueda);
                long tiempo = System.nanoTime() - inicio;

                System.out.println("Posicion: " + posicion);
                System.out.println("Tiempo total: " + tiempo + " nanosegundos");
                System.out.println("Total de machetazos: " + algoritmo.getMACHETE());
                System.out.println("Total de comparaciones: " + algoritmo.getComparaciones());
                break;
            }
            case 2: {
                System.out.println("HAS SELECCIONADO BUSQUEDA POR INTERPOLACION");
                posicion = interpolacion.Interpolacion(datos, busqueda);
                long tiempo = System.nanoTime() - inicio;

                System.out.println("Posicion: " + posicion);
                System.out.println("Tiempo total: " + tiempo + " nanosegundos");
                break;
            }
            case 3: {
                System.out.println("HAS SELECCIONADO BUSQUEDA POR FUNCIONES HASH");
                AlgortimosDeBusqueda algoritmo = new AlgortimosDeBusqueda();
                posicion = algoritmo.hashfunctionSearch(datos, busqueda);
                long tiempo = System.nanoTime() - inicio;

                System.out.println("Posicion: " + posicion);
                System.out.println("Tiempo total: " + tiempo + " nanosegundos");
                break;
            }
            default:
                throw new IllegalStateException("Opcion validada fuera del menu.");
        }

        if (posicion == -1) {
            System.out.println("El numero no se encontro.");
        }
    }
}
