package repasoExamen.Ejercicio4;

import java.time.LocalDate;

public class Empresa extends Matricula {

	//atributos
	private static final float IVA = 0.0f;
	private static final float DESCUENTO_CONVENIO  = 0.10f;
	private String razonSocialEmpresa;
	
	//constructores
	
	//constructor regular
	public Empresa(String nombreAlumno, double coutaBase,String razonSocialEmpresa) {
		super(nombreAlumno, coutaBase);
		// TODO Auto-generated constructor stub
		this.razonSocialEmpresa = razonSocialEmpresa;
		calcularImporteFinal();
		calcularFechaVencimiento();
	}
	
	//constructor del volcado al array
	public Empresa(String idMatricula, String nombreAlumno, double coutaBase, double importeFinal,
			LocalDate fechaInscripcion, LocalDate fechaVencimientoPago, LocalDate fechaAbono, EstadoMatricula estado,String razonSocialEmpresa) {
		super(idMatricula, nombreAlumno, coutaBase, importeFinal, fechaInscripcion, fechaVencimientoPago, fechaAbono, estado);
		// TODO Auto-generated constructor stub
		this.razonSocialEmpresa = razonSocialEmpresa;
	}
	
	
	
	//Metodos de acceso
	public String getRazonSocialEmpresa() {
		return razonSocialEmpresa;
	}

	public void setRazonSocialEmpresa(String razonSocialEmpresa) {
		this.razonSocialEmpresa = razonSocialEmpresa;
	}

	public static float getIva() {
		return IVA;
	}

	public static float getDescuentoConvenio() {
		return DESCUENTO_CONVENIO;
	}
	
	//Metodos abstractos de matricula
	@Override
	public void calcularFechaVencimiento() {
		// TODO Auto-generated method stub
		super.setFechaVencimientoPago(super.getFechaInscripcion().plusDays(30));
	}

	@Override
	public void calcularImporteFinal() {
		// TODO Auto-generated method stub
		double impuesto = super.getCoutaBase() * IVA;
	
		
		double descuento = super.getCoutaBase() * DESCUENTO_CONVENIO;
		
		double precio = super.getCoutaBase() - descuento + impuesto;
		
		super.setImporteFinal(precio);
	}
	
	@Override
	public String toCSV() {
		// TODO Auto-generated method stub
		
		//Orden: idMatricula#nombreAlumno#coutaBase#importeFinal#fechaInscripcion#
		//fechaVencimientoPago#fechaAbono#estado#razonSocialEmpresa
		
		
		return super.getIdMatricula()+"#"+super.getNombreAlumno()+"#"+super.getCoutaBase()
		+"#"+super.getImporteFinal()+"#"+super.getFechaInscripcion()+"#"+super.getFechaVencimientoPago()
		+"#"+super.getFechaAbono()+"#"+super.getEstado()+"#"+this.getRazonSocialEmpresa()+"#"+"Empresa";
	}
	
	//ToString
	@Override
	public String toString() {
		String mensaje = super.toString();
		mensaje += "=============================="+"\n";
		mensaje += "IVA: "+getIva()*100+"%"+"\n";
		mensaje += "DESCUENTO_CONVENIO: "+getDescuentoConvenio()*100+"%"+"\n";
		mensaje += "razon social de emmpresa: "+this.getRazonSocialEmpresa()+"\n";
		mensaje += "=============================="+"\n";
		return mensaje;
	}
}
