package repasoExamen.Ejercicio2;

import java.time.LocalDate;

public class Suite extends Reserva {



	//Atributos
	private static final float IVA = 0.10f;
	private static final double SUPLEMENTO_SPA = 45.0;
	private boolean jacuzziPrivado;
	
	//Constructores:
	
	
	public Suite(String cliente, float precioNoche, int numNoches,boolean jacuzziPrivado) {
		super(cliente, precioNoche, numNoches);
		
		this.jacuzziPrivado = jacuzziPrivado;
	}
	
	
	
	public Suite(String codigo, String cliente, float precioNoche, int numNoches, float precioTotal,
			LocalDate fechaEntrada, LocalDate fechaSalida, ESTADO estado,boolean jacuzziPrivado) {
		super(codigo, cliente, precioNoche, numNoches, precioTotal, fechaEntrada, fechaSalida, estado);
		this.jacuzziPrivado  = jacuzziPrivado;
	}


	
	
	//Metodos de acceso
	public boolean getJacuzziPrivado() {
		return jacuzziPrivado;
	}



	public void setJacuzziPrivado(boolean jacuzziPrivado) {
		this.jacuzziPrivado = jacuzziPrivado;
	}



	public static double getSuplementoSpa() {
		return SUPLEMENTO_SPA;
	}
	
	
	//Metodos abstractos de reserva
	@Override
	public void calcularPrecioFinal() {
		// TODO Auto-generated method stub
		float total = (float) (super.getPrecioNoche()*super.getNumNoches());
		
		total = total + (total*IVA);
		
		total += SUPLEMENTO_SPA;
		
		super.setPrecioTotal(total);
	}
	
	@Override
	public String escribirFichero() {
		//orden codigo,cliente,precioNoche,numNoches,precioTotal,fechaEntrada,
		//fechaSalida,estado,jacuzziPrivado
		
		
		String volcado = super.getCodigo()+";"+super.getCliente()+";"+super.getPrecioNoche()
		+";"+super.getNumNoches()+";"+super.getPrecioTotal()+";"+super.getFechaEntrada()+";"
		+super.getFechaSalida()+";"+super.getEstado()+";"+this.jacuzziPrivado+";"+"Suite";
				
		return volcado;
	}
	
	//toString
	// TODO Auto-generated method stub
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		String mensaje = super.toString()+"\n";
		
		mensaje += "*******************"+"\n";
		mensaje += "IVA: "+IVA*100+"%"+"\n";
		mensaje += "SUPLEMENTO_SPA: "+getSuplementoSpa()+"€"+"\n";
		mensaje += "jacuzziPrivado: "+getJacuzziPrivado()+"\n";
		mensaje += "*******************"+"\n";
		
		return mensaje;
	}
	
}
