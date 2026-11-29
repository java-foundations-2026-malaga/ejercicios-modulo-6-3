
package modulo6_3_actividad06;

import java.util.Scanner;

public class Actividad06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int suma = 0;
        int numero = 0;
        int contador = 0;

        while (numero != 0 && contador < 10) {
            numero = input.nextInt();

            if (numero != 0) {
                suma += numero;
                contador++;
            }
        }

        System.out.println("Suma: " + suma);
        input.close();
    }
}
