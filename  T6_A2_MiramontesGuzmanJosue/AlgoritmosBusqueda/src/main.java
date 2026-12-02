import java.util.Arrays;

public class main {
    public static boolean binarySearch(int[] datos, int busqueda) {
        int size = datos.length;
        int middle = size / 2;

        System.out.println("El tama;o de array es " + size);
        System.out.println("EL numero a buscar es " + busqueda);

        System.out.println("La mitad es " + middle);
        System.out.println("Array; " + Arrays.toString(datos));

        if (datos[middle] == busqueda) {
            return true;
        } else if (size == 1) {
            return false;
        } else if (datos[middle] > busqueda) {
            return binarySearch(Arrays.copyOfRange(datos, 0, middle), busqueda);
        } else {
            return binarySearch(Arrays.copyOfRange(datos, middle + 1, size), busqueda);
        }
    }
}

