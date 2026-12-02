//Funciones hash


class AlgortimosDeBusqueda{
    private int machetazos=0;

    public int binarySearch(int[] array, int dataFind){
        int inicio=0;
        int tamFinal=array.length -1;
        int middle;

        while (inicio<=tamFinal) {
            middle=(inicio+tamFinal)/2;
            machetazos++;
            if (array[middle]== dataFind) {
                return middle;
            }else if (array[middle]> dataFind) {
                tamFinal=middle -1;
            }else{
                inicio=middle +1;
            }
        }
     
        return -1;
    }

    public int getMACHETE(){return machetazos;}


public int hashfunctionSearch(int[] array, int dataFind){
    int tamaño= array.length;

    int capacidad=tamaño*2+1;
    int[] tablaHash=new int[capacidad];
    int[] posiciones=new int[capacidad];

    for (int i = 0; i < capacidad; i++) {
        tablaHash[i]=-1;
    }


    for (int i = 0; i < tamaño; i++) {
        int posicion=array[i]%capacidad; //Funcion Hash


        while (tablaHash[posicion] != -1) {
            if (tablaHash[posicion] == array[i]) {
                break;
            }

            //Sondeo Lineal
            posicion=(posicion +1)%capacidad; //Funcione Hash
        }
        if (tablaHash[posicion] == -1) {
            tablaHash[posicion]=array[i];
            posiciones[posicion]=i;
        }
    }
        int posicion=dataFind%capacidad; //Funcion hash
        int inicio= posicion;

        while (tablaHash[posicion] !=-1) {
            if (tablaHash[posicion]==dataFind) {
                return posiciones[posicion];
            }
            posicion=(posicion +1)%capacidad; //Funcion hash

            if (posicion == inicio) {
                break;
            }
        }
         return -1;
    }
}



