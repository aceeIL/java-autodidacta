package repasoExamen.Ejercicio5;

import java.time.LocalDate;

public class Estandar extends Envio {
	
	//Atributos
	private static final float Recargo = 4.5f;
	
	//Constructores:
	
	//constructor regular
	public Estandar(String destinatario, float pesoKg, float precioBaseKg) {
		super(destinatario, pesoKg, precioBaseKg);
		// TODO Auto-generated constructor stub
		calcularFechaLimite();
		calcularImporteFinal();
	}
	
	
	
	//constructor del volcado de fichero a array
	public Estandar(String codigo, String destinatario, float pesoKg, float precioBaseKg, float importeFinal,
			LocalDate fechaEnvio, LocalDate fechaEntrega, LocalDate fechaLimiteEntrega, ESTADO estado) {
		super(codigo, destinatario, pesoKg, precioBaseKg, importeFinal, fechaEnvio, fechaEntrega, fechaLimiteEntrega, estado);
		// TODO Auto-generated constructor stub
	}
	
	
	
	//Metodos de acceso
	public static float getRecargo() {
		return Recargo;
	}
	
	
	//Metodos abstractos de la clase envio
	@Override
	public void calcularFechaLimite() {
		//10 dias despues de hacer un envio sera su fecha limite
		super.setFechaLimiteEntrega(getFechaEnvio().plusDays(10));
		
	}
	
	@Override
	public void calcularImporteFinal() {
		// TODO Auto-generated method stub
		float precio = super.getPesoKg()* super.getPrecioBaseKg();
		
		precio = precio + getRecargo();
		
		super.setImporteFinal(precio);
	}
	
	@Override
	public String formateadoFichero() {
		// TODO Auto-generated method stub
		
		//Orden: "IDENTIFICADOR";codigo;destinatario;pesoKg;precioBaseKg;importeFinal;fechaEnvio;
		//fechaEntrega;fechaLimiteEntrega;estado
		
		return "Estandar"+";"+super.getCodigo()+";"+super.getDestinatario()+";"+
		super.getPesoKg()+";"+super.getPrecioBaseKg()+";"+super.getImporteFinal()
		+";"+super.getFechaEnvio()+";"+super.getFechaEntrega()+";"+super.getFechaLimiteEntrega()
		+";"+super.getEstado();
	}
	
	
	
	//toString
	@Override
	public String toString() {
		String mensaje =  super.toString();
		
		mensaje += "========================"+"\n";
		mensaje += "Recargo: "+getRecargo()+"€"+"\n";
		mensaje += "========================"+"\n";
		
		return mensaje;
	}
}
