public class interpolacion{
public static int Interpolacion(int[] datos, int busqueda) {

    int izquierda = 0;
    int derecha = datos.length - 1;
    while (izquierda <= derecha &&
           busqueda >= datos[izquierda] &&
           busqueda <= datos[derecha]) {

        int posicion = izquierda +
                ((busqueda - datos[izquierda]) *
                (derecha - izquierda))
                / (datos[derecha] - datos[izquierda]);

        if (datos[posicion] == busqueda) {
            return posicion;
        }

        if (datos[posicion] < busqueda) {
            izquierda = posicion + 1;
        } else {
            derecha = posicion - 1;
        }
    }

    return -1;
}
}
