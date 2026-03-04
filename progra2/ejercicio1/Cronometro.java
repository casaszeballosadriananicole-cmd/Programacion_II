package ejercicio1;
public class Cronometro {

    private double inicia;
    private double finaliza;

    public Cronometro() {
        inicia = System.currentTimeMillis();
    }

    public double getInicia() {
        return inicia;
    }

    public double getFinaliza() {
        return finaliza;
    }

    public void inicia() {
        inicia = System.currentTimeMillis();
    }

    public void detener() {
        finaliza = System.currentTimeMillis();
    }

    public double lapsoDeTiempo() {
        return finaliza - inicia;
    }
}
