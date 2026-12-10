package repasoExamen.Ejercicio1;

import java.time.LocalDate;

public class Exportacion extends Factura {

	//ATRIBUTOS
	private static final float TASA_ADUANA = 50f;
	private String pais;
	
	//CONSTRUCTORES
	
	//Constructor para añadir facturas
	public Exportacion(String concepto, float base,String pais) {
		super(concepto, base);
		this.pais = pais;
	}
	
	
	
	//Constructor para pasar al fichero
	public Exportacion(String id, String concepto, float base, float precioFinal, LocalDate fechaEmision,
			LocalDate fechaPago, LocalDate fechaVencimiento, ESTADO estado,String pais) {
		super(id, concepto, base, precioFinal, fechaEmision, fechaPago, fechaVencimiento, estado);
		this.pais = pais;
	}
	
	
	//METODOS DE ACCESO
	
	public String getPais() {
		return pais;
	}



	public void setPais(String pais) {
		this.pais = pais;
	}



	public static float getTasaAduana() {
		return TASA_ADUANA;
	}

	//METODOS ABSTRACTOS A PROGRAMAR EN CLASES HIJAS DE FACTURA

	
	@Override
	public String volcarFichero() {
		// TODO Auto-generated method stub
		
		//USo el caracter separador ";"
		
		//Orden: ID;CONCEPTO;BASE;PRECIOFINAL;FECHAEMISION;FECHAPAGO;FECHAVENCIMIENTO;
		//		 ESTADO
		
		String volcado = super.getId()+";"+super.getConcepto()+";"+super.getBase()+";"
		+super.getPrecioFinal()+";"+super.getFechaEmision()+";"+super.getFechaPago()+";"
		+super.getFechaVencimiento()+";"+super.getEstado()+";"+this.pais+";"+"Exportacion";
		
		return volcado;
		
	}

	
	@Override
	public void calcularFechaVencimiento() {
		// TODO Auto-generated method stub
		super.setFechaVencimiento(super.getFechaEmision().plusDays(6));
	}

	@Override
	public void calcularPrecioFinal() {
		// TODO Auto-generated method stub
		super.setPrecioFinal(super.getBase()+Exportacion.TASA_ADUANA);
	}
	
	//toString
	@Override
	public String toString() {
		String mensaje = super.toString();
		mensaje += "Tasa de Audana: "+Exportacion.TASA_ADUANA+"\n";
		mensaje += "Pais: "+this.pais+"\n";
		return mensaje;
	}
	
}
