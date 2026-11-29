
package modulo6_3_actividad14;

public class Actividad14 {
    public static void main(String[] args) {
        int[] visibility = {1, 0, 1, 1, 0, 1, 1, 1, 1, 1};
        int brokenAt = 6;

        for (int i = 0; i < visibility.length; i++) {

            int posicion = i + 1;

            if (posicion == brokenAt) {
                System.out.println("Cámara rota en posición " + posicion);
                break;
            }

            if (visibility[i] == 0) {
                continue;
            }

            System.out.println("Foto tomada en posición " + posicion);
        }
    }
}
