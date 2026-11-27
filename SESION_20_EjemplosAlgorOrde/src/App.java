import java.util.Arrays;

class MetodosOrdenamiento {

    // Variable global de la clase para acumular intercambios en la recursividad del Quicksort
    private int intercambiosPivote = 0;

    // BURBUJA SIMPLE
    public void ordenamiento1(int numeros[]) {
        int intercambios = 0;
        long tInicio, tFin;

        tInicio = System.nanoTime();

        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                    intercambios++;
                }
            }
        }

        tFin = System.nanoTime();

        System.out.println("BURBUJA SIMPLE");
        System.out.println("Tiempo: " + (tFin - tInicio) + " ns");
        System.out.println("Intercambios: " + intercambios);
    }

    // BURBUJA MEJORADO
    public void ordenamiento2(int numeros[]) {
        int intercambios = 0;
        long tInicio, tFin;

        tInicio = System.nanoTime();

        for (int i = 1; i < numeros.length; i++) {
            for (int j = 0; j < numeros.length - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                    intercambios++;
                }
            }
        }

        tFin = System.nanoTime();

        System.out.println("BURBUJA MEJORADO");
        System.out.println("Tiempo: " + (tFin - tInicio) + " ns");
        System.out.println("Intercambios: " + intercambios);
    }

    // BURBUJA CON BANDERA
    public void ordenamiento3(int numeros[]) {
        int intercambios = 0;
        boolean cambio;
        long tInicio, tFin;

        tInicio = System.nanoTime();

        for (int i = 0; i < numeros.length - 1; i++) {
            cambio = false;

            for (int j = 0; j < numeros.length - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                    intercambios++;
                    cambio = true;
                }
            }

            if (!cambio) {
                break;
            }
        }

        tFin = System.nanoTime();

        System.out.println("BURBUJA CON BANDERA");
        System.out.println("Tiempo: " + (tFin - tInicio) + " ns");
        System.out.println("Intercambios: " + intercambios);
    }

    // --- ORDENAMIENTO PIVOTE (QUICKSORT) ---

    // Método auxiliar de partición
    private int particion(int[] arr, int inicio, int fin) {
        int pivote = arr[fin];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {
            if (arr[j] <= pivote) {
                i++;
                int aux = arr[i];
                arr[i] = arr[j];
                arr[j] = aux;
                intercambiosPivote++;
            }
        }

        int aux = arr[i + 1];
        arr[i + 1] = arr[fin];
        arr[fin] = aux;
        intercambiosPivote++;

        return i + 1;
    }

    // Método auxiliar recursivo
    private void quicksortRecursivo(int[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int pi = particion(arr, inicio, fin);
            quicksortRecursivo(arr, inicio, pi - 1);
            quicksortRecursivo(arr, pi + 1, fin);
        }
    }

    // Método público que se llama igual que tus otros ordenamientos
    public void ordenamiento4(int numeros[]) {
        intercambiosPivote = 0; // Reiniciamos el contador
        long tInicio, tFin;

        tInicio = System.nanoTime();

        quicksortRecursivo(numeros, 0, numeros.length - 1);

        tFin = System.nanoTime();

        System.out.println("ORDENAMIENTO PIVOTE (QUICKSORT)");
        System.out.println("Tiempo: " + (tFin - tInicio) + " ns");
        System.out.println("Intercambios: " + intercambiosPivote);
    }


        //METODO DE ORENAMIENTO SHELL SORT
	public void ordenamientoShellSort(int numeros[]) {
		long tInicio , tFin;
		tInicio = System.nanoTime();
		int intercambios =0;
		int salto= numeros.length/2;
		while(salto>0) {
			for(int i=salto;i<numeros.length;i++) {
				int aux = numeros[i];
				int j = i;
				while(j>=salto&& numeros[j-salto]>aux) {
					numeros[j]= numeros[j-salto];
					j= j-salto;
					intercambios++;
					
				}
				numeros[j]= aux;
			}
			salto = salto/2;
		}
		tFin = System.nanoTime();

        System.out.println("=======Ordenamiento ShellSort====");
		System.out.println("Cantidad de tiempo: "+(tFin-tInicio)+" Nanosegundos");
		System.out.println("Intercambios: "+intercambios);
	//Metodo shellSort



    }
}


public class App {

    public static void main(String[] args) {
        
        aleatorioArray g = new aleatorioArray();
        int[] datos = g.generarVector(1000000);

        int[] datos1 = datos.clone();
        int[] datos2 = datos.clone();
        int[] datos3 = datos.clone();
        int[] datos4 = datos.clone();
        int[] datos5 = datos.clone();



        MetodosOrdenamiento mo = new MetodosOrdenamiento();

        mo.ordenamiento1(datos1);
        //System.out.println(Arrays.toString(datos1));
        System.out.println();

        mo.ordenamiento2(datos2);
        //System.out.println(Arrays.toString(datos2));
        System.out.println();

        mo.ordenamiento3(datos3);
        //System.out.println(Arrays.toString(datos3));
        System.out.println();

        mo.ordenamiento4(datos4);
        //System.out.println(Arrays.toString(datos4));       


        mo.ordenamientoShellSort(datos5);
        //System.out.println(Arrays.toString(datos5));
    }
}
