package repasoExamen.Ejercicio4;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class GestorMatricula {

	//atributos
	private ArrayList<Matricula> matriculas;
	
	//Constructor
	public GestorMatricula(ArrayList<Matricula> matriculas) {
		super();
		this.matriculas = matriculas;
	}
	
	//METODOS DE RECURSOS A FICHEROS
	public String matriculasTXT() {
		String matricula = System.getProperty("user.dir")+"/src/repasoExamen/"
				+ "Ejercicio4/matriculas.txt";
		
		return matricula;
	}
	
	//METODOS DE VOLCADO DE DATOS
	
	//Metodo para volcar datos al fichero
	public void volcarAlFichero() {
		try(BufferedWriter bf = new BufferedWriter(new FileWriter(matriculasTXT()))){
			String registro ="";
			
			for(Matricula m : matriculas){
				if(m!=null) {
					registro = m.toCSV();
					bf.write(registro);
					bf.newLine();
				}
			}
			
		} 
		
		
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	//Metodo para volcar datos del fichero al array
	public void volcarALArray(ArrayList<Matricula> matriculas) {
		try(BufferedReader bf = new BufferedReader(new FileReader(matriculasTXT()))) {
			
			String registro = "";
			
			while(registro!=null) {
				registro = bf.readLine();
				
				if(registro!=null) {
					String[] datos = registro.split("#");
					
					//datos comunes:
					
					//Orden: idMatricula#nombreAlumno#coutaBase#importeFinal#fechaInscripcion#
					//fechaVencimientoPago#fechaAbono#estado
					
					String idMatricula = datos[0];
					String nombreAlumno = datos[1];
					double coutaBase = Double.parseDouble(datos[2]);
					double importeFinal = Double.parseDouble(datos[3]);
					LocalDate fechaInscripcion = LocalDate.parse(datos[4]);
					LocalDate fechaVencimientoPago = LocalDate.parse(datos[5]);
					
					LocalDate fechaAbono;
					
					
					if(datos[6].equals("null") || datos[6]==null) {
						
						fechaAbono = null;
					}
					else {
						fechaAbono =  LocalDate.parse(datos[6]);
					}
					
					EstadoMatricula estado = EstadoMatricula.valueOf(datos[7]);
					
					//Ahora con los datos no comunes:
					//Para una ordinaria:
					if(datos[8].equalsIgnoreCase("Ordinaria")) {
						matriculas.add(new Ordinaria(idMatricula,nombreAlumno,coutaBase
								,importeFinal,fechaInscripcion,fechaVencimientoPago,fechaAbono
								,estado));
					}
					
					//Para una Becada:
					else if(datos[9].equalsIgnoreCase("Becada")) {
						String becaID = datos[8];
						
						matriculas.add(new Becada(idMatricula,nombreAlumno,coutaBase
								,importeFinal,fechaInscripcion,fechaVencimientoPago,fechaAbono
								,estado,becaID));
						
					}
					
					//Para una Intensiva:
					else if(datos[9].equalsIgnoreCase("Intensiva")) {
						int horasPracticas = Integer.parseInt(datos[8]);
						
						matriculas.add(new Intensiva(idMatricula,nombreAlumno,coutaBase
								,importeFinal,fechaInscripcion,fechaVencimientoPago,fechaAbono
								,estado,horasPracticas));
					}
					
					//Para una Empresa:
					else if(datos[9].equalsIgnoreCase("Empresa")) {
						String razonSocialEmpresa = datos[8];
						
						matriculas.add(new Empresa(idMatricula,nombreAlumno,coutaBase
								,importeFinal,fechaInscripcion,fechaVencimientoPago,fechaAbono
								,estado,razonSocialEmpresa));
					}
					
				}
			}
			
		} 
		
		
		catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	//METODOS DEL MENU
	
	//CASE 1
	public void añadirMatricula(String tipo) {
		
		if(tipo.equalsIgnoreCase("A")) {
			String nombreAlumno = IO.readln("Introduce el nombre del alumno: ");
			double coutaBase =Double.parseDouble(IO.readln("Introduce la couta base del alumno :"));
			
			System.out.println("Añadiendo matricula...");
			this.matriculas.add(new Ordinaria(nombreAlumno,coutaBase));
			volcarAlFichero();
			System.out.println("Volciendo al menu inicial...\n");
		}
		else if(tipo.equalsIgnoreCase("B")) {
			String nombreAlumno = IO.readln("Introduce el nombre del alumno: ");
			double coutaBase =Double.parseDouble(IO.readln("Introduce la couta base del alumno :"));
			
			
			this.matriculas.add(new Becada(nombreAlumno,coutaBase));
			System.out.println("Añadiendo matricula...");
			volcarAlFichero();
			System.out.println("Volciendo al menu inicial...\n");
		}
		else if(tipo.equalsIgnoreCase("C")) {
			String nombreAlumno = IO.readln("Introduce el nombre del alumno: ");
			double coutaBase =Double.parseDouble(IO.readln("Introduce la couta base del alumno :"));
			int horasPracticas = Integer.parseInt(IO.readln("Introduce las horas practicas del alumno: "));
			
			System.out.println("Añadiendo matricula...");
			this.matriculas.add(new Intensiva(nombreAlumno,coutaBase,horasPracticas));
			volcarAlFichero();
			System.out.println("Volciendo al menu inicial...\n");
		}
		else if(tipo.equalsIgnoreCase("D")) {
			String nombreAlumno = IO.readln("Introduce el nombre del alumno: ");
			double coutaBase =Double.parseDouble(IO.readln("Introduce la couta base del alumno :"));
			String razonSocialEmpresa = IO.readln("Introduce la razon social de la empresa: ");
			
			System.out.println("Añadiendo matricula...");
			this.matriculas.add(new Empresa(nombreAlumno,coutaBase,razonSocialEmpresa));
			volcarAlFichero();
			System.out.println("Volciendo al menu inicial...\n");
		}
		
	}
	//CASE 2
	
	//Metodo para pagar una matricula
	public void pagarMatricula(String codigo) {
		Matricula aux = devolverMatriculaByCodigo(codigo);
		
		String fecha = IO.readln("Desea usar la fecha actual en el pago? (si/no)");
		
		if(fecha.equalsIgnoreCase("si")) {
			aux.abonarMatricula();
		}
		else {
			int anho = Integer.parseInt(IO.readln("Introduzca el año de pago"));
			int mes = Integer.parseInt(IO.readln("Introduzca el mes de pago"));
			int dia = Integer.parseInt(IO.readln("Introduzca el dia de pago"));
			
			aux.abonarMatricula(anho, mes, dia);
		}
	}
	
	//metodo que devuelve una matricula buscada por codigo en el array
	private Matricula devolverMatriculaByCodigo(String codigo) {
		for(Matricula m :  matriculas) {
			if(m!=null) {
				if(m.getIdMatricula().equals(codigo)) {
					return m;
				}
			}
		}
		return null;
	}
	//CASE 3
	public void buscarMatriculaByTipo(String tipo) {
		for(Matricula m :  matriculas) {
			if(m!=null) {
				
				if(tipo.equalsIgnoreCase("A")) {
					
					if(m instanceof Ordinaria) {
						System.out.println(m);
					}
					
				}//cierre de if(tipo.equals("A"))
				
				else if(tipo.equalsIgnoreCase("B")) {
					if(m instanceof Becada) {
						System.out.println(m);
					}
					
				}//cierre de else-if(tipo.equals("B"))
				
				else if(tipo.equalsIgnoreCase("C")) {
					if(m instanceof Intensiva) {
						System.out.println(m);
					}
					
				}//cierre de else-if(tipo.equals("C"))
				
				else if(tipo.equalsIgnoreCase("D")) {
					if(m instanceof Empresa) {
						System.out.println(m);
					}
					
				}//cierre de else-if(tipo.equals("D"))
			
				
			}//cierre de if(m!=null)
			
		}//cierre del for
		
	}//cierre de metodo buscarMatriculaByTipo()
	
	//CASE 4
	public void mostrarImpagadas() {
		
		for(Matricula m : matriculas ) {
			if(m!=null) {
				//Uso este metodo para actualizar a impagada las que esten retrasadas
				m.diasParaVencimiento();
				
				if(m.getEstado().equals(EstadoMatricula.IMPAGADA)) {
					System.out.println("*********************");
					System.out.println("MATRICULAS IMPAGADAS");
					System.out.println("*********************"+"\n");
					System.out.println(m);
				}
			}
		}
			
	}
	//CASE 5
	public void calcularRecaudado() {
		double suma = 0;
		for(Matricula m : matriculas ) {
			if(m!=null) {
				if(m.getEstado().equals(EstadoMatricula.ABONADA)) {
					suma += m.getImporteFinal();
				}
			}
		}
		
		System.out.println("******************************");
		System.out.println("TOTAL RECAUDADO: "+suma+"€");
		System.out.println("******************************");
	}
	//CASE 6
	public void eliminarMatricula(String codigo) {
		Iterator<Matricula> it = matriculas.iterator();
		
		while(it.hasNext()) {
			if(it.next().getIdMatricula().equals(codigo)) {
				it.remove();
			}
		}
	}
	public void buscarMatriculaByCodigo(String codigo) {
		for(Matricula m :  matriculas) {
			if(m!=null) {
				if(m.getIdMatricula().equals(codigo)) {
					System.out.println(m);
				}
			}
		}
	}
		
	

}
