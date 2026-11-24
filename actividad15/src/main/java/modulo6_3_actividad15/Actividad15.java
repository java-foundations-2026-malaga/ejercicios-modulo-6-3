package modulo6_3_actividad15;

public class Actividad15 {
    public static void main(String[] args) {
        //creamos la variable number para buscar divisores
    	int number = 12;
        // TODO: busca divisores y documenta el bucle.
    	//Imprimimos la salida
    	System.out.print("Divisores de 12: ");
        //creamos un flujo que vaya desde 1 hasta el 12 para buscar divisiores de number
    	for (int divisor =1; divisor <=12; divisor++) {
    		//creamos una condición en el que comprobamos si es divisor con la expresión MOD
    		if (number%divisor == 0) {
    			System.out.print(divisor+" ");
    		}
    	}
    }
}
