package modulo6_3_actividad09;

public class Actividad09 {
    public static void main(String[] args) {
        // TODO: suma omitiendo múltiplos de 10.
    	int contador= 1;
    	int total = 0;
    	do {
    		if(contador % 10 == 0) {
    			contador++;
    			continue;
    		}
    		total +=contador;
    		contador++;
    	} while (contador < 100);
    	System.out.println("Suma: "+total);
    }
}
