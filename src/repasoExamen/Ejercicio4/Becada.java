package repasoExamen.Ejercicio4;

import java.time.LocalDate;
import java.util.Random;

public class Becada extends Matricula {



	//Atributos
	private static final float IVA = 0.21f;
	private static final float PORCENTAJE_BECA  = 0.50f;
	private String codigoBeca;
	//Construcores
	
	//contructor regular
	public Becada(String nombreAlumno, double coutaBase) {
		super(nombreAlumno, coutaBase);
		// TODO Auto-generated constructor stub
		setCodigoBeca();
		calcularImporteFinal();
		calcularFechaVencimiento();
	}
	//Contructor de volcado a array
	public Becada(String idMatricula, String nombreAlumno, double coutaBase, double importeFinal,
			LocalDate fechaInscripcion, LocalDate fechaVencimientoPago, LocalDate fechaAbono, EstadoMatricula estado, String codigoBeca) {
		super(idMatricula, nombreAlumno, coutaBase, importeFinal, fechaInscripcion, fechaVencimientoPago, fechaAbono, estado);
		// TODO Auto-generated constructor stub
		this.codigoBeca = codigoBeca;
	}
	
	//Metodos de acceso
	public String getCodigoBeca() {
		return codigoBeca;
	}
	private void setCodigoBeca() {
		String codigo = "";
		
		while(!codigo.matches("^MEC-[A-Z]{2}-[0-9]{2}-[A-Z]{2}$")) {
			codigo = generarBecaID();
			
			if(codigo.matches("^MEC-[A-Z]{2}-[0-9]{2}-[A-Z]{2}$")) {
				this.codigoBeca = codigo;
			}//fin if
		}//fin while
	}
	public static float getIva() {
		return IVA;
	}
	public static float getPorcentajeBeca() {
		return PORCENTAJE_BECA;
	}
	
	
	//Metodos privados
	private String generarBecaID() {
		//formato "MEC-AA-99-AA"
		String codigo = "MEC-";
		
		//array de letras a insertar
		String [] letras = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N",
				"O","P","Q","R","S","T","U","V","W","X","Y","Z"};
		
		//objeto random
		Random r = new Random();
		
		//bucle para insertar las dos primeras letras
		for(int i=0;i<2;i++) {
			codigo += letras[r.nextInt(letras.length)];
		}
		
		//inserto guion:
		codigo += "-";
		
		//inserto dos digitos
		codigo += r.nextInt(10,100);
		
		//inserto guion:
		codigo += "-";
		
		//Pongo las dos ultimas letras
		for(int i=0;i<2;i++) {
			codigo += letras[r.nextInt(letras.length)];
		}
		
		return codigo;
	}
	
	//Metodos abstractos de matricula
	@Override
	public void calcularFechaVencimiento() {
		// TODO Auto-generated method stub
		super.setFechaVencimientoPago(super.getFechaInscripcion().plusDays(25));
	}
	@Override
	public void calcularImporteFinal() {
		// TODO Auto-generated method stub
		double descuento = super.getCoutaBase() * PORCENTAJE_BECA;
		
		double impuesto = super.getCoutaBase() * IVA;
		
		double precio = super.getCoutaBase() - descuento + impuesto;
		
		super.setImporteFinal(precio);
	}
	
	@Override
	public String toCSV() {
		// TODO Auto-generated method stub
		
		//Orden: idMatricula#nombreAlumno#coutaBase#importeFinal#fechaInscripcion#
		//fechaVencimientoPago#fechaAbono#estado#codigoBeca#Becada
		
		
		return super.getIdMatricula()+"#"+super.getNombreAlumno()+"#"+super.getCoutaBase()
		+"#"+super.getImporteFinal()+"#"+super.getFechaInscripcion()+"#"+super.getFechaVencimientoPago()
		+"#"+super.getFechaAbono()+"#"+super.getEstado()+"#"+this.codigoBeca+"#"+"Becada";
	}
	//ToString
	@Override
	public String toString() {
		String mensaje = super.toString();
		mensaje += "=============================="+"\n";
		mensaje += "IVA: "+getIva()*100+"%"+"\n";
		mensaje += "PORCENTAJE_BECA: "+getPorcentajeBeca()*100+"%"+"\n";
		mensaje += "codigo beca: "+this.codigoBeca+"\n";
		mensaje += "=============================="+"\n";
		return mensaje;
	}
	
	
	
}
