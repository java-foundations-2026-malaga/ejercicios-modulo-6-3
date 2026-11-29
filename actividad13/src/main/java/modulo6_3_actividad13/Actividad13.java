
package modulo6_3_actividad13;

import java.util.Scanner;

public class Actividad13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int suma = 0;
        int contador = 0;

        for (int i = 1; i <= 10; i++) {
            int nota = input.nextInt();

            if (nota < 0 || nota > 100) {
                continue;
            }

            suma += nota;
            contador++;
        }

        double promedio = (double) suma / contador;

        System.out.println("Notas válidas: " + contador);
        System.out.println("Promedio: " + promedio);

        input.close();
    }
}
