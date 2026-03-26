package yunior.com;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
//YUNIOR DENNIS
public class ArreglosColecciones {

  public void arraySimple() {

      int[] numeros = {1,2,30,40,50,60,70,100};
      String[] dias = {"Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"};

      //Imprimir un numero según el índice
      System.out.println(numeros[7]);
      System.out.println(dias[2]);

      //Modificar un elemento
      numeros[0] = 10;
      numeros[1] = 20;

      //Contar la cantidad de elementos que tiene un array
      int cantidad = numeros.length;
      System.out.println(cantidad);

      //Iterar los dos arrays

      //for-each
      for(int numero : numeros){
          System.out.println("Numero: " + numero);
      }

      //for
      for(int i = 0; i < dias.length; i++){
          System.out.println("Dia: " + dias[i]);
      }

  }

  public void arrayList(){

      ArrayList<String> frutas = new ArrayList<>();

      //Agregar datos o elementos
      frutas.add("Manzana");
      frutas.add("Pera");
      frutas.add("Naranja");
      frutas.add("Uva");

      //Agregar un elemento segun el índice
      frutas.add(2,"Granadilla");

      //Acceder a elementos
      String primeraFruta = frutas.get(0);
      System.out.println("Primera fruta: " + primeraFruta);

      //Modificar elementos
      frutas.set(4,"Pepino");

      //Eliminar elemento
      frutas.remove(3);

      //Verificar si contiene un elemento
      boolean contieneNaranja = frutas.contains("Naranja");
      System.out.println("Existe la palabra Naranja: " + contieneNaranja);

      //Tamaño
      int tamanio = frutas.size();
      System.out.println("El tamaño es: " + tamanio);

      //Validar si esta vacio
      boolean estaVacia = frutas.isEmpty();
      System.out.println("El array esta vacio: " + estaVacia);

      //Limpiar todos los elementos
      frutas.clear();

  }
  public void hashMap() {
	  HashMap<String, String> capitales = new HashMap<>();
	  
	  //AGREGAR ELEMENTOS A MI HashMap 
	  capitales.put("Perú","Lima");
	  capitales.put("España","Madrid");
	  capitales.put("Bolivia","La paz");
	  capitales.put("Chile","Arica");
	  
	  //ACCEDER A UN ELEMENTO
	 String capitalPeru = capitales.get("Perú");
	 System.out.println(capitalPeru);
	 
	 // QUITAR ELEMENTO
	 capitales.remove("Bolivia");
	 
	 // VALIDAR SI EXISTE UNA KEY 
	 boolean existMexico = capitales.containsKey("Mexico");
	 System.out.println("Existe Mexico: " + existMexico);
	 //MODIFICAR ELEMENTOS 
	 capitales.replace("Chile", "Santiago");
	 //BUCLES EN HashMap
	 //Iterar Keys
	 for(String pais : capitales.keySet()) {
		 System.out.println("país: "+ pais );
	 }
	 
	 //ITERAR VALUES
	 for(String capital: capitales.values()) {
		 System.out.println("Capital" + capital);
	 }
	 //ITERAR KEYS AND VALUES 
	 for (Map.Entry<String, String> paisCapital : capitales.entrySet()){
		 System.out.println("País: " + paisCapital.getKey() + " Capital: " + paisCapital.getValue()
		 );
	 }
  }

  public static void main(String[] args) {

      ArreglosColecciones ac = new ArreglosColecciones();
      ac.arraySimple();
      ac.arrayList();
      ac.hashMap();
  }

}