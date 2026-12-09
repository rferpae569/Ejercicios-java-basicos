package s004_EjerciciosVarios;

import java.util.Scanner;

public class Ejercicio9 {

	public static void main(String[] args) {
		// Crear un programa que calcule el área de un cuadrado conociendo la longitud de uno de
		//sus lados
		Scanner teclado = new Scanner(System.in);
        
        System.out.print("Ingresa la longitud del lado del cuadrado: ");
        double lado = teclado.nextDouble();
        
        // Calcular el área
        double area = lado * lado;
        
        System.out.println("El área del cuadrado es: " + area);
        
        teclado.close();
    }
	}


