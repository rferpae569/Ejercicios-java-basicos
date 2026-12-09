package s004_EjerciciosVarios;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		/*Crear un programa que compruebe si un número es positivo, negativo o cero.*/
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce un numero: ");
		int numero = teclado.nextInt();
		
		if(numero >= 0) {
			System.out.println("Es positivo");
		}else {
			System.out.println("Es negativo");
		}
		teclado.close();
	}

}
