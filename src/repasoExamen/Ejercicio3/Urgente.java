package repasoExamen.Ejercicio3;

import java.time.LocalDate;

public class Urgente extends Envio {


	//atributos
	private static final float IVA = 0.21f;
	private static final float SUPLEMENTO_EXPRESS = 12.0f;
	
	//constructor
	
	//constructor regular
	public Urgente(String destinatario, double pesoKg, double tarifaBase, boolean contrareembolso) {
		super(destinatario, pesoKg, tarifaBase, contrareembolso);
		// TODO Auto-generated constructor stub
		 calcularFechaEntrega();
		 calcularPrecioFinal();
	}
	
	//constructor de volcado de fichero a array
	public Urgente(String tracking, String destinatario, double pesoKg, double tarifaBase, double precioFinal,
			boolean contrareembolso, double importeContrareembolso, LocalDate fechaEnvio, LocalDate fechaLimiteEntrega,
			LocalDate fechaEntregaReal, EstadoEnvio estado) {
		super(tracking, destinatario, pesoKg, tarifaBase, precioFinal, contrareembolso, importeContrareembolso, fechaEnvio,
				fechaLimiteEntrega, fechaEntregaReal, estado);
		// TODO Auto-generated constructor stub
	}
	
	
	//Metodos de acceso
	public static float getIva() {
		return IVA;
	}

	public static float getSuplementoExpress() {
		return SUPLEMENTO_EXPRESS;
	}
	
	
	//Metodos abstractos de envio
	@Override
	public void calcularFechaEntrega() {
		// TODO Auto-generated method stub
		super.setFechaLimiteEntrega(getFechaEnvio().plusDays(1));
	}
	@Override
	public void calcularPrecioFinal() {
		// TODO Auto-generated method stub
		double precio = super.getTarifaBase() + (super.getTarifaBase()*getIva());
		
		precio += SUPLEMENTO_EXPRESS;
		
		super.setPrecioFinal(precio);
	}
	@Override
	public String generarLineaFichero() {
		// TODO Auto-generated method stub
		
		//Orden:
		//Tracking#destinatario#peso#tarifaBase#precioFinal#contrareembolso#
		//importeContrareembolso#fechaEnvio#fechaLimiteEntrega#fechaEntregaReal#
		//estado
		String volcado = super.getTracking()+"#"+super.getDestinatario()+"#"+super.getPesoKg()
		+"#"+super.getTarifaBase()+"#"+super.getPrecioFinal()+"#"+super.getContrareembolso()
		+"#"+super.getImporteContrareembolso()+"#"+super.getFechaEnvio()+"#"+super.getFechaLimiteEntrega()
		+"#"+super.getFechaEntregaReal()+"#"+super.getEstado()+"#"+"Urgente";
		
		return volcado;
	}
	//ToString
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		String mensaje  = super.toString();
		mensaje += "============================="+"\n";
		mensaje += "IVA: "+getIva()*100+"%"+"\n";
		mensaje += "SUPLEMENTO_EXPRESS: "+getSuplementoExpress()+"€"+"\n";
		mensaje += "============================="+"\n";
		return mensaje;
	}
	
}
