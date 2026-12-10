package repasoExamen.Ejercicio2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

public class GestorReserva {

	public static String Ruta() {
		String ruta = System.getProperty("user.dir") +"/src/repasoExamen/Ejercicio2/reservas.txt";
		
		return ruta;
	}
	
	//Atributos
	private ArrayList<Reserva> reservas;

	
	//Constructor
	public GestorReserva(ArrayList<Reserva> reservas) {
		super();
		this.reservas = reservas;
	}
	
	//Metodos:
	
	//Metodos del volcado de datos (de array a archivo y de archivo a array)
	
	public void volcarAlArchivo() {
		String registro = "";
		try(BufferedWriter bf = new BufferedWriter(new FileWriter(GestorReserva.Ruta()))){
			
			for(Reserva r : reservas){
				registro = r.escribirFichero();
				bf.write(registro);
				bf.newLine();
			}
			
		} 
		
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}//Fin metodo volcarAlArchivo();
	
	//Metodo para volcar del archivo al array
	public void volcarAlArray() {
		try(BufferedReader bf = new BufferedReader(new FileReader(GestorReserva.Ruta()))){
			String registro = "";
			
			while(registro!=null) {
				registro = bf.readLine();
				if(registro!=null) {
					String[] datos = registro.split(";");
					
					//Datos comunes
					//Codigo
					String codigo = datos[0];
					//cliente
					String cliente = datos[1];
					//precio por noche
					float precioNoche = Float.parseFloat(datos[2]);
					//numero de noches
					int numNoches = Integer.parseInt(datos[3]);
					//Precio total
					float precioTotal = Float.parseFloat(datos[4]);
					
					//FechaEntrada:
					String fechaEntradaString = datos[5];
					LocalDate fechaEntrada = pasarFechaAString(fechaEntradaString);
					
					//fecha Salida
					String fechaSalidaString = datos[6];
					LocalDate fechaSalida = pasarFechaAString(fechaSalidaString);
					//Estado
					String estadoString = datos[7];
					ESTADO estado = ESTADO.valueOf(estadoString);
					
					if(datos[8].equals("Estandar")) {
						reservas.add(new Estandar(codigo,cliente,precioNoche,numNoches,precioTotal,
								fechaEntrada,fechaSalida,estado));
					}
					
					else if(datos[9].equals("Suite")) {
						boolean jacuzziPrivado = Boolean.parseBoolean(datos[8]);
						
						reservas.add(new Suite(codigo,cliente,precioNoche,numNoches,precioTotal,
								fechaEntrada,fechaSalida,estado,jacuzziPrivado));
					}
					else if(datos[9].equals("Corporativa")) {
						String cifEmpresa = datos[8];
						
						reservas.add(new Corporativa(codigo,cliente,precioNoche,numNoches,precioTotal,
								fechaEntrada,fechaSalida,estado,cifEmpresa));
					}
					else {
						reservas.add(new TodoIncluido(codigo,cliente,precioNoche,numNoches,precioTotal,
								fechaEntrada,fechaSalida,estado));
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
	
	//Metodo privado que pasa un LocalDate a un String
	private LocalDate pasarFechaAString(String fecha) {
		if(fecha.equals("null") || fecha == null) {
			return null;
		}
		String[] datos = fecha.split("-");
		
		int anho = Integer.parseInt(datos[0]);
		int mes = Integer.parseInt(datos[1]);
		int dia = Integer.parseInt(datos[2]);
		
		return LocalDate.of(anho, mes, dia);
		 
	}
	
	
	//Metodos menu principal
	
	//CASE 1
	
	//Metodo para añadir reservas por tipo
	public void añadirReserva(String tipo) {
		
		//Si le reserva es estandar:
		if(tipo.equals("A")) {
			String clienteEstandar = IO.readln("Introduzca el nombre del cliente: ");
			float precioNocheEstandar = Float.parseFloat(IO.readln("Introduzca el precio por noche: "));
			int numNochesEstandar = Integer.parseInt(IO.readln("Introduzca el numero de noches de hospedaje: "));
			
			System.out.println("Añadiendo reerva...");
			reservas.add(new Estandar(clienteEstandar,precioNocheEstandar,numNochesEstandar));
			System.out.println("Reserva añadida con exito!");
			volcarAlArchivo();
			
		}
		
		
		//Si le reserva es suite:
		else if(tipo.equals("B")) {
			String clienteEstandar = IO.readln("Introduzca el nombre del cliente: ");
			float precioNocheEstandar = Float.parseFloat(IO.readln("Introduzca el precio por noche: "));
			int numNochesEstandar = Integer.parseInt(IO.readln("Introduzca el numero de noches de hospedaje: "));
			
			boolean jacuzziPrivado;
			String tieneJacuzziPrivado = IO.readln("Indica si la suite tiene jacuzzi privado (si/no): ");
			
			if(tieneJacuzziPrivado.equalsIgnoreCase("si")) {
				jacuzziPrivado = true;
			}
			else {
				jacuzziPrivado = false;
			}
			
			
			
			System.out.println("Añadiendo reerva...");
			reservas.add(new Suite(clienteEstandar,precioNocheEstandar,numNochesEstandar,jacuzziPrivado));
			System.out.println("Reserva añadida con exito!");
			volcarAlArchivo();
		}
		
		//Si le reserva es corporativa:
		else if(tipo.equals("C")) {
			String clienteEstandar = IO.readln("Introduzca el nombre del cliente: ");
			float precioNocheEstandar = Float.parseFloat(IO.readln("Introduzca el precio por noche: "));
			int numNochesEstandar = Integer.parseInt(IO.readln("Introduzca el numero de noches de hospedaje: "));
			String cifEmpresa = IO.readln("Identifica el cif de la empresa: ");
			
			System.out.println("Añadiendo reerva...");
			reservas.add(new Corporativa(clienteEstandar,precioNocheEstandar,numNochesEstandar,cifEmpresa));
			System.out.println("Reserva añadida con exito!");
			volcarAlArchivo();
		}
		
		//Si le reserva es con todo incluido:
		else if(tipo.equals("D")) {
			String clienteEstandar = IO.readln("Introduzca el nombre del cliente: ");
			float precioNocheEstandar = Float.parseFloat(IO.readln("Introduzca el precio por noche: "));
			int numNochesEstandar = Integer.parseInt(IO.readln("Introduzca el numero de noches de hospedaje: "));
			
			System.out.println("Añadiendo reerva...");
			reservas.add(new TodoIncluido(clienteEstandar,precioNocheEstandar,numNochesEstandar));
			System.out.println("Reserva añadida con exito!");
			volcarAlArchivo();
		}
		
		
		else {
			System.out.println("Tipo de reserva no valida, intentelo de nuevo!");
		}
		
	}
	
	//CASE 2
	
	//este metodo pide un codigo e inicializa la fecha de inicio
	public void RealizarCheckIn(String codigo) {
		
		for(Reserva r : reservas) {
			if(r.getCodigo().equals(codigo)) {
				r.calcularPrecioFinal();
				System.out.println("Precio a abonar: "+r.getPrecioTotal()+"€");
				
				String confirmacion = IO.readln("Esta seguro de realizar la reserva con el codigo: "+r.getCodigo()+"? (si/no) :");
				
				if(confirmacion.equalsIgnoreCase("si")) {
					String pedirFecha = IO.readln("Desea establecer la fecha actual? (si/no): ");
					
					if(pedirFecha.equalsIgnoreCase("si")) {
						System.out.println("Estableciendo checkIn....");
						r.hacerCheckIn();
						System.out.println("CheckIn realizado con exito!");
						volcarAlArchivo();
					}
					else {
						int anyo = Integer.parseInt(IO.readln("Introduce el año de entrada: "));
						int mes = Integer.parseInt(IO.readln("Introduce el mes de entrada: "));
						int dia = Integer.parseInt(IO.readln("Introduce el dia de entrada: "));
						
						System.out.println("Estableciendo checkIn....");
						r.hacerCheckIn(dia, mes, anyo);
						System.out.println("CheckIn realizado con exito!");
						volcarAlArchivo();
					}
				}
				else {
					System.out.println("Cancelando checkIn...");
				}
				
				
			}
		}
		
	}
	//CASE 3
	
	//Metodo que busca reservas por tipo
	public void buscarReservaPorTipo(String tipo) {
		//si es estandar
		if(tipo.equalsIgnoreCase("A")) {
			for(Reserva r : reservas) {
				if(r instanceof Estandar) {
					r.calcularPrecioFinal();
					System.out.println(r);
				}
			}
		}
		
		//si es suite
		else if(tipo.equalsIgnoreCase("B")) {
			for(Reserva r : reservas) {
				if(r instanceof Suite) {
					r.calcularPrecioFinal();
					System.out.println(r);
				}
			}
		}
		
		
		//si es corporativa
		else if(tipo.equalsIgnoreCase("C")) {
			for(Reserva r : reservas) {
				if(r instanceof Corporativa) {
					r.calcularPrecioFinal();
					System.out.println(r);
				}
			}
		}
		
		//Si es todo incluido
		else if(tipo.equalsIgnoreCase("D")) {
			for(Reserva r : reservas) {
				if(r instanceof TodoIncluido) {
					r.calcularPrecioFinal();
					System.out.println(r);
				}
			}
		}
		
		
		
	}//fin buscarReservaPorTipo();
	

	//CASE 4
	
	public void mostrarReservasNoPresentadas() {
		for(Reserva r :  reservas) {
			if(r.getEstado().equals(ESTADO.NO_PRESENTADO)) {
				System.out.println(r);
			}
		}
	}
	
	//CASE 5
	
	public void mostrarIngresos() {
		float suma = 0;
		
		for(Reserva r : reservas) {
			if(r.getEstado().equals(ESTADO.ACTIVA)) {
				suma += r.getPrecioTotal();
			}
		}
		
		
		System.out.println("*************************************");
		System.out.println("El total recaudado es de: "+suma+"€");
		System.out.println("*************************************");
	}
	
	
	//CASE 6
	public void borrarReserva(String codigo) {
		
		Iterator<Reserva> it = reservas.iterator();
		
		while(it.hasNext()) {
			if(it.next().getCodigo().equals(codigo)) {
				it.remove();
			}
		}
				
		volcarAlArchivo();	
	}
	
	
	
}
