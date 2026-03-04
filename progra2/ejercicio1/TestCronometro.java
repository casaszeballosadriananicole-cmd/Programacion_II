package ejercicio1;
public class TestCronometro {

    public static void main(String[] args) {

        Cronometro tiempo = new Cronometro();

        int[] numeros = new int[100000];

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int)(Math.random() * 100000);
        }

        tiempo.inicia();

        for (int i = 0; i < numeros.length - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < numeros.length; j++) {
                if (numeros[j] < numeros[menor]) {
                    menor = j;
                }
            }
            int aux = numeros[i];
            numeros[i] = numeros[menor];
            numeros[menor] = aux;
        }

        tiempo.detener();

        System.out.println("Tiempo en milisegundos: " + tiempo.lapsoDeTiempo());
    }
}