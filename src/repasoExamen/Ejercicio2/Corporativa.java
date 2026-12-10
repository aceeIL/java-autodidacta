package repasoExamen.Ejercicio2;

import java.time.LocalDate;

public class Corporativa extends Reserva {

	//Atributos
	private static final float IVA = 0.10f;
	private static final float DESCUENTO_EMPRESA = 0.15f;
	private String cifEmpresa;
	
	//Constructores:
	public Corporativa(String cliente, float precioNoche, int numNoches,String cifEmpresa) {
		super(cliente, precioNoche, numNoches);
		// TODO Auto-generated constructor stub
		this.cifEmpresa = cifEmpresa;
	}
	
	public Corporativa(String codigo, String cliente, float precioNoche, int numNoches, float precioTotal,
			LocalDate fechaEntrada, LocalDate fechaSalida, ESTADO estado,String cifEmpresa) {
		super(codigo, cliente, precioNoche, numNoches, precioTotal, fechaEntrada, fechaSalida, estado);
		// TODO Auto-generated constructor stub
		this.cifEmpresa = cifEmpresa;
	}

	//Metodos de acceso
	public String getCifEmpresa() {
		return cifEmpresa;
	}

	public void setCifEmpresa(String cifEmpresa) {
		this.cifEmpresa = cifEmpresa;
	}

	public static float getDescuentoEmpresa() {
		return DESCUENTO_EMPRESA;
	}
	
	//Metodos abstarctos de reserva
	@Override
	public void calcularPrecioFinal() {
		// TODO Auto-generated method stub
		float total = super.getPrecioNoche()*super.getNumNoches();
		
		float descuento = total*DESCUENTO_EMPRESA;
		float iva =total*IVA;
		
		total += iva -descuento; 
		
		super.setPrecioTotal(total);
	}
	
	@Override
	public String escribirFichero() {
		//orden codigo,cliente,precioNoche,numNoches,precioTotal,fechaEntrada,
		//fechaSalida,estado,cifEmpresa
		
		
		String volcado = super.getCodigo()+";"+super.getCliente()+";"+super.getPrecioNoche()
		+";"+super.getNumNoches()+";"+super.getPrecioTotal()+";"+super.getFechaEntrada()+";"
		+super.getFechaSalida()+";"+super.getEstado()+";"+this.cifEmpresa+";"+"Corporativa";
				
		return volcado;
	}
	
	//toString
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		String mensaje = super.toString()+"\n";
		
		
		
		mensaje += "*******************"+"\n";
		mensaje += "IVA: "+IVA*100+"%"+"\n";
		mensaje += "DESCUENTO_EMPRESA: "+DESCUENTO_EMPRESA+"%"+"\n";
		mensaje += "cifEmpresa: "+getCifEmpresa()+"\n";
		mensaje += "*******************"+"\n";
		
		return mensaje;
	}
	
}
