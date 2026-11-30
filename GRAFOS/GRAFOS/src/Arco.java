

public class Arco {

    int destino;
    double peso;

    public Arco(int d) {
        destino = d;
    }

    public Arco(int d, double p) {
        destino = d;
        peso = p;
    }

    public int getDestino() {
        return destino;
    }

    @Override
    public String toString() {
        return String.valueOf(destino);
    }
}
