package repasoExamen.Ejercicio4;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public abstract class Matricula implements Guardable{

	//Atributos
	private String idMatricula;
	private String nombreAlumno;
	private double coutaBase;
	private double importeFinal;
	private LocalDate fechaInscripcion;
	private LocalDate fechaVencimientoPago;
	private LocalDate fechaAbono;
	private EstadoMatricula estado;

	
	//Constructores:
	
	//Contructor regular
	public Matricula(String nombreAlumno, double coutaBase) {
		setIdMatricula();
		this.nombreAlumno = nombreAlumno;
		this.coutaBase = coutaBase;
		this.fechaInscripcion = LocalDate.now();
		this.estado = EstadoMatricula.PENDIENTE;
	}
	
	//Constructor de volcado al array
	public Matricula(String idMatricula, String nombreAlumno, double coutaBase, double importeFinal,
			LocalDate fechaInscripcion, LocalDate fechaVencimientoPago, LocalDate fechaAbono, EstadoMatricula estado) {
		super();
		this.idMatricula = idMatricula;
		this.nombreAlumno = nombreAlumno;
		this.coutaBase = coutaBase;
		this.importeFinal = importeFinal;
		this.fechaInscripcion = fechaInscripcion;
		this.fechaVencimientoPago = fechaVencimientoPago;
		this.fechaAbono = fechaAbono;
		this.estado = estado;
	}
	
	
	//Metodos de acceso
	public String getIdMatricula() {
		return idMatricula;
	}

	private void setIdMatricula() {
		String codigo = "";
		
		while(!codigo.matches("^[0-9]{4}-[A-Za-z]{3}-[0-9]{2}$")) {
			codigo = generarCodigo();
			
			if(codigo.matches("^[0-9]{4}-[A-Za-z]{3}-[0-9]{2}$")) {
				this.idMatricula = codigo;
			}//fin if
		}//fin while
	}

	public String getNombreAlumno() {
		return nombreAlumno;
	}

	public void setNombreAlumno(String nombreAlumno) {
		this.nombreAlumno = nombreAlumno;
	}

	public double getCoutaBase() {
		return coutaBase;
	}

	public void setCoutaBase(double coutaBase) {
		this.coutaBase = coutaBase;
	}

	public double getImporteFinal() {
		return importeFinal;
	}

	public void setImporteFinal(double importeFinal) {
		this.importeFinal = importeFinal;
	}

	public LocalDate getFechaInscripcion() {
		return fechaInscripcion;
	}

	public void setFechaInscripcion(LocalDate fechaInscripcion) {
		this.fechaInscripcion = fechaInscripcion;
	}

	public LocalDate getFechaVencimientoPago() {
		return fechaVencimientoPago;
	}

	public void setFechaVencimientoPago(LocalDate fechaVencimientoPago) {
		this.fechaVencimientoPago = fechaVencimientoPago;
	}

	public LocalDate getFechaAbono() {
		return fechaAbono;
	}

	public void setFechaAbono(LocalDate fechaAbono) {
		this.fechaAbono = fechaAbono;
	}

	public EstadoMatricula getEstado() {
		return estado;
	}

	public void setEstado(EstadoMatricula estado) {
		this.estado = estado;
	}
	
	//Metodos privados
	private String generarCodigo() {
		//Codigo a devolver
		String codigo = "";
		
		//Calculo la fecha del año actual
		int añoActual = LocalDate.now().getYear();
		
		//Añado el año actual
		codigo += Integer.toString(añoActual);
		
		//Añado un guion
		codigo += "-";
		
		String [] letras = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N",
				"O","P","Q","R","S","T","U","V","W","X","Y","Z"};
		
		//bucle para meter 3 letras
		
		//Primero genero un objeto random
		Random r = new Random();
		
		for(int i = 0;i<3;i++) {
			codigo += letras[r.nextInt(letras.length)]; 
		}
		
		//Añado un guion
		codigo += "-";
		//Añado dos numeros:
		codigo += r.nextInt(10,100);
		
		
		return codigo;
	}
	//Metodos abstractos
	public abstract void calcularImporteFinal();
	
	public abstract void calcularFechaVencimiento();
	
	
	
	//Metodos publicos
	public int diasParaVencimiento() {
		int dias = 0;
		
		if(fechaVencimientoPago==null) {
			calcularFechaVencimiento();
		}
		dias  = (int) ChronoUnit.DAYS.between(LocalDate.now(), fechaVencimientoPago);
			
		if(dias<0 && this.estado!= EstadoMatricula.ABONADA) {
			this.estado = EstadoMatricula.IMPAGADA;
		}
			
		return dias;
	}
	public void abonarMatricula() {
		calcularImporteFinal();
		this.fechaAbono = LocalDate.now();
		this.estado = EstadoMatricula.ABONADA;
	}
	
	public void abonarMatricula(int anyo, int mes, int dia) {
		calcularImporteFinal();
		this.fechaAbono = LocalDate.of(anyo,mes,dia);
		this.estado = EstadoMatricula.ABONADA;
	}


	
	
	//toString
	@Override
	public String toString() {
		String mensaje  = "***********************"+"\n";
		mensaje  += "ID de la matricula: "+this.idMatricula+"\n";
		mensaje  += "***********************"+"\n";
		mensaje  += "Nombre alumno: "+this.nombreAlumno+"\n";
		mensaje  += "Couta base: "+this.coutaBase+"€"+"\n";
		mensaje  += "Importe final: "+this.importeFinal+"€"+"\n";
		mensaje  += "Fecha de inscripcion: "+this.fechaInscripcion+"\n";
		mensaje  += "Fechad de vencimiento de pago: "+this.fechaVencimientoPago+"\n";
		mensaje  += "Fecha de abono: "+this.fechaAbono+"\n";
		mensaje  += "Estado: "+this.estado+"\n";
		
		return mensaje;
	}
	



	
	
}
