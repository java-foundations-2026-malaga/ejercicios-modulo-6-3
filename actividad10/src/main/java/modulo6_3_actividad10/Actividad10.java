package modulo6_3_actividad10;

public class Actividad10 {
    public static void main(String[] args) {
        String text = "www.java.com";
        // TODO: cuenta las letras w.
        int contador = 0;
        for (int x=0 ; x < text.length();x++) {
        	if(text.charAt(x) == 'w') contador++;
        }
        System.out.println("Número de 'w': " + contador);
    }
}
