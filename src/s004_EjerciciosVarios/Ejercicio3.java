package s004_EjerciciosVarios;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		// Crear un programa que compruebe si un número es par o impar.
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce un numero: ");
		int numero = teclado.nextInt();
		
		if(numero % 2 == 0) {
			System.out.println("El numero es par");
		}else {
			System.out.println("El numero es impar");
		}
		
		teclado.close();

	}

}
