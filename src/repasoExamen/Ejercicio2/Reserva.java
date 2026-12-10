package repasoExamen.Ejercicio2;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public abstract class Reserva implements Archivable {

	//Atributos
	private String codigo;
	private String cliente;
	private float precioNoche;
	private int numNoches;
	private float precioTotal;
	private LocalDate fechaEntrada;
	private LocalDate fechaSalida; 
	private ESTADO estado;

	
	//Constructores
	
	//Contructor para cada clase hija
	public Reserva(String cliente, float precioNoche, int numNoches) {
		
		setCodigo();
		this.cliente = cliente;
		this.precioNoche = precioNoche;
		this.numNoches = numNoches;
		calcularPrecioFinal();
		this.estado = ESTADO.NO_PRESENTADO;
	}

	
	//Constructor para volcar del fichero
	public Reserva(String codigo, String cliente, float precioNoche, int numNoches, float precioTotal,
			LocalDate fechaEntrada, LocalDate fechaSalida, ESTADO estado) {

		this.codigo = codigo;
		this.cliente = cliente;
		this.precioNoche = precioNoche;
		this.numNoches = numNoches;
		this.precioTotal = precioTotal;
		this.fechaEntrada = fechaEntrada;
		this.fechaSalida = fechaSalida;
		this.estado = estado;
	}
	
	
	
	//Metodos de acceso
	public String getCliente() {
		return cliente;
	}


	public void setCliente(String cliente) {
		this.cliente = cliente;
	}


	public float getPrecioNoche() {
		return precioNoche;
	}


	public void setPrecioNoche(float precioNoche) {
		this.precioNoche = precioNoche;
	}


	public int getNumNoches() {
		return numNoches;
	}


	public void setNumNoches(int numNoches) {
		this.numNoches = numNoches;
	}


	public float getPrecioTotal() {
		return precioTotal;
	}


	public void setPrecioTotal(float precioTotal) {
		this.precioTotal = precioTotal;
	}


	public LocalDate getFechaEntrada() {
		return fechaEntrada;
	}


	public void setFechaEntrada(LocalDate fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}


	public LocalDate getFechaSalida() {
		return fechaSalida;
	}


	public void setFechaSalida(LocalDate fechaSalida) {
		this.fechaSalida = fechaSalida;
	}


	public ESTADO getEstado() {
		return estado;
	}


	public void setEstado(ESTADO estado) {
		this.estado = estado;
	}


	public String getCodigo() {
		return codigo;
	}


	private void setCodigo() {
		String codigo = generadorCodigo();
		boolean correcto = false;
		
		while(!correcto) {
			if(codigo.matches("^[A-Za-z]{2}-[0-9]{4}$")) {
				this.codigo = codigo;
				correcto = true;
			}
		}
	}
	
	//Metodos privados de la clase reserva
	
	//Este metodo genera un codigo con el formato AA-9999
	private String generadorCodigo() {
		//Codigo a devolver
		String codigo="";
		
		//Añado dos letras:
		
		//Hago un array de letras
		String[] letras = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
		//Creo un generador
		Random generador = new Random();
		//Hago un for para hacer meter las dos letras en el codigo
		for(int i=0;i<2;i++) {
			codigo += letras[generador.nextInt(letras.length)];
		}
		
		//Añado un guion
		codigo += "-";
		//Añado los numeros:
		
		for(int i=0;i<4;i++) {
			codigo += generador.nextInt(10);
		}
		
		
		return codigo;
	}
	
	//Metodos publicos de la clase reserva
	
	//Este metodo devuelve los dias para la entrada 
	public int diasParaEntrada() {
		
		if(fechaEntrada==null) {
			System.out.println("Esta reserva no esta activa, realiza el checkIn");
			return 0;
		}
		
		ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
		
		return (int) ChronoUnit.DAYS.between(LocalDate.now(), fechaEntrada);
	}
	
	//este metodo inicializa fecha entrada
	public void hacerCheckIn() {
		this.fechaEntrada = LocalDate.now();
		this.estado = ESTADO.ACTIVA;
		this.fechaSalida = fechaEntrada.plusDays(10);
	}
	//este metodo inicializa fecha entrada con fecha especifica
	public void hacerCheckIn(int dia, int mes, int anyo) {
		
		this.fechaEntrada = LocalDate.of(anyo, mes, dia);
		this.estado = ESTADO.ACTIVA;
		this.fechaSalida = fechaEntrada.plusDays(10);
	}
	
	//Metodos abstractos de la clase reserva
	public abstract void calcularPrecioFinal();



	
	//toString
	@Override
	public String toString() {
		return "codigo=" + codigo + ", cliente=" + cliente + ", precioNoche=" + precioNoche + ", numNoches="
				+ numNoches + ", precioTotal=" + precioTotal + ", fechaEntrada=" + fechaEntrada + ", fechaSalida="
				+ fechaSalida + ", estado=" + estado;
	}
	
	
	
	
	
	
}
