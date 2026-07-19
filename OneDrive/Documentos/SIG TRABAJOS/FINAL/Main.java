import java.util.Scanner;


public class Main{
	public static void main(String args[]){
		Scanner entrada = new Scanner(System.in);
		System.out.println("A continuación, mostraremos los dos pasajeros que abordaron el avion, su respectivo equipaje, las características del motor del avión y la historia durante el viaje.");

		System.out.println("Ingrese la base y el exponente para determinar la potencia del motor");
		int base=entrada.nextInt();		
		int potencia=entrada.nextInt();
		
		Avion avion=new Avion(potencia, base);
		System.out.println("");

		System.out.println("Al avion, abordaron 2 pasajeros y sus respectivas maletas");		
		avion.pasajeros();
		System.out.println("");
		
		System.out.println("El avion, contenia las siguientes caracteristicas:");
		avion.mostrarAvion();	
		System.out.println("");
		
		System.out.println("Ya con los pasajeros abordo, el avion despegó");
		System.out.println("Ahora, determina que hizo el avion durante el vuelo");
		System.out.println("1. Voló");
		System.out.println("2. Aceleró");
		int opcion=entrada.nextInt();
		avion.fuerza(opcion);
		System.out.println("");

		System.out.println("Durante el vuelo, los pasajeros durmieron, se les ofreció servicio de comida y finalmente el avión aterrizó, los pasajeros bajaron de este y se dirigieron a sus destinos");

	}
}