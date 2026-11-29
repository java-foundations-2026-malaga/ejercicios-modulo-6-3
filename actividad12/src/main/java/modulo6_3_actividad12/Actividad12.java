
package modulo6_3_actividad12;

import java.util.Scanner;

public class Actividad12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            int numero = input.nextInt();

            if (numero < 0) {
                System.out.println("Negative found: " + numero);
                break;
            }
        }

        input.close();
    }
}
