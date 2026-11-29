
package modulo6_3_actividad11;

public class Actividad11 {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {

            if (i == 7) {
                break;
            }

            if (i % 2 == 0) {
                continue;
            }

            System.out.print(i + " ");
        }
    }
}
