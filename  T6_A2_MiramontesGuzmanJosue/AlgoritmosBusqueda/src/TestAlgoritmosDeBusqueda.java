
public class TestAlgoritmosDeBusqueda {
    public static void main(String[] args) throws Exception {
        int[] numeroPiloto={3,5,7,11,12,16,22,33,44,55};

        System.out.println("=== BUSQUEDA BINARIA ===");
        AlgortimosDeBusqueda algs=new AlgortimosDeBusqueda();

        long tinicio=System.nanoTime();
        int pos=algs.binarySearch(numeroPiloto, 11);
        long tfin=System.nanoTime();
        
        System.out.println("DATO ENCONTRADO EN LA POSICION: "+pos);
        System.out.println("Cantidad de partidas al arreglo: "+algs.getMACHETE());
        System.out.println("Tiempo de ejecucion: "+(tfin-tinicio)+ " Nanosegundos");

        System.out.println("\n==== BUSQUEDA POR FUNCIONES HASH ====");
        int[] nmw={3, 55, 22, 33, 44, 26, 77, 1, 16};
        long tinicioHash=System.nanoTime();
        int posHash= algs.hashfunctionSearch(nmw, 55);
        long tfinHash=System.nanoTime();
        System.out.println("Numero encontrado en la posicion: "+posHash);
        System.out.println("Tiempo de ejcucion del algoritmo: "+(tfinHash-tinicioHash));

    }
    
}