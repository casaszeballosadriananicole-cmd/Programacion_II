package ejercico4;

import java.util.Scanner;

public class TestEstadistica {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            double[] numeros = new double[10];

            System.out.println("Ingrese 10 numeros:");

            for (int i = 0; i < 10; i++) {
                numeros[i] = sc.nextDouble();
            }

            Estadistica est = new Estadistica(numeros);

            System.out.println("El promedio es "
                    + est.promedio());

            System.out.println("La desviacion estandar es "
                    + est.desviacion());
        }
    }
}
