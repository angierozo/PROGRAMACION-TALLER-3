public class Avion{

	Motor motor;
	Persona d;
	Persona p;

	public Avion(int potencia, int base){
		motor = new Motor("Turbinas", 200000, potencia, base);

	}
	
	public void pasajeros(){
		d = new Persona("Daniel Leal");
		d.cantidad(1);
		d.viaje();


		p = new Persona("Luisa Lopez");
		p.cantidad(2);
		p.viaje();
	}

	public void fuerza(int x){
		if(x==1){
			System.out.println("El avion voló");
		}else{
			System.out.println("El avion aceleró");
		}
	}

	public void mostrarAvion(){
		System.out.println("INFORMACION DEL AVION");
		motor.resultado();
	}

		
}