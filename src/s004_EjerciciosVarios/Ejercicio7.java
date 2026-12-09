package s004_EjerciciosVarios;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		
		// Pedir al usuario que introduzca un número y mostrar su valor por pantalla.
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce un numero: ");
		Integer numero= teclado.nextInt();
		
		System.out.println(numero);
		teclado.close();
	}

}
