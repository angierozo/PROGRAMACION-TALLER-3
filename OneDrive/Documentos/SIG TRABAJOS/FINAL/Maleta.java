public class Maleta{
	private int maleta;

	public Maleta(int maleta){
		this.maleta=maleta;
	}

	public void equipaje(){
		if (maleta==0){
			System.out.println("La persona no tiene equipaje");
		}else {
			System.out.println("Tiene " +maleta+ " maleta(s)");
		}
	}
}
		