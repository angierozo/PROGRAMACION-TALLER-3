public class Persona{
	String nombre;
	Maleta c;
	public Persona(String nombre){
		this.nombre=nombre;
	}

	public void cantidad(int x){
		c = new Maleta(x);
	}
	
	public void viaje(){
		System.out.println("La persona " + nombre);
		
		if (c!=null){
		c.equipaje();
		}
	}


}