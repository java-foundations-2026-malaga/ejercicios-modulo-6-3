package modulo6_3_actividad06;

import java.util.Scanner;

public class Actividad06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // TODO: suma hasta 0.
        int valor = 0;
        int suma = 0;
        for (int x = 0; x < 10; x++) {
        	valor = input.nextInt();
        	if (valor != 0)  {
        		suma += valor;
        	} else {
        		break;
        	}
        }
        System.out.println("Suma: "+ suma);
    }
}
