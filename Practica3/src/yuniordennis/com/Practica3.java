package yuniordennis.com;

import java.util.Scanner;

public class Practica3 {

	public static void main(String[] args) {

		/*
		 COSAS QUE DEBES USAR 
		 - SCANNER
		 -TIPOS DE DATOS: INT
		 -OPERADORES ARITEMTICOS 
		 -SOUT
		 - STRING FORMAT 
		 EJERCICIO
		 -CREA UN PROGRAMA QUE PIDA AL USUARIO :
		 1. SU AÑO DE NACIMIENTO 
		 2. AÑO ACTUAL
		 
		 
		 EL PROGRAMA DEBE CALCULAR CUANTOS AÑOS TIENE ACTUALMENTE 
		 
		 RESULTADO:
		 "USTED TIENE: TANTOS AÑOS "
		 */
		
		Scanner sc = new Scanner(System.in);
		
		int anionacimiento;
		int anioactual;
		System.out.println("INGRESE SU AÑO DE NACIMIENTO: ");
		anionacimiento= sc.nextInt();
		System.out.println("INGRESE EL AÑO ACTUAL: ");
		anioactual = sc.nextInt();
		int anioreal = (anioactual - anionacimiento );
		System.out.println("actualmente usted tiene: "+anioreal + " años");
		String total2 = String.format("actualmente usted tiene: %d años" , anioreal); 
		System.out.println(total2);
	
		
		
		
		
		
	}

}
