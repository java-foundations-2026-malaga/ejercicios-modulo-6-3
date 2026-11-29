
package modulo6_3_actividad07;

import java.util.Scanner;

public class Actividad07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int suma = 0;
        int numero = 0;

        while (numero != 999) {
            numero = input.nextInt();

            if (numero != 999) {
                suma += numero;
            }
        }

        System.out.println("Suma: " + suma);
        input.close();
    }
}
