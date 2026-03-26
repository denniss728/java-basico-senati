package yunior.com;


import yunior.com.TipoDatoVariable2;

public class TipoDatoVariable2 {
	
	public void tipoDatoPrimitivo() {
	}
		
	public void tipoDatoreferencia() {
		
		// Tipo de dato string
		//Forma 1 
		String nombre = "Yunior";
		
		
		//Forma 2 
		String nombre2 = new String("Dennis");
		
		//imprimiendo variables 
		System.out.println(nombre);
		System.out.println(nombre2);
		
		//Tipo de datos enteros 
		byte edad = 25; // -128 a 127
		short temperatura = -200; // -32768 a 32767
		int poblacion = 1000000; // 4 cifras 
		long poblacionMundial = 78000000000L;
		
		//Tipo de datos con Punto Flotante 
		float precio = 99.99f;
		double pi = 3.1416;
		
		//Tipo de dato CHAR 
		//Almacena  un único caracter 
		char letra = 'D';
		char comillaDoble = '"';
		
		//Tipo de dato Booleano
		boolean esActivo = true;
		
		//Iprimiendo datos 
		System.out.println(edad);
		System.out.println(poblacion);
		System.out.println(pi);
		System.out.println(comillaDoble);
		System.out.println(esActivo);
	}	
	
	
	public static void main(String[] args) {
		//Instanciar o  invocar objeto
		TipoDatoVariable2 tdv = new TipoDatoVariable2();
		tdv.tipoDatoPrimitivo();
		tdv.tipoDatoreferencia();
		
		TipoDatoVariable2 tpd = new TipoDatoVariable2();
		tpd.tipoDatoreferencia();
		
	}

}


