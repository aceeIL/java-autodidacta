package repasoExamen.Ejercicio5;

import java.time.LocalDate;

public class Fragil extends Envio {

	//Atributos
	private static final float Seguro_Fijo = 12.0f;
	private float embalajeEspecial;
	
	//Constructores:
	
	//constructor regular
	public Fragil(String destinatario, float pesoKg, float precioBaseKg,float embalajeEspecial) {
		super(destinatario, pesoKg, precioBaseKg);
		// TODO Auto-generated constructor stub
		this.embalajeEspecial = embalajeEspecial;
		calcularFechaLimite();
		calcularImporteFinal();
	}
	
	
	
	//constructor del volcado de fichero a array
	public Fragil(String codigo, String destinatario, float pesoKg, float precioBaseKg, float importeFinal,
			LocalDate fechaEnvio, LocalDate fechaEntrega, LocalDate fechaLimiteEntrega, ESTADO estado,float embalajeEspecial) {
		super(codigo, destinatario, pesoKg, precioBaseKg, importeFinal, fechaEnvio, fechaEntrega, fechaLimiteEntrega, estado);
		// TODO Auto-generated constructor stub
		this.embalajeEspecial = embalajeEspecial;
	}
	
	
	
	//Metodos de acceso
	public float getEmbalajeEspecial() {
		return embalajeEspecial;
	}



	public void setEmbalajeEspecial(float embalajeEspecial) {
		this.embalajeEspecial = embalajeEspecial;
	}



	public static float getSeguroFijo() {
		return Seguro_Fijo;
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
		float precio = super.getPesoKg()*super.getPrecioBaseKg();
		
		precio = precio + getSeguroFijo() + getEmbalajeEspecial();
		
		super.setImporteFinal(precio);
	}
	
	@Override
	public String formateadoFichero() {
		// TODO Auto-generated method stub
		
		//Orden: "IDENTIFICADOR";codigo;destinatario;pesoKg;precioBaseKg;importeFinal;fechaEnvio;
		//fechaEntrega;fechaLimiteEntrega;estado
		
		return "Fragil"+";"+super.getCodigo()+";"+super.getDestinatario()+";"+
		super.getPesoKg()+";"+super.getPrecioBaseKg()+";"+super.getImporteFinal()
		+";"+super.getFechaEnvio()+";"+super.getFechaEntrega()+";"+super.getFechaLimiteEntrega()
		+";"+super.getEstado()+";"+this.embalajeEspecial;
	}
	
	
	
	//toString
	@Override
	public String toString() {
		String mensaje =  super.toString();
		
		mensaje += "========================"+"\n";
		mensaje += "Recargo: "+getSeguroFijo()+"€"+"\n";
		mensaje += "Embalaje: "+getSeguroFijo()+"€"+"\n";
		mensaje += "========================"+"\n";
		
		return mensaje;
	}
}
