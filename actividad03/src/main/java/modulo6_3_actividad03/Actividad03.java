package modulo6_3_actividad03;

public class Actividad03 {
    public static void main(String[] args) {
    	//Actualiza antes de ejecutar continue.
    	//Los números se muestran en la misma línea separados por un espacio.
        int i = 0;
        while (i < 6) {
            if (i % 2 == 0) {
            	i++;
            	continue;
            }
            System.out.print(i + " ");
            i++;
        }
    }
}
