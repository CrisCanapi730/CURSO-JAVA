package poo;

public class Herencia {

	public static void main(String[] args) {
		Animal a1 = new Animal("Ruffus", 5);
		a1.mostrarInfo();
		
		Perro p1 = new Perro("Tom", 4,"Pastor aleman");
		p1.mostrarInfo();
		p1.mostrarInfo2();
		
		Animal[] animales = new Animal[3];
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>");
		animales[0] = new Animal("Lisa", 3);
		animales[1] = new Animal("Homero", 1);
		animales[2] = new Perro("Bart", 3, "Pitbull");
		
		for(int i =0; i<3; i++) {
			animales[i].mostrarInfo(); // enlazado dinamico, java sabe cual metodo usar
			// dependiendo del tipo de objeto
		}
		
		System.out.println("_________________________________");
		Animal a2 = new Perro("Berns", 5, "Pastor");
		a2.mostrarInfo();
		Perro perroConvertido = (Perro) a2; // hacemos esta conversion o casting para poder usar
		perroConvertido.aumentarEdad();     // el metodo de aumentar edad de Perro
		perroConvertido.mostrarInfo();
		
		Perro p2 = new Perro("Iker", 4,"Pastor aleman");
		p2.mostrarInfo();
		p2.aumentarEdad();
		p2.mostrarInfo();
		

		
	}

}

class Animal{
	private String nombre;
	protected int edad;
	
	public Animal(String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
	}
	
	public void mostrarInfo() {
		System.out.println("El nombre es: " + nombre);
		System.out.println("Tiene una edad de : " + edad);
	}
	
	public int getEdad() {
		return this.edad;
	}
}

class Perro extends Animal{
	
	private String raza;
	
	public Perro(String nombre, int edad, String raza) {
		super(nombre, edad);
		this.raza = raza;
	}
	
	@Override // es una anotacion o annotation
	public void mostrarInfo() {
		super.mostrarInfo();
		System.out.println("La raza es: " + raza);
	}
	
	public void mostrarInfo2() {
		System.out.println("============================");
		super.mostrarInfo(); // llamamos para que identifique solo al metodo de la clase padre
	}
	
	public void aumentarEdad() {
		super.edad++;
		
	}
	
}
