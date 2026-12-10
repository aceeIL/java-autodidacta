package repasoExamen.Ejercicio1;

import java.time.LocalDate;
import java.util.Random;

public abstract class Factura implements Archivable {

	//ATRIBUTOS DE CLASE
	private String id; //formato: aaaa-AA99
	private String concepto;
	private float base;
	private float precioFinal;
	private LocalDate fechaEmision;
	private LocalDate FechaPago;
	private LocalDate FechaVencimiento;
	private ESTADO estado;

	
	//CONSTRUCTORES:
	
	//Constructor para añadir facturas
	public Factura(String concepto, float base) {
		setId();
		this.concepto = concepto;
		this.base = base;
		this.fechaEmision = LocalDate.now();
		
		calcularFechaVencimiento();
		calcularPrecioFinal();
		
		this.estado = ESTADO.ENPLAZO;
	}

	
	//Constructor para pasar al fichero
	public Factura(String id, String concepto, float base, float precioFinal, LocalDate fechaEmision,
			LocalDate fechaPago, LocalDate fechaVencimiento, ESTADO estado) {
		super();
		this.id = id;
		this.concepto = concepto;
		this.base = base;
		this.precioFinal = precioFinal;
		this.fechaEmision = fechaEmision;
		FechaPago = fechaPago;
		FechaVencimiento = fechaVencimiento;
		this.estado = estado;
	}
	
	
	//METODOS DE ACCESO
	public String getId() {
		return id;
	}


	private void setId() {
		String codigo = "Error";
		
		while(codigo=="Error") {
			
			codigo = generarCodigo();
			
			if(codigo.matches("^\\d{4}-[A-Z]{2}[0-9][2]$")) {
				this.id = codigo;
			}
			else {
				codigo = "Error";
			}
		}

	}


	public String getConcepto() {
		return concepto;
	}


	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}


	public float getBase() {
		return base;
	}


	public void setBase(float base) {
		this.base = base;
	}


	public float getPrecioFinal() {
		return precioFinal;
	}


	public void setPrecioFinal(float precioFinal) {
		this.precioFinal = precioFinal;
	}


	public LocalDate getFechaEmision() {
		return fechaEmision;
	}


	public void setFechaEmision(LocalDate fechaEmision) {
		this.fechaEmision = fechaEmision;
	}


	public LocalDate getFechaPago() {
		return FechaPago;
	}


	public void setFechaPago(LocalDate fechaPago) {
		FechaPago = fechaPago;
	}


	public LocalDate getFechaVencimiento() {
		return FechaVencimiento;
	}


	public void setFechaVencimiento(LocalDate fechaVencimiento) {
		FechaVencimiento = fechaVencimiento;
	}


	public ESTADO getEstado() {
		return estado;
	}


	public void setEstado(ESTADO estado) {
		this.estado = estado;
	}
	
	
	
	//FUNCIONES ABSTRACTAS
	
	public abstract void calcularPrecioFinal();
	
	public abstract void calcularFechaVencimiento(); 
	
	
	//FUNCIONES PUBLICAS
	
	//Devuelve los días que faltan para que venza una factura
	public int diasHastaVencimiento() {
		return 0;
	}
	
	//Establece el precio final , cambia el estado de la factura a Pagada y 
	//actualiza la Fecha de Pago.
	public void pagarFactura() {
		calcularPrecioFinal();
		this.setFechaPago(LocalDate.now());
		this.setEstado(ESTADO.PAGADA);
	}
	
	//igual que pagar factura pero estableciendo una fecha de pago especifica
	public void pagarFactura(int dia,int mes, int anyo){
		calcularPrecioFinal();
		this.setFechaPago(LocalDate.of(anyo,mes,dia));
		this.setEstado(ESTADO.PAGADA);
	}

	
	//FUNCIONES PRIVADAS
	
	//Metodo que genera un codigo con el formato: aaaa-AA99 - EJ - 2026-RK66
	private String generarCodigo() {
		
		//Primero Recojo el año de la fecha actual y lo meto en el codigo
		String codigo =Integer.toString(LocalDate.now().getYear());
		//Pongo un guion
		codigo += "-";
		
		//GENERO LETRAS ALEATORIAS
		
		//Array de letras
		String[] letras = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
		
		//Creo una variable de tipo Random
		Random generador = new Random();
		
		//Bucle para integrar las letras
		for(int i =0;i<2;i++) {
			codigo += letras[generador.nextInt(letras.length)];
		}
		
		//GENERO NUMEROS ALEATORIOS
		
		codigo += generador.nextInt(10,100);
		
		return codigo;
		
	}

	
	
	//ToString
	@Override
	public String toString() {
		String mensaje = "*************"+"\n";
		mensaje += "Factura con id - "+ this.id+"\n";
		mensaje += "*************"+"\n";
		mensaje += "-------- PROPIEDADES --------"+"\n"+"\n";
		mensaje += "concepto: "+this.concepto+"\n";
		
		mensaje += "Precio base: "+this.base+"\n";
		mensaje += "Precio Final: "+this.precioFinal+"\n";
		
		mensaje += "Fecha de Emision: "+this.fechaEmision+"\n";
		mensaje += "Fecha de Vencimiento: "+this.FechaVencimiento+"\n";
		mensaje += "Fecha de Pago: "+this.FechaPago+"\n";
		mensaje += "Estado: "+this.estado+"\n";
		
		
		
		return  mensaje;
	}
	
	
	
	
	
}
