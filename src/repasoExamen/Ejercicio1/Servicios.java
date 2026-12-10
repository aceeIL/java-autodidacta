package repasoExamen.Ejercicio1;

import java.time.LocalDate;

public class Servicios extends Factura {

	//ATRIBUTOS
		private static final float IVA = 0.21f;
		private float IRPF;
		
		//CONSTRUCTORES



		//Constructor para añadir facturas
		public Servicios(String concepto, float base) {
			super(concepto, base);
			// TODO Auto-generated constructor stub
			this.IRPF = 0.15f;
		}
		
		
		
		//Constructor para pasar al fichero
		public Servicios(String id, String concepto, float base, float precioFinal, LocalDate fechaEmision,
				LocalDate fechaPago, LocalDate fechaVencimiento, ESTADO estado,float IRPF) {
			super(id, concepto, base, precioFinal, fechaEmision, fechaPago, fechaVencimiento, estado);
			// TODO Auto-generated constructor stub
			this.IRPF = IRPF;
		}
		
		
		//METODOS DE ACCESO
		
		public static float getIva() {
			return IVA;
		}
		
		public float getIRPF() {
			return IRPF;
		}
		public void setIRPF(float iRPF) {
			IRPF = iRPF;
		}

		//METODOS ABSTRACTOS A PROGRAMAR EN CLASES HIJAS DE FACTURA



		@Override
		public String volcarFichero() {
			// TODO Auto-generated method stub
			
			//USo el caracter separador ";"
			
			//Orden: ID;CONCEPTO;BASE;PRECIOFINAL;FECHAEMISION;FECHAPAGO;FECHAVENCIMIENTO;
			//		 ESTADO;IRPF
			
			String volcado = super.getId()+";"+super.getConcepto()+";"+super.getBase()+";"
			+super.getPrecioFinal()+";"+super.getFechaEmision()+";"+super.getFechaPago()+";"
			+super.getFechaVencimiento()+";"+super.getEstado()+";"+this.getIRPF()+";"+"Servicios";
			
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
			float precioFinal = super.getBase() * (1+IVA);
			
			precioFinal = precioFinal - (precioFinal*IRPF);
			
			super.setPrecioFinal(precioFinal);
		}
		
		//toString
		@Override
		public String toString() {
			String mensaje = super.toString();
			mensaje += "IVA: "+Servicios.IVA+"\n";
			mensaje += "IRPF: "+this.IRPF+"\n";
			return mensaje;
		}
}
