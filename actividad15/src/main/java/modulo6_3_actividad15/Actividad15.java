
package modulo6_3_actividad15;

public class Actividad15 {
    public static void main(String[] args) {
        int number = 12;

        System.out.print("Divisores de " + number + ": ");

        // i es la variable que representa cada posible divisor.
        for (int i = 1; i <= number; i++) {

            // El bucle comprueba todos los números desde 1 hasta number.
            // Si el resto de la división es 0, significa que es divisor.
            if (number % i == 0) {
                System.out.print(i + " ");
            }
        }
        // Cuando termina el bucle, ya hemos comprobado todos los posibles divisores.
    }
}
