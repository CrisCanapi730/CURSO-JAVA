package poo;

public class AbstractClass {

	public static void main(String[] args) {
		
		PersonaAbstracta[] personas = new PersonaAbstracta[2];
		personas[0] = new Entrenador("Jose", "Couch");
		personas[1] = new Jugador("Cristiano", 7);
		
		personas[0].mostrarInfo();
		personas[1].mostrarInfo();
	}

}

abstract class PersonaAbstracta{
	protected String nombre;
	
	public PersonaAbstracta(String nombre) {
		this.nombre = nombre;
	}
	
	public abstract void mostrarInfo();
}

class Entrenador extends PersonaAbstracta{
	private String posicion;
	
	public Entrenador(String nombre, String posicion) {
		super(nombre);
		this.posicion = posicion;
	}
	
	public void mostrarInfo() {
		System.out.println("Me llamo " + nombre + " y soy el " + posicion);
	}
}

class Jugador extends PersonaAbstracta{
	private int dorsal;
	
	public Jugador(String nombre, int dorsal) {
		super(nombre);
		this.dorsal = dorsal;
	}
	
	public void mostrarInfo() {
		System.out.println("Dorsal: "+ dorsal + " el nombre: " + nombre);
	}
}












