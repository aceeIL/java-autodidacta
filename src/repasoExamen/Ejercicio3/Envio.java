package repasoExamen.Ejercicio3;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public abstract class Envio implements SerializadoTexto{
	
	//Atributos
	private String tracking;
	private String destinatario;
	private double pesoKg;
	private double tarifaBase;
	private double precioFinal;
	private boolean contrareembolso;
	private double importeContrareembolso;
	private LocalDate fechaEnvio;
	private LocalDate fechaLimiteEntrega;
	private LocalDate fechaEntregaReal;
	private EstadoEnvio estado;

	
	
	//Constructor
	
	//Contructor regular de envios
	public Envio(String destinatario, double pesoKg, double tarifaBase, boolean contrareembolso) {
		
		setTracking();
		this.destinatario = destinatario;
		this.pesoKg = pesoKg;
		this.tarifaBase = tarifaBase;
		this.contrareembolso = contrareembolso;
		this.importeContrareembolso = 0.0;
		this.fechaEnvio = LocalDate.now();
		this.fechaLimiteEntrega = null;
		this.fechaEntregaReal = null;
		this.estado = EstadoEnvio.EN_REPARTO;
		
		
	}
	
	//Constructor de envios en caso de volcado del fichero al array
	public Envio(String tracking, String destinatario, double pesoKg, double tarifaBase, double precioFinal,
			boolean contrareembolso, double importeContrareembolso, LocalDate fechaEnvio, LocalDate fechaLimiteEntrega,
			LocalDate fechaEntregaReal,EstadoEnvio estado) {
		
		this.tracking = tracking;
		this.destinatario = destinatario;
		this.pesoKg = pesoKg;
		this.tarifaBase = tarifaBase;
		this.precioFinal = precioFinal;
		this.contrareembolso = contrareembolso;
		this.importeContrareembolso = importeContrareembolso;
		this.fechaEnvio = fechaEnvio;
		this.fechaLimiteEntrega = fechaLimiteEntrega;
		this.fechaEntregaReal = fechaEntregaReal;
		this.estado = estado;
	}
	
	//Metodos de acceso
	
	public String getTracking() {
		return tracking;
	}

	private void setTracking() {
		
		boolean encontrado = false;
		
		while(!encontrado) {
			String codigo = generadorTracking();
			
			if(codigo.matches("^ENV-[0-9]{4}[A-Za-z]{1}$")) {
				encontrado = true;
				this.tracking = codigo;
			}
		}
		
	}

	public String getDestinatario() {
		return destinatario;
	}

	public void setDestinatario(String destinatario) {
		this.destinatario = destinatario;
	}

	public double getPesoKg() {
		return pesoKg;
	}

	public void setPesoKg(double pesoKg) {
		this.pesoKg = pesoKg;
	}

	public double getTarifaBase() {
		return tarifaBase;
	}

	public void setTarifaBase(double tarifaBase) {
		this.tarifaBase = tarifaBase;
	}

	public double getPrecioFinal() {
		return precioFinal;
	}

	public void setPrecioFinal(double precioFinal) {
		this.precioFinal = precioFinal;
	}

	public boolean getContrareembolso() {
		return contrareembolso;
	}

	public void setContrareembolso(boolean contrareembolso) {
		this.contrareembolso = contrareembolso;
	}

	public double getImporteContrareembolso() {
		return importeContrareembolso;
	}

	public void setImporteContrareembolso(double importeContrareembolso) {
		this.importeContrareembolso = importeContrareembolso;
	}

	public LocalDate getFechaEnvio() {
		return fechaEnvio;
	}

	public void setFechaEnvio(LocalDate fechaEnvio) {
		this.fechaEnvio = fechaEnvio;
	}

	public LocalDate getFechaLimiteEntrega() {
		return fechaLimiteEntrega;
	}

	public void setFechaLimiteEntrega(LocalDate fechaLimiteEntrega) {
		this.fechaLimiteEntrega = fechaLimiteEntrega;
	}

	public LocalDate getFechaEntregaReal() {
		return fechaEntregaReal;
	}

	public void setFechaEntregaReal(LocalDate fechaEntregaReal) {
		this.fechaEntregaReal = fechaEntregaReal;
	}

	
	public EstadoEnvio getEstado() {
		return estado;
	}

	public void setEstado(EstadoEnvio estado) {
		this.estado = estado;
	}

	//Metodos privados
	private String generadorTracking() {
		String codigo = "ENV-";
		
		//Añado 4 digitos:
		
		//Creo un generador
		Random r = new Random();
		
		//Hago un bucle donde meto los digitos
		for(int i = 0;i<4;i++) {
			codigo += r.nextInt(10);
		}
		
		//Creo un array de letras
		String[] letras = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N",
				"O","P","Q","R","S","T","U","V","W","X","Y","Z"};
		
		codigo += letras[r.nextInt(letras.length)];
		
		return codigo;
	}
	
	
	
	//Metodos abstractos
	public abstract void calcularPrecioFinal();
	
	public abstract void calcularFechaEntrega();
	
	
	//Metodos publicos 
	public int diasRestantesEntrega() {
		calcularFechaEntrega();
		if(this.fechaLimiteEntrega!=null) {
		int dias = (int )ChronoUnit.DAYS.between(LocalDate.now(), fechaLimiteEntrega);
		
		if(dias<0 && this.fechaEntregaReal==null) {
			this.estado = EstadoEnvio.RETRASADO;
		}
		
		return dias;
		
		}
		else {
			System.out.println("Problemas en la fecha de devolucion. Devuelve 0 en "
					+ "todo caso despues de este mensaje");
		}
		return 0;
		
	}
	public void registrarEntrega() {
		calcularPrecioFinal();
		this.fechaEntregaReal = LocalDate.now();
		this.estado = EstadoEnvio.ENTREGADO;
		
	}
	public void registrarEntrega(int dia, int mes, int anyo) {
		calcularPrecioFinal();
		this.fechaEntregaReal = LocalDate.of(anyo,mes,dia);
		this.estado = EstadoEnvio.ENTREGADO;
	}
	//ToString
	@Override
	public String toString() {
		String mensaje = "******** ENVIO ********"+"\n";
		mensaje += "Codigo de tracking: "+this.tracking+"\n";
		mensaje += "destinatario: "+this.destinatario+"\n";
		mensaje += "Peso: "+this.pesoKg+"Kg"+"\n";
		mensaje += "tarifa base: "+this.tarifaBase+"€"+"\n";
		mensaje += "precio final: "+this.precioFinal+"€"+"\n";
		mensaje += "contrareembolso: "+this.contrareembolso+"\n";
		mensaje += "importeContrareembolso: "+this.importeContrareembolso+"€"+"\n";
		mensaje += "fechaEnvio: "+this.fechaEnvio+"\n";
		mensaje += "fechaLimiteEntrega: "+this.fechaLimiteEntrega+"\n";
		mensaje += "fechaEntregaReal: "+this.fechaEntregaReal+"\n";
		
		return mensaje;
	}
	
	
	

}
