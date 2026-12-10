package repasoExamen.Ejercicio3;

import java.time.LocalDate;

public class Estandar extends Envio {

	//atributos
	private static final float IVA = 0.21f;
	
	//Constructor
	
	//constructor regular
	public Estandar(String destinatario, double pesoKg, double tarifaBase,boolean contrareembolso) {
		super(destinatario, pesoKg, tarifaBase,contrareembolso);
		// TODO Auto-generated constructor stub
		calcularFechaEntrega();
		calcularPrecioFinal();
	}
	
	//constructor de volcado de fichero a array
	public Estandar(String tracking, String destinatario, double pesoKg, double tarifaBase, double precioFinal,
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
	
	//Metodos abstractos de la clase Envio
	@Override
	public void calcularFechaEntrega() {
		// TODO Auto-generated method stub
		super.setFechaLimiteEntrega(getFechaEnvio().plusDays(5));
	}
	@Override
	public void calcularPrecioFinal() {
		// TODO Auto-generated method stub
		double precio = super.getTarifaBase() + (super.getTarifaBase()*getIva());
		
		
		setPrecioFinal(precio);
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
		+"#"+super.getFechaEntregaReal()+"#"+super.getEstado()+"#"+"Estandar";
		
		return volcado;
	}
	
	//ToStrign
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		String mensaje  = super.toString();
		mensaje += "============================="+"\n";
		mensaje += "IVA: "+getIva()*100+"%"+"\n";
		mensaje += "============================="+"\n";
		return mensaje;
	}
	
	
	
	
}
