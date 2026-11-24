package modulo6_3_actividad11;

public class Actividad11 {
    public static void main(String[] args) {
        // TODO: combina break y continue.
    	for (int x=1; x<10;x++) {
    		if (x%2 == 0) continue;
    		if (x == 7) break;
    		System.out.print(x + " ");
    	}
    	
    }
}
