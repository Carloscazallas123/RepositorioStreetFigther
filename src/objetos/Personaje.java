package objetos;

public class Personaje {

	private String urlimagen;
	private String nombre;
	private String nacionalidad;
	private int edad;
	private double altura;
	private int peso;
	private int potencia;
	private int velocidad;
	private int vida;
	private int energia;
	private int fisico;
	private String descripcion;

	public Personaje(String urlimagen, String nombre, String nacionalidad, int edad, double altura, int peso,
			int potencia, int velocidad,int fisico, String descripcion) {
		this.urlimagen = urlimagen;
		this.nombre = nombre;
		this.nacionalidad = nacionalidad;
		this.edad = edad;
		this.altura = altura;
		this.peso = peso;
		this.potencia = potencia;
		this.velocidad = velocidad;
		this.vida = 100;
		this.energia = 100;
		this.fisico = fisico;
		this.descripcion = descripcion;
	}
	
	public Personaje(Personaje otro) {
	    this.urlimagen = otro.urlimagen;
	    this.nombre = otro.nombre;
	    this.nacionalidad = otro.nacionalidad;
	    this.edad = otro.edad;
	    this.altura = otro.altura;
	    this.peso = otro.peso;
	    this.potencia = otro.potencia;
	    this.velocidad = otro.velocidad;
	    this.vida = 100; 
	    this.energia = 100; 
	    this.fisico = otro.fisico;
	    this.descripcion = otro.descripcion;
	}

	public String getUrlimagen() {
		return urlimagen;
	}

	public void setUrlimagen(String urlimagen) {
		this.urlimagen = urlimagen;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	public int getPeso() {
		return peso;
	}

	public void setPeso(int peso) {
		this.peso = peso;
	}

	public int getPotencia() {
		return potencia;
	}

	public void setPotencia(int potencia) {
		this.potencia = potencia;
	}

	public int getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(int velocidad) {
		this.velocidad = velocidad;
	}
	
	public int getVida() {
		return vida;
	}

	public void setVida(int vida) {
		this.vida = vida;
	}

	
	public int getEnergia() {
		return energia;
	}

	public void setEnergia(int energia) {
		this.energia = energia;
	}
	
	public int getFisico() {
		return fisico;
	}

	public void setFisico(int fisico) {
		this.fisico = fisico;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	public void reiniciar() {
	System.out.println("Reiniciando personaje: " + this.nombre);
	this.vida = 100;
	this.energia = 100;
	}

	@Override
	public String toString() {
		return "Personaje [ nombre=" + nombre + ", nacionalidad=" + nacionalidad + ", edad="
				+ edad + ", altura=" + altura + ", peso=" + peso + ", potencia=" + potencia + ", velocidad=" + velocidad
				+ ", vida=" + vida + ", energia=" + energia + ", fisico=" + fisico + ", descripcion=" + descripcion
				+ "]";
	}
	
	
}
