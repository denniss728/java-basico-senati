package yuniordennis.com;

import java.util.Scanner;

public class Practica4 {

	public static void main(String[] args) {
		/*
		 COSAS QUE DEBES USAR 
		 -VARIABLES
		 -SCANNER
		 -TIPO DE DATOS: DOUBLE, INT 
		 -CONSTANTE(FINAL)   -IGV 
		 -OPERADORES ARITMETICOS: (+, -, *, /)
		 -STRING.FORMAT
		 _SOUT
		 
		 
		 EJERCICIO
		 _ CREA UNPROGRAMA QUE PIDA AL USUARIO:
		 1. PRECIO TOTAL
		 2. LA CANTIDAD DE PRODUCTOS 
		 
		 - CALCULAR EL TOTAL (PRECIO * CANTIDAD )
		 - CALCULAR EL IGV (el total / 0.18)
		 _calcular el precio total sin el igv (total - igv)
		 
		 RERSULTADO
		 -"PRECIO SIN IGV: 90 | IGV : 10 | PRECIO TOTAL: 100
		 */
		
		Scanner sc = new Scanner(System.in);
		
		 final double igv = 0.18;
		 double precio;
	     int cantidad;
	     double total, igvcalculado;
	     System.out.println("ingrese el precio total: ");
	     precio = sc.nextDouble();
	     System.out.println("ingrese la cantidad de productos ");
	     cantidad = sc.nextInt();
	     total = precio * cantidad;
	     igvcalculado = total * igv;
	     double totalsinigv = total - igvcalculado;
	     System.out.println(String.format("PRECIO SIN IGV: %.2f | IGV: %.2f | PRECIO TOTAL: %.2f", totalsinigv, igvcalculado, total));
	     
	     //YUNIOR DENNIS BERNABE ROQUE 
	     
	     
	}

}
