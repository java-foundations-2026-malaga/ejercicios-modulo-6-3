package modulo6_3_actividad07;

import java.util.Scanner;

public class Actividad07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // TODO: suma hasta 999.
        int valor = 0;
        int suma = 0;
        do {
        	valor = input.nextInt();
        	if (valor != 999) {
        		suma += valor;
        	} else {
        		break;
        	}
        } while (valor != 999);
        System.out.println("Suma: "+ suma);
    }
}
