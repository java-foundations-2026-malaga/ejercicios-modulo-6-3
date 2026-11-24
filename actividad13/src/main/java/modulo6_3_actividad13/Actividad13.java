package modulo6_3_actividad13;

import java.util.Scanner;

public class Actividad13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double nota = 0.0;
        int notasValidas = 0;
        double promedio = 0.0;
        // TODO: filtra diez notas.
        for (int x =0; x<10; x++) {
        	nota = input.nextDouble();
        	if (nota >= 0 & nota <= 100) {
        		notasValidas++;
        		promedio += nota;
        	} else {
        		continue;
        	}
        }
        promedio = promedio/notasValidas;
        System.out.println("Notas válidas: "+notasValidas + "\nPromedio: "+promedio);
    }
}
