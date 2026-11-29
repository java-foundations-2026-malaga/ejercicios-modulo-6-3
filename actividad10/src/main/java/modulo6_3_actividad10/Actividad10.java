
package modulo6_3_actividad10;

public class Actividad10 {
    public static void main(String[] args) {
        String text = "www.java.com";
        int contador = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == 'w') {
                contador++;
            }
        }

        System.out.println("Número de 'w': " + contador);
    }
}
