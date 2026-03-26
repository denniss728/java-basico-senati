package yuniordennis.com;
import java.util.Scanner;

public class Practica2 {

	public static void main(String[] args) {
		/*
		 #COSAS QUE DEBES USAR VARIABLES 
		 - VARIABLES 
		 -SACANNER
		 -TIPO DE DATO DOUBLE 
		 -CONSTANTES (FINAL)
		 -OPERADORES ARITMETICOS(+  , *)
		 -SOUT 
		 
		 #EJERCICIO 
		 CREAR UN PROGRAMA QUE PIDA AL USUARIO TRES NOTAS 
		 
		 #RESULTADO
		 "EL PROMEDIO FINAL ES ES: 12"
		 */
		
		Scanner sc = new Scanner(System.in);
		double nota1;
		double nota2;
		double nota3;
		System.out.println("Porfavor ingrese la primera nota: ");
		nota1 = sc.nextDouble();
		System.out.println("porfavor ingrese la segunda nota: ");
		nota2 = sc.nextDouble();
		System.out.println("porfavor ingrese la tercera nota: ");
		nota3 = sc.nextDouble();
		
		double total = (nota1 + nota2 + nota3) / 3;
		System.out.println("el promedio final es: " + total);
		
		String total2 = String.format("El promedio final es: %.2f ", total); 
		System.out.println(total2);
		
		int edad = 23;
		String nombre = "Dennis";
		double sueldo = 3000;
		
		String mensaje = String.format(
				"El empleado %s de edad %d desea ganar %.2f dolares."
				,
				nombre, edad, sueldo
				);
		System.out.println(mensaje);
		
	}

}
