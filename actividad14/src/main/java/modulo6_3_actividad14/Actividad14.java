package modulo6_3_actividad14;

public class Actividad14 {
    public static void main(String[] args) {
        int[] visibility = {1, 0, 1, 1, 0, 0, 1, 1, 1, 1};
        int brokenAt = 6;
        int posicion = 1;
        // TODO: usa continue y break.
        for(int vis=0;vis<=visibility.length;vis++) {
        	if (vis == brokenAt)  {
        		System.out.println("Cámara rota en posición "+vis);
        		break;
        	}
        	if (visibility [vis] == 0) {
        		posicion++;
        		continue;
        	} else {
        		System.out.println("Foto tomada en posición "+(posicion));
        	}
        	posicion++;
        }
    }
}
