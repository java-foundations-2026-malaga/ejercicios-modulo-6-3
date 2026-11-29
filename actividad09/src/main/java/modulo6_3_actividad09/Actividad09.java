
package modulo6_3_actividad09;

public class Actividad09 {
    public static void main(String[] args) {
        int i = 1;
        int suma = 0;

        while (i <= 99) {
            if (i % 10 == 0) {
                i++;
                continue;
            }

            suma += i;
            i++;
        }

        System.out.println("Suma: " + suma);
    }
}
