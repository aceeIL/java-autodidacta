package repasoExamen.Ejercicio4;

import java.time.LocalDate;

public class Intensiva extends Matricula {

	//atributos
	private static final float IVA = 0.21f;
	private static final float PLUS_LABORATORIO = 60.0f;
	private int horasPracticas;
	
	//constructores
	
	//constructor regular
	public Intensiva(String nombreAlumno, double coutaBase,int horasPracticas) {
		super(nombreAlumno, coutaBase);
		// TODO Auto-generated constructor stub
		this.horasPracticas = horasPracticas;
		calcularImporteFinal();
		calcularFechaVencimiento();
	}
	//constructor del volcado al array
	public Intensiva(String idMatricula, String nombreAlumno, double coutaBase, double importeFinal,
			LocalDate fechaInscripcion, LocalDate fechaVencimientoPago, LocalDate fechaAbono, EstadoMatricula estado,int horasPracticas) {
		super(idMatricula, nombreAlumno, coutaBase, importeFinal, fechaInscripcion, fechaVencimientoPago, fechaAbono, estado);
		// TODO Auto-generated constructor stub
		this.horasPracticas = horasPracticas;
	}
	
	
	//Metodos de acceso
	public int getHorasPracticas() {
		return horasPracticas;
	}
	public void setHorasPracticas(int horasPracticas) {
		this.horasPracticas = horasPracticas;
	}
	public static float getIva() {
		return IVA;
	}
	public static float getPlusLaboratorio() {
		return PLUS_LABORATORIO;
	}
	
	//Metodos abstractos de matricula
	@Override
	public void calcularFechaVencimiento() {
		// TODO Auto-generated method stub
		super.setFechaVencimientoPago(super.getFechaInscripcion().plusDays(20));
	}
	@Override
	public void calcularImporteFinal() {
		// TODO Auto-generated method stub
		double impuesto = super.getCoutaBase() * IVA;
	
		
		double precio = super.getCoutaBase() + impuesto + PLUS_LABORATORIO;
		
		super.setImporteFinal(precio);
	}
	
	@Override
	public String toCSV() {
		// TODO Auto-generated method stub
		
		//Orden: idMatricula#nombreAlumno#coutaBase#importeFinal#fechaInscripcion#
		//fechaVencimientoPago#fechaAbono#estado#horasPracticas
		
		
		return super.getIdMatricula()+"#"+super.getNombreAlumno()+"#"+super.getCoutaBase()
		+"#"+super.getImporteFinal()+"#"+super.getFechaInscripcion()+"#"+super.getFechaVencimientoPago()
		+"#"+super.getFechaAbono()+"#"+super.getEstado()+"#"+this.getHorasPracticas()+"#"+"Intensiva";
	}
	
	//ToString
	@Override
	public String toString() {
		String mensaje = super.toString();
		mensaje += "=============================="+"\n";
		mensaje += "IVA: "+getIva()*100+"%"+"\n";
		mensaje += "PLUS_LABORATORIO: "+getPlusLaboratorio()+"€"+"\n";
		mensaje += "horasPracticas: "+this.getHorasPracticas()+"h"+"\n";
		mensaje += "=============================="+"\n";
		return mensaje;
	}
	
}
