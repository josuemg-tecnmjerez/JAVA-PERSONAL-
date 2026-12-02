import java.util.Arrays;


public class BusquedaBinaria {
    private int machetazos = 0;
    private int inicio = 0;
    private int tamfin = 0;
    private  int comparaciones = 0;

    public int binarySearch(int[] array, int dataFind) {
        comparaciones = 0;
        machetazos = 0;
        int inicio = 0;
        int tamfin = array.length - 1;
          

        
        while (inicio <= tamfin) {
            int middle = inicio + (tamfin - inicio) / 2;
            machetazos ++;
            comparaciones ++;

            if (array[middle] == dataFind) {
                return middle;
                
            } else if (array[middle] > dataFind) {
                tamfin = middle - 1;
            } else {
                inicio = middle + 1;
            }
        }
        

        return -1;
    }
    public int getMACHETE(){
        return machetazos;
       
    }
    public int getinicio(){
        return inicio;
    }
    public int gettamfin(){
        return tamfin;
    }
    public int getComparaciones(){
        return comparaciones;
    }

}
