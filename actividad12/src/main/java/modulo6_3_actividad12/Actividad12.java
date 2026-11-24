package modulo6_3_actividad12;

import java.util.Scanner;

public class Actividad12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // TODO: busca el primer negativo.
        boolean negative = false;
        int numero = 0;
        do {
        	numero = input.nextInt();
        	if (numero < 0) break;
        }while (negative != true);
        System.out.println("Negative found: " + numero);
    }
}
