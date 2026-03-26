package yunior.com;
import java.util.Scanner;
//YUNIORDENNISBERNABE
public class EntradaSalidaConsola  {

  public void ejemploScanner () {
  	
  
      Scanner scanner = new Scanner(System.in);

      // Pedir datos de tipo String
      System.out.print("Por favor ingrese su nombre: ");
      String nombre = scanner.nextLine();

      // Pedir datos de tipo int
      System.out.print("Por favor ingrese su edad: ");
      int edad = scanner.nextInt();

      // Pedir datos de tipo double
      System.out.print("Por favor ingrese un precio: ");
      double precio = scanner.nextDouble();

      // Pedir datos de tipo boolean
      System.out.print("Por favor ingrese una respuesta : ");
      boolean respuesta = scanner.nextBoolean();

      // Mostrar datos ingresados
      System.out.println("Datos ingresados:");
      System.out.println("Nombre: " + nombre);
      System.out.println("Edad: " + edad);
      System.out.println("Precio: " + precio);
      System.out.println("Respuesta: " + respuesta);

      // Cerrar instancia
      scanner.close();
  }
  public void ejemplosSalidaDatos () {
   	// YUNIOR DENNIS
  	// Formato String
  	String nombre = "Dennis";
  	System.out.printf("Hola,%s%n", nombre);

  	// Línea combinada
  	int numero = 20;
  	System.out.printf("Hola a todos, %s el numero es: %d ", nombre, numero);

  	// Dooble
  	double precio = 58.99;
  	System.out.printf("El precio es: %.2f ", precio);

  	// Dooble redondeado
  	double pi = 3.1416;
  	System.out.printf("El valor de PI es: %.2f ", pi);

  	//Boolean
  	boolean activo = true;
  	System.out.printf("El valor es: %b ", activo);

  	// Salto de línea 
  	System.out.printf("Linea 1 Linea 2%n");

     // salto de linea 
  	int edad = 19;
  	double sueldo = 4000;
  	System.out.printf("Me llamo %s, tengo %d anios y voy a ganar %.2f", nombre, edad, sueldo);
  }
  public static void main(String[] args) {
  	EntradaSalidaConsola scanner = new EntradaSalidaConsola();
  	scanner.ejemploScanner();
  	scanner.ejemplosSalidaDatos();
  }
}   	
 