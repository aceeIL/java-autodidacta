package repasoExamen.Ejercicio3;

import java.time.LocalDate;

public class Internacional extends Envio {

	//atributos
	private static final float IVA = 0.0f;
	private static final float COSTE_POR_KG = 4.5f;
	private String paisDestino;
	
	
	//Constructor
	
	
	//constructor regular
	public Internacional(String destinatario, double pesoKg, double tarifaBase, boolean contrareembolso,String paisDestino) {
		super(destinatario, pesoKg, tarifaBase, contrareembolso);
		// TODO Auto-generated constructor stub
		this.paisDestino = paisDestino;
		calcularPrecioFinal();
		calcularFechaEntrega();
	}
	
	
	//constructor de volcado de fichero a array
	public Internacional(String tracking, String destinatario, double pesoKg, double tarifaBase, double precioFinal,
			boolean contrareembolso, double importeContrareembolso, LocalDate fechaEnvio, LocalDate fechaLimiteEntrega,
			LocalDate fechaEntregaReal, EstadoEnvio estado,String paisDestino) {
		super(tracking, destinatario, pesoKg, tarifaBase, precioFinal, contrareembolso, importeContrareembolso, fechaEnvio,
				fechaLimiteEntrega, fechaEntregaReal, estado);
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


	public static float getIva() {
		return IVA;
	}


	public static float getCostePorKg() {
		return COSTE_POR_KG;
	}
	
	//Metodos abstractos de la clase envio
	@Override
	public void calcularFechaEntrega() {
		// TODO Auto-generated method stub
		super.setFechaLimiteEntrega(getFechaEnvio().plusDays(10));
	}
	@Override
	public void calcularPrecioFinal() {
		// TODO Auto-generated method stub
		double precioIVA = super.getTarifaBase()*getIva();
		
		double precioPeso = getCostePorKg() * super.getPesoKg();
		
		double precio = super.getTarifaBase() + precioIVA + precioPeso;

		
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
		+"#"+super.getFechaEntregaReal()+"#"+super.getEstado()+"#"+this.getPaisDestino()+"#"+"Internacional";
		
		return volcado;
	}
	
	//ToString
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		String mensaje  = super.toString();
		mensaje += "============================="+"\n";
		mensaje += "IVA: "+getIva()*100+"%"+"\n";
		mensaje += "COSTE_POR_KG: "+getCostePorKg()+"€"+"\n";
		mensaje += "paisDestino: "+this.getPaisDestino()+"\n";
		mensaje += "============================="+"\n";
		return mensaje;
	}
	
	
}
