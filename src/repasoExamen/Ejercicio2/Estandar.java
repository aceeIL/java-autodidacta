package repasoExamen.Ejercicio2;

import java.time.LocalDate;

public class Estandar extends Reserva {

	//Atributos
	private static final float IVA = 0.10f;
	
	//Constructores

	public Estandar(String cliente, float precioNoche, int numNoches) {
		super(cliente, precioNoche, numNoches);
		
	}
	
	public Estandar(String codigo, String cliente, float precioNoche, int numNoches, float precioTotal,
			LocalDate fechaEntrada, LocalDate fechaSalida, ESTADO estado) {
		super(codigo, cliente, precioNoche, numNoches, precioTotal, fechaEntrada, fechaSalida, estado);
		
	}

	
	//Metodos de acceso
	public static float getIva() {
		return IVA;
	}
	
	//Metodos abstratcos de la clase reserva
	@Override
	public void calcularPrecioFinal() {
		// TODO Auto-generated method stub
		float total = super.getPrecioNoche()*super.getNumNoches();
		total = total + (total*IVA);
		
		super.setPrecioTotal(total);
	}
	@Override
	public String escribirFichero() {
		//orden codigo,cliente,precioNoche,numNoches,precioTotal,fechaEntrada,
		//fechaSalida,estado
		String volcado = super.getCodigo()+";"+super.getCliente()+";"+super.getPrecioNoche()
		+";"+super.getNumNoches()+";"+super.getPrecioTotal()+";"+super.getFechaEntrada()+";"
		+super.getFechaSalida()+";"+super.getEstado()+";"+"Estandar";
		
		return volcado;
	}
	
	
	//toString
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		String mensaje = super.toString()+"\n";
		
		mensaje += "*******************"+"\n";
		mensaje += "IVA: "+getIva()*100+"%"+"\n";
		mensaje += "*******************"+"\n";
		
		return mensaje;
	}
	
	
}
