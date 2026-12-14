package repasoExamen.Ejercicio5;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public abstract class Envio implements Exportable{
	
	
	//Atributos
	private String codigo;
	private String destinatario;
	private float pesoKg;
	private float precioBaseKg;
	private float importeFinal;
	private LocalDate fechaEnvio;
	private LocalDate fechaEntrega;
	private LocalDate fechaLimiteEntrega;
	private ESTADO estado;
	
	//Constructores:
	
	//constructor regular
	public Envio(String destinatario, float pesoKg, float precioBaseKg) {
		setCodigo();
		this.destinatario = destinatario;
		this.pesoKg = pesoKg;
		this.precioBaseKg = precioBaseKg;
		this.fechaEnvio = LocalDate.now();
		this.estado = ESTADO.EN_TRANSITO;
	}
	
	
	
	//constructor del volcado de fichero a array
	public Envio(String codigo, String destinatario, float pesoKg, float precioBaseKg, float importeFinal,
			LocalDate fechaEnvio, LocalDate fechaEntrega, LocalDate fechaLimiteEntrega, ESTADO estado) {
		super();
		this.codigo = codigo;
		this.destinatario = destinatario;
		this.pesoKg = pesoKg;
		this.precioBaseKg = precioBaseKg;
		this.importeFinal = importeFinal;
		this.fechaEnvio = fechaEnvio;
		this.fechaEntrega = fechaEntrega;
		this.fechaLimiteEntrega = fechaLimiteEntrega;
		this.estado = estado;
	}

	
	
	//Metodos de acceso
	public String getCodigo() {
		return codigo;
	}



	private void setCodigo() {
		String codigo = generarCodigo();
		
		if(codigo.matches("^ENV-[0-9]{4}$")) {
			this.codigo = codigo;
		}
		else {
			while(!codigo.matches("^ENV-[0-9]{4}$")) {
				codigo = generarCodigo();
				if(codigo.matches("^ENV-[0-9]{4}$")) {
					this.codigo = codigo;
				}
			}
		}
		
	}



	public String getDestinatario() {
		return destinatario;
	}



	public void setDestinatario(String destinatario) {
		this.destinatario = destinatario;
	}



	public float getPesoKg() {
		return pesoKg;
	}



	public void setPesoKg(float pesoKg) {
		this.pesoKg = pesoKg;
	}



	public float getPrecioBaseKg() {
		return precioBaseKg;
	}



	public void setPrecioBaseKg(float precioBaseKg) {
		this.precioBaseKg = precioBaseKg;
	}



	public float getImporteFinal() {
		return importeFinal;
	}



	public void setImporteFinal(float importeFinal) {
		this.importeFinal = importeFinal;
	}



	public LocalDate getFechaEnvio() {
		return fechaEnvio;
	}



	public void setFechaEnvio(LocalDate fechaEnvio) {
		this.fechaEnvio = fechaEnvio;
	}



	public LocalDate getFechaEntrega() {
		return fechaEntrega;
	}



	public void setFechaEntrega(LocalDate fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}



	public LocalDate getFechaLimiteEntrega() {
		return fechaLimiteEntrega;
	}



	public void setFechaLimiteEntrega(LocalDate fechaLimiteEntrega) {
		this.fechaLimiteEntrega = fechaLimiteEntrega;
	}



	public ESTADO getEstado() {
		return estado;
	}



	public void setEstado(ESTADO estado) {
		this.estado = estado;
	}
	
	
	//Metodos privados
	//Metodo que genera y devuelve un codigo con formato:
	private String generarCodigo() {
		//formato ENV-9999
		
		//añado la primera parte constante del codigo
		String codigo = "ENV-";
		
		//Creo un objeto tipo Random
		Random generadorNumeros = new Random();
		
		//Hago un bucle para añadir numeros
		for(int i=0;i<4;i++) {
			codigo += generadorNumeros.nextInt(10);
		}
		
		return codigo;
	}
	//Metodos publicos
	public int diasRestantesLimite() {
		
		int dias = (int) ChronoUnit.DAYS.between(LocalDate.now(), fechaLimiteEntrega);
		
		if(dias<0 && this.getEstado() != ESTADO.ENTREGADO) {
			this.estado = ESTADO.RETRASADO;
		}
		
		return dias;
		
		
	}
	public void registrarEntrega() {
		calcularImporteFinal();
		
		this.estado = ESTADO.ENTREGADO;
		
		this.fechaEntrega = LocalDate.now();
		
	}
	public void registrarEntrega(int dia, int mes, int anio) {
		calcularImporteFinal();
		
		this.estado = ESTADO.ENTREGADO;
		
		this.fechaEntrega = LocalDate.of(anio,mes,dia);
	}
	//Metodos abstracto
	public abstract void calcularImporteFinal();
	
	public abstract void calcularFechaLimite();

	
	//toString
	@Override
	public String toString() {
		String mensaje = "**********************"+"\n";
		mensaje += "Codigo de envio: "+this.codigo+"\n";
		mensaje += "**********************"+"\n";
		mensaje += "Destinatario: "+this.destinatario+"\n";
		mensaje += "peso: "+this.pesoKg+"Kg"+"\n";
		mensaje += "precio base: "+this.precioBaseKg+"€"+"\n";
		mensaje += "importe final: "+this.importeFinal+"€"+"\n";
		mensaje += "fecha de envio: "+this.fechaEnvio+"\n";
		mensaje += "fecha de entrega: "+this.fechaEntrega+"\n";
		mensaje += "fecha limite de entrega: "+this.fechaLimiteEntrega+"\n";
		mensaje += "Estado de envio: "+this.estado+"\n";
		
		return mensaje;
	}
	

}
