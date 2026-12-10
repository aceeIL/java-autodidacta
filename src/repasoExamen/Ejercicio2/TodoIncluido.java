package repasoExamen.Ejercicio2;

import java.time.LocalDate;

public class TodoIncluido extends Reserva {

	//Atributos
	private static final float IVA = 0.10f;
	private static final float COSTE_DIARIO_TI =30.0f;
	
	//Constructores:
	public TodoIncluido(String cliente, float precioNoche, int numNoches) {
		super(cliente, precioNoche, numNoches);
		// TODO Auto-generated constructor stub 
	}
	
	public TodoIncluido(String codigo, String cliente, float precioNoche, int numNoches, float precioTotal,
			LocalDate fechaEntrada, LocalDate fechaSalida, ESTADO estado) {
		super(codigo, cliente, precioNoche, numNoches, precioTotal, fechaEntrada, fechaSalida, estado);
		// TODO Auto-generated constructor stub
	}
	
	
	//Metodos de acceso

	public static float getIva() {
		return IVA;
	}

	public float getCOSTE_DIARIO_TI() {
		return COSTE_DIARIO_TI;
	}
	
	
	//Metodos abstractos de la clase reserva
	@Override
	public void calcularPrecioFinal() {
		// TODO Auto-generated method stub
		float total = super.getPrecioNoche()*super.getNumNoches();
		
		total = total + (total*IVA);
		
		float costePorNoche = this.getCOSTE_DIARIO_TI()*super.getNumNoches();
		
		total += costePorNoche;
		
		super.setPrecioTotal(total);
	}
	
	@Override
	public String escribirFichero() {
		//orden codigo,cliente,precioNoche,numNoches,precioTotal,fechaEntrada,
		//fechaSalida,estado,COSTE_DIARIO_TI
		
		
		String volcado = super.getCodigo()+";"+super.getCliente()+";"+super.getPrecioNoche()
		+";"+super.getNumNoches()+";"+super.getPrecioTotal()+";"+super.getFechaEntrada()+";"
		+super.getFechaSalida()+";"+super.getEstado()+";"+"TodoIncluido";
				
		return volcado;
	}
	
	//ToString
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		String mensaje = super.toString()+"\n";
		
		mensaje += "*******************"+"\n";
		mensaje += "IVA: "+IVA*100+"%"+"\n";
		mensaje += "COSTE_DIARIO_TI: "+getCOSTE_DIARIO_TI()+"€"+"\n";
		mensaje += "*******************"+"\n";
		
		return mensaje;
	}
	
}
