package repasoExamen.Ejercicio5;

import java.time.LocalDate;

public class Internacional extends Envio {

	//Atributos
		private static final float tasaAduanera  = 0.18f;
		private String paisDestino;
		
		//Constructores:
		
		//constructor regular
		public Internacional(String destinatario, float pesoKg, float precioBaseKg,String paisDestino) {
			super(destinatario, pesoKg, precioBaseKg);
			// TODO Auto-generated constructor stub
			this.paisDestino = paisDestino;
			calcularFechaLimite();
			calcularImporteFinal();
		}
		
		
		
		//constructor del volcado de fichero a array
		public Internacional(String codigo, String destinatario, float pesoKg, float precioBaseKg, float importeFinal,
				LocalDate fechaEnvio, LocalDate fechaEntrega, LocalDate fechaLimiteEntrega, ESTADO estado,String paisDestino) {
			super(codigo, destinatario, pesoKg, precioBaseKg, importeFinal, fechaEnvio, fechaEntrega, fechaLimiteEntrega, estado);
			// TODO Auto-generated constructor stub
			this.paisDestino = paisDestino;
		}
		
		
		
		//Metodos de acceso
		public String getPaisDestino() {
			return paisDestino;
		}



		public void setPaisDestino(String paisDestino) {
			this.paisDestino = paisDestino;
		}



		public static float getTasaAduanera() {
			return tasaAduanera;
		}
		
		
		//Metodos abstractos de la clase envio
		@Override
		public void calcularFechaLimite() {
			//15 dias despues de hacer un envio sera su fecha limite
			super.setFechaLimiteEntrega(getFechaEnvio().plusDays(15));
			
		}



		@Override
		public void calcularImporteFinal() {
			// TODO Auto-generated method stub
			float precio = (super.getPesoKg()* super.getPrecioBaseKg()) * (1+tasaAduanera);
			
			super.setImporteFinal(precio);
		}
		
		@Override
		public String formateadoFichero() {
			// TODO Auto-generated method stub
			
			//Orden: "IDENTIFICADOR";codigo;destinatario;pesoKg;precioBaseKg;importeFinal;fechaEnvio;
			//fechaEntrega;fechaLimiteEntrega;estado
			
			return "Internacional"+";"+super.getCodigo()+";"+super.getDestinatario()+";"+
			super.getPesoKg()+";"+super.getPrecioBaseKg()+";"+super.getImporteFinal()
			+";"+super.getFechaEnvio()+";"+super.getFechaEntrega()+";"+super.getFechaLimiteEntrega()
			+";"+super.getEstado()+";"+this.paisDestino;
		}
		
		
		
		//toString
		@Override
		public String toString() {
			String mensaje =  super.toString();
			
			mensaje += "========================"+"\n";
			mensaje += "tasa aduanera: "+getTasaAduanera()*100+"%"+"\n";
			mensaje += "pais de destino: "+this.paisDestino+"\n";
			mensaje += "========================"+"\n";
			
			return mensaje;
		}
}
