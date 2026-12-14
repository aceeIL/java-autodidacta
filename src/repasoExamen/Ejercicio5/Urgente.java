package repasoExamen.Ejercicio5;

import java.time.LocalDate;

public class Urgente extends Envio {

	//Atributos
		private static final float porcentajeUrgencia = 0.25f;
		
		//Constructores:
		
		//constructor regular
		public Urgente(String destinatario, float pesoKg, float precioBaseKg) {
			super(destinatario, pesoKg, precioBaseKg);
			// TODO Auto-generated constructor stub
			calcularFechaLimite();
			calcularImporteFinal();
		}
		
		
		
		//constructor del volcado de fichero a array
		public Urgente(String codigo, String destinatario, float pesoKg, float precioBaseKg, float importeFinal,
				LocalDate fechaEnvio, LocalDate fechaEntrega, LocalDate fechaLimiteEntrega, ESTADO estado) {
			super(codigo, destinatario, pesoKg, precioBaseKg, importeFinal, fechaEnvio, fechaEntrega, fechaLimiteEntrega, estado);
			// TODO Auto-generated constructor stub
			
		}
		
		
		
		//Metodos de acceso
		public static float getPorcentajeUrgencia() {
			return porcentajeUrgencia;
		}
		
		
		//Metodos abstractos de la clase envio
		@Override
		public void calcularFechaLimite() {
			//2 dias despues de hacer un envio sera su fecha limite
			super.setFechaLimiteEntrega(getFechaEnvio().plusDays(2));
			
		}
		
		@Override
		public void calcularImporteFinal() {
			// TODO Auto-generated method stub
			float precio = (super.getPesoKg()*super.getPrecioBaseKg()) * (1+porcentajeUrgencia);
			
			super.setImporteFinal(precio);
		}
		
		@Override
		public String formateadoFichero() {
			// TODO Auto-generated method stub
			
			//Orden: "IDENTIFICADOR";codigo;destinatario;pesoKg;precioBaseKg;importeFinal;fechaEnvio;
			//fechaEntrega;fechaLimiteEntrega;estado
			
			return "Urgente"+";"+super.getCodigo()+";"+super.getDestinatario()+";"+
			super.getPesoKg()+";"+super.getPrecioBaseKg()+";"+super.getImporteFinal()
			+";"+super.getFechaEnvio()+";"+super.getFechaEntrega()+";"+super.getFechaLimiteEntrega()
			+";"+super.getEstado();
		}
		
		
		
		//toString
		@Override
		public String toString() {
			String mensaje =  super.toString();
			
			mensaje += "==================================="+"\n";
			mensaje += "Porcentaje impuesto en urgencia: "+getPorcentajeUrgencia()*100+"%"+"\n";
			mensaje += "==================================="+"\n";
			
			return mensaje;
		}
}
