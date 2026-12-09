package s004_EjerciciosVarios;

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		// Calcular el área de un rectángulo conociendo su base y altura.
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Introduce la base: ");
		double base= teclado.nextDouble();
		
		System.out.println("Introduce la altura: ");
		double altura= teclado.nextDouble();
		
		System.out.println("El area es: " + (base * altura));
		teclado.close();

	}

}
