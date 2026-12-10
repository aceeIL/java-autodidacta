package repasoExamen.Ejercicio3;

import java.time.LocalDate;

public class Fragil extends Envio {

	//atributos
	private static final float IVA = 0.21f;
	private static final float SEGURO_ROTURA = 0.15f;
	private String descripcionContenido;
	
	//Constructor
	
	//constructor regular
	public Fragil(String destinatario, double pesoKg, double tarifaBase, boolean contrareembolso,String descripcionContenido) {
		super(destinatario, pesoKg, tarifaBase, contrareembolso);
		// TODO Auto-generated constructor stub
		this.descripcionContenido  = descripcionContenido;
		calcularFechaEntrega();
		calcularPrecioFinal();
	}
	
	//constructor de volcado de fichero a array
	public Fragil(String tracking, String destinatario, double pesoKg, double tarifaBase, double precioFinal,
			boolean contrareembolso, double importeContrareembolso, LocalDate fechaEnvio, LocalDate fechaLimiteEntrega,
			LocalDate fechaEntregaReal, EstadoEnvio estado,String descripcionContenido) {
		super(tracking, destinatario, pesoKg, tarifaBase, precioFinal, contrareembolso, importeContrareembolso, fechaEnvio,
				fechaLimiteEntrega, fechaEntregaReal, estado);
		// TODO Auto-generated constructor stub
		this.descripcionContenido = descripcionContenido;
	}

	
	//Metodos de acceso
	public String getDescripcionContenido() {
		return descripcionContenido;
	}

	public void setDescripcionContenido(String descripcionContenido) {
		this.descripcionContenido = descripcionContenido;
	}

	public static float getIva() {
		return IVA;
	}

	public static float getSeguroRotura() {
		return SEGURO_ROTURA;
	}
	
	//Metodos abstractos de la clase envio
	@Override
	public void calcularFechaEntrega() {
		// TODO Auto-generated method stub
		super.setFechaLimiteEntrega(getFechaEnvio().plusDays(3));
	}
	@Override
	public void calcularPrecioFinal() {
		// TODO Auto-generated method stub
		double precioIVA = super.getTarifaBase()*getIva();
		
		double precioSEGURO = super.getTarifaBase()*getSeguroRotura();
		
		double precio = super.getTarifaBase() + precioIVA + precioSEGURO;
		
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
		+"#"+super.getFechaEntregaReal()+"#"+super.getEstado()+"#"+this.getDescripcionContenido()+"#"+"Fragil";
		
		return volcado;
	}
	
	//ToString
		@Override
		public String toString() {
			// TODO Auto-generated method stub
			String mensaje  = super.toString();
			mensaje += "============================="+"\n";
			mensaje += "IVA: "+getIva()*100+"%"+"\n";
			mensaje += "SEGURO_ROTURA: "+getSeguroRotura()*100+"%"+"\n";
			mensaje += "descripcionContenido: "+this.getDescripcionContenido()+"\n";
			mensaje += "============================="+"\n";
			return mensaje;
		}
	
}
