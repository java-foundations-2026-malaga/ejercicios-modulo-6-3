
package modulo6_3_actividad04;

public class Actividad04 {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {

            if (i == 4) {
                continue;
            }

            System.out.print(i + (i < 9 ? " " : ""));
        }
    }
}
