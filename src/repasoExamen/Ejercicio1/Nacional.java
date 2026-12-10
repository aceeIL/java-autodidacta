package repasoExamen.Ejercicio1;

import java.time.LocalDate;

public class Nacional extends Factura {

	//ATRIBUTOS
	private static final float IVA = 0.21f;
	
	//CONSTRUCTORES
	
	//Constructor para añadir facturas
	public Nacional(String concepto, float base) {
		super(concepto, base);
		// TODO Auto-generated constructor stub
	}
	
	
	
	//Constructor para pasar al fichero
	public Nacional(String id, String concepto, float base, float precioFinal, LocalDate fechaEmision,
			LocalDate fechaPago, LocalDate fechaVencimiento, ESTADO estado) {
		super(id, concepto, base, precioFinal, fechaEmision, fechaPago, fechaVencimiento, estado);
		// TODO Auto-generated constructor stub
	}
	
	
	//METODOS DE ACCESO
	
	public static float getIva() {
		return IVA;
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
		+super.getFechaVencimiento()+";"+super.getEstado();
		
		return volcado;
		
	}



	@Override
	public void calcularPrecioFinal() {
		// TODO Auto-generated method stub
		super.setPrecioFinal(super.getBase() * (1+IVA));
	}
	
	//toString
	@Override
	public String toString() {
		String mensaje = super.toString();
		mensaje += "IVA: "+Nacional.IVA+"\n";
		return mensaje;
	}



	@Override
	public void calcularFechaVencimiento() {
		// TODO Auto-generated method stub
		super.setFechaVencimiento(super.getFechaEmision().plusDays(6));
	}
	
	
	
}
