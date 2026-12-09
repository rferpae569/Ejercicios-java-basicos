package s004_EjerciciosVarios;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		// Crear un programa que tenga dos números y realice las operaciones de suma, resta,
		//multiplicación y división.
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce un numero: ");
		int numero1 = teclado.nextInt();
		System.out.println("Introduce otro: ");
		int numero2 = teclado.nextInt();
		int resultado = 0;
		
		System.out.println("Suma(1), Resta(2), Multiplicar(3), Dividir(4)");
		int opcion= teclado.nextInt();
		switch(opcion) {
		case 1:
		 resultado = numero1+numero2;
		 System.out.println("La suma es: " + resultado);
		 break;
		case 2:
			resultado = numero1-numero2;
			 System.out.println("La resta es: " + resultado);
			 break;
		case 3:
			resultado = numero1*numero2;
			 System.out.println("La multiplicacion es: " + resultado);
			 break;
		case 4:
			resultado = numero1/numero2;
			 System.out.println("La division es: " + resultado);
			 break;
		default:
			System.out.println("Error");
			teclado.close();
			return;
		}
		
		teclado.close();
		

	}

}
