package yunior.com;

import java.util.Scanner;

//YUNIORDENNIS
public class ManejoExcepciones {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Por favor ingresa un numero: ");
			int numero = sc.nextInt();
			
			//Codigo que se genera 
			
		} catch(Exception e) {
			System.out.println("Ocurrio un error: " +e.getMessage());
		} finally{
			sc.close();
		}

	}

}
