package repasoExamen.Ejercicio1;

import java.time.LocalDate;

public class Intracomunitaria extends Factura {
	
	//ATRIBUTOS
		private float IVA = 0;
		
		//CONSTRUCTORES
		
		//Constructor para añadir facturas
		public Intracomunitaria(String concepto, float base) {
			super(concepto, base);
			// TODO Auto-generated constructor stub
			this.IVA = 0;
		}
		
		
		
		//Constructor para pasar al fichero
		public Intracomunitaria(String id, String concepto, float base, float precioFinal, LocalDate fechaEmision,
				LocalDate fechaPago, LocalDate fechaVencimiento, ESTADO estado,float IVA) {
			super(id, concepto, base, precioFinal, fechaEmision, fechaPago, fechaVencimiento, estado);
			// TODO Auto-generated constructor stub
			this.IVA = IVA;
		}
		
		
		//METODOS DE ACCESO
		
		
		public float getIVA() {
			return IVA;
		}



		public void setIVA(float iVA) {
			IVA = iVA;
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
			+super.getFechaVencimiento()+";"+super.getEstado()+";"+this.getIVA()+";"+"Intracomunitaria";
		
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
			super.setPrecioFinal(super.getBase() + (super.getBase() * IVA));
		}
		
		//toString
		@Override
		public String toString() {
			String mensaje = super.toString();
			mensaje += "IVA: "+this.getIVA()+"\n";
			return mensaje;
		}
		
		
}
