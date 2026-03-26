package yunior.com;
public class EstructuraControl {
	public void condicionales() {
		//if
		System.out.println("Ingreso al IF");
		//IF - ELSE 
		int edad = 19;
		
		if (edad>= 18) {
			System.out.println("Eres mayor de edad");
		} else {
			System.out.println("Eres menos de edad");
		}
		
		
		//if - else-if
		int nota = 12;
		
		if(nota >= 18) {
			System.out.println("Sobresaliente");
		}else if (nota>= 16) {
			System.out.println("Notable");
		}else if (nota >= 13) {
			System.out.println("Bien");
		}else if (nota>= 11) {
			System.out.println("Suficiente");
		}else  {
			System.out.println("Desaprobado");
		}
		
		
		//Operadore Ternario
		int edad2 = 15;
		String msj = (edad2>= 18)?"Mayor de edad":"Menor de edad";
		System.out.println(msj);
		
		
		//Switch
		int diaSemana = 4;
		switch(diaSemana) {
		    case 1:
			     System.out.println("Lunes");
			     break;
		    case 2:
		    	System.out.println("Martes");
		    	break;
		    case 3:
		    	System.out.println("Miercoles");
		    	break;
		    case 4:
		    	System.out.println("Jueves");
		    	break;
		    case 5:
		    	System.out.println("Viernes");
		    	break;
		    case 6:
		    	System.out.println("Sabado");
		    	break;
		    case 7:
		    	System.out.println("Domingo");
		    	break;
		    default:
		    	System.out.println("Dia no valido");
		    	
		}
		
		// Hacer uso del switch case 
		// y validar las estaciones del año
		
		// ESTACIONES DEL AÑO
		// DENNIS
		int estacionesAnio = 2;
		switch (estacionesAnio) {
		    case 1:
		        System.out.println("Primavera");
		        break;
	        case 2:
	    	    System.out.println("Verano");
	    	    break;
	        case 3:
	    	    System.out.println("Otoño");
	    	    break;
	        case 4:
	    	    System.out.println("Invierno");
	    	    break;
	        default:
	    	    System.out.println("Estacion no valida");
		}
	}
	
	//Ciclos - Bucles
	public void ciclos() {
		System.out.println(":::::::::::::::::: BUCLES :::::::::::::::::::::::");
		//for
		for (int i = 0; i <= 5; i++ ) {
			System.out.println(i);
		}
		
		//for-each
		String[] frutas = {"Manzana", "Platano", "Pera", "Naranja"}; //Array
		
		for(String fruta : frutas) {
			System.out.println(fruta);
		}
		
		//while
		int contador = 1;
		
		while(contador <= 5) {
			System.out.println("Contador: " + contador);
			contador++;
		}
		
		//do-while
		int count = 1;
		
		do {
			System.out.println("Count: "+ count);
			count++;
		}while(count <= 5);
		
	}
		
	public static void main(String[] args) {
		
	EstructuraControl scr= new EstructuraControl();
	scr.condicionales();
	scr.ciclos();
	}
}