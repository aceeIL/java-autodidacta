package repasoExamen.Ejercicio4;

import java.time.LocalDate;

public class Ordinaria extends Matricula {

	//Atributos
	private static final float IVA = 0.21f;
	
	//Constructores
	
	//Constructor regular
	
	public Ordinaria(String nombreAlumno, double coutaBase) {
		super(nombreAlumno, coutaBase);
		// TODO Auto-generated constructor stub
		calcularImporteFinal();
		calcularFechaVencimiento();
	}
	
	
	//Constructor para el volcado al array
	
	public Ordinaria(String idMatricula, String nombreAlumno, double coutaBase, double importeFinal,
			LocalDate fechaInscripcion, LocalDate fechaVencimientoPago, LocalDate fechaAbono, EstadoMatricula estado) {
		super(idMatricula, nombreAlumno, coutaBase, importeFinal, fechaInscripcion, fechaVencimientoPago, fechaAbono, estado);
		// TODO Auto-generated constructor stub
	}
	
	
	//Metodos de acceso
	public static float getIva() {
		return IVA;
	}
	
	
	//Metodos abstractos de matricula
	@Override
	public void calcularFechaVencimiento() {
		// TODO Auto-generated method stub
		super.setFechaVencimientoPago(super.getFechaInscripcion().plusDays(15));
	}
	@Override
	public void calcularImporteFinal() {
		// TODO Auto-generated method stub
		double precio = super.getCoutaBase() * IVA;
		
		precio += super.getCoutaBase();
		
		super.setImporteFinal(precio);
	}
	
	@Override
	public String toCSV() {
		// TODO Auto-generated method stub
		
		//Orden: idMatricula#nombreAlumno#coutaBase#importeFinal#fechaInscripcion#
		//fechaVencimientoPago#fechaAbono#estado
		
		
		return super.getIdMatricula()+"#"+super.getNombreAlumno()+"#"+super.getCoutaBase()
		+"#"+super.getImporteFinal()+"#"+super.getFechaInscripcion()+"#"+super.getFechaVencimientoPago()
		+"#"+super.getFechaAbono()+"#"+super.getEstado()+"#"+"Ordinaria";
	}
	
	//ToString
	@Override
	public String toString() {
		String mensaje = super.toString();
		mensaje += "=============================="+"\n";
		mensaje += "IVA: "+getIva()*100+"%"+"\n";
		mensaje += "=============================="+"\n";
		return mensaje;
	}
	
	
}
