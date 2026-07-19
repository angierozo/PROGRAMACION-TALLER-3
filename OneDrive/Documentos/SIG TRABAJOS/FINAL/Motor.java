public class Motor{
	String tipo;
	int combustible;
	int potencia;
	int base;
	int potenciaCalculada;
	public Motor(String tipo, int comb, int potencia, int base){
		this.tipo=tipo;
		combustible=comb;
		this.potencia=potencia;
		this.base=base;
		potenciaCalculada=calcularPotencia(base, potencia);
	}

	public int calcularPotencia(int x, int y){
		if (y==0){
			return 1;
		} else {
			return x*calcularPotencia(x,y-1);
		}
	}


	public void resultado(){
		System.out.println("Tipo de motor: " +tipo);
		System.out.println("Combustible: " +combustible);
		System.out.println("Potencia calculada del avion a partir de la informacion ingresada por el usuario: " +potenciaCalculada);
	}

}
