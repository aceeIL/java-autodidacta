package repasoExamen.Ejercicio3;

import java.io.*;
import java.time.LocalDate;
import java.util.*;



public class GestorEnvio {

	//Atributo
	private ArrayList<Envio> envios;



	//Constructor
	public GestorEnvio(ArrayList<Envio> envios) {
		this.envios = envios;
	}

	//RECURSOS DE ACCESO AL ARCHIVO	

	private String ruta() {
		String ruta = System.getProperty("user.dir") +"/src/repasoExamen/Ejercicio3/envios.txt";

		return ruta;
	}

	//METODOS DE VOLCADO

	//Metodo de volcado del fichero al array

	public void volcarAlArray(ArrayList<Envio> envios) {
		try(BufferedReader bf = new BufferedReader(new FileReader(ruta()))){
			
			String registro = "";
			
			while(registro !=null) {
				registro = bf.readLine();
				if(registro!=null){
					
					String[] datos = registro.split("#");
					
					//Datos comunes
					
					String tracking = datos[0];
					String destinatario = datos[1];
					double pesoKg = Double.parseDouble(datos[2]);
					double tarifaBase = Double.parseDouble(datos[3]);
					double precioFinal = Double.parseDouble(datos[4]);
					boolean contrareembolso = Boolean.parseBoolean(datos[5]);
					double importeContrareembolso = Double.parseDouble(datos[6]);
					LocalDate fechaEnvio = LocalDate.parse(datos[7]);
					LocalDate fechaLimiteEntrega = LocalDate.parse(datos[8]); 
					
					LocalDate fechaEntregaReal = null;
					
					if(datos[9].equals("null") || datos[9]==null) {
						fechaEntregaReal = null;
					}
					else {
						fechaEntregaReal = LocalDate.parse(datos[9]);
					}
					
					
					EstadoEnvio estado = EstadoEnvio.valueOf(datos[10]);
					
					if(datos[11].equalsIgnoreCase("Estandar")) {
						envios.add(new Estandar(tracking,destinatario,pesoKg,tarifaBase,precioFinal,contrareembolso,
								importeContrareembolso,fechaEnvio,fechaLimiteEntrega,fechaEntregaReal,
								estado));
					}
					else if(datos[11].equalsIgnoreCase("Urgente")) {
						envios.add(new Urgente(tracking,destinatario,pesoKg,tarifaBase,precioFinal,contrareembolso,
								importeContrareembolso,fechaEnvio,fechaLimiteEntrega,fechaEntregaReal,
								estado));
					}
					else if(datos[12].equalsIgnoreCase("Fragil")) {
						String descricion = datos[11];
						envios.add(new Fragil(tracking,destinatario,pesoKg,tarifaBase,precioFinal,contrareembolso,
								importeContrareembolso,fechaEnvio,fechaLimiteEntrega,fechaEntregaReal,
								estado,descricion));
					}
					else if(datos[12].equalsIgnoreCase("Internacional")) {
						String pais = datos[11];
						envios.add(new Internacional(tracking,destinatario,pesoKg,tarifaBase,precioFinal,contrareembolso,
								importeContrareembolso,fechaEnvio,fechaLimiteEntrega,fechaEntregaReal,
								estado,pais));
						
					}
					
				}//cierre primer if 
				
			}//cierre shile
			
		}//cierre de try
		
		catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	//Metodo de volcado del array al fichero
	public void volcarAlFichero() {
		try(BufferedWriter bf = new BufferedWriter(new FileWriter(ruta()))){

			String registro = "";
			for(Envio e : envios) {
				if(e!=null) {
					registro = e.generarLineaFichero();
					bf.write(registro);
					bf.newLine();

				}
			}
		} 

		catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}

	//METODOS DEL MENU DE USUARIO

	//CASE 1
	//metodo que añade envios con interacion con el usuario
	public void añadirEnvio(String tipo) {
		if(tipo.equals("A")) {
			String destinatarioEstandar = IO.readln("Introduce el destinatario: ");
			double pesoKgEstandar = Double.parseDouble(IO.readln("Introduce el peso en Kg: "));
			double tarifaBaseEstandar = Double.parseDouble(IO.readln("Introduce la tarifa base: "));



			boolean contrareembolsoEstandar = false;

			String contrareembolsoEstandarString = IO.readln("contrareembolso? (si/no): ");

			if(contrareembolsoEstandarString.equalsIgnoreCase("si") || contrareembolsoEstandarString.equalsIgnoreCase("s")) {
				contrareembolsoEstandar = true;
			}

			envios.add(new Estandar(destinatarioEstandar,pesoKgEstandar,tarifaBaseEstandar,contrareembolsoEstandar));
			volcarAlFichero();
		}
		else if(tipo.equals("B")) {
			String destinatarioUrgente = IO.readln("Introduce el destinatario: ");
			double pesoKgUrgente = Double.parseDouble(IO.readln("Introduce el peso en Kg: "));
			double tarifaBaseUrgente = Double.parseDouble(IO.readln("Introduce la tarifa base: "));



			boolean contrareembolsoUrgente = false;

			String contrareembolsoUrgenteString = IO.readln("contrareembolso? (si/no): ");

			if(contrareembolsoUrgenteString.equalsIgnoreCase("si") || contrareembolsoUrgenteString.equalsIgnoreCase("s")) {
				contrareembolsoUrgente = true;
			}

			envios.add(new Urgente(destinatarioUrgente,pesoKgUrgente,tarifaBaseUrgente,contrareembolsoUrgente));
			volcarAlFichero();
		}
		else if(tipo.equals("C")) {
			String destinatarioUrgente = IO.readln("Introduce el destinatario: ");
			double pesoKgUrgente = Double.parseDouble(IO.readln("Introduce el peso en Kg: "));
			double tarifaBaseUrgente = Double.parseDouble(IO.readln("Introduce la tarifa base: "));



			boolean contrareembolsoUrgente = false;

			String contrareembolsoUrgenteString = IO.readln("contrareembolso? (si/no): ");

			if(contrareembolsoUrgenteString.equalsIgnoreCase("si") || contrareembolsoUrgenteString.equalsIgnoreCase("s")) {
				contrareembolsoUrgente = true;
			}
			String descripcionContenido = IO.readln("Descripcion del contenido: ");

			envios.add(new Fragil(destinatarioUrgente,pesoKgUrgente,tarifaBaseUrgente,contrareembolsoUrgente,descripcionContenido));
			volcarAlFichero();
		}
		else if(tipo.equals("D")) {
			String destinatarioUrgente = IO.readln("Introduce el destinatario: ");
			double pesoKgUrgente = Double.parseDouble(IO.readln("Introduce el peso en Kg: "));
			double tarifaBaseUrgente = Double.parseDouble(IO.readln("Introduce la tarifa base: "));



			boolean contrareembolsoUrgente = false;

			String contrareembolsoUrgenteString = IO.readln("contrareembolso? (si/no): ");

			if(contrareembolsoUrgenteString.equalsIgnoreCase("si") || contrareembolsoUrgenteString.equalsIgnoreCase("s")) {
				contrareembolsoUrgente = true;
			}
			String paisDestino = IO.readln("Pais de destino: ");

			envios.add(new Internacional(destinatarioUrgente,pesoKgUrgente,tarifaBaseUrgente,contrareembolsoUrgente,paisDestino));
			volcarAlFichero();
		}	
	}







	//CASE 2
	//metodo que confirma envios por codigo
	public void ConfirmarEntrega(String tracking) {

		for(Envio e : envios) {
			if(e.getTracking().equals(tracking)) {
				e.calcularPrecioFinal();
				System.out.println("El importe a cobrar: "+e.getPrecioFinal()+"€");

				String contrarreembolso = IO.readln("Este import es a contrarreembolso? (si/no): ");


				String añadirFecha = IO.readln("Desea añadir la fecha de hoy de reembolso? (si/no): ");


				if(añadirFecha.equalsIgnoreCase("si")) {
					e.registrarEntrega();
					volcarAlFichero();
				}


				else {
					int anho = Integer.parseInt(IO.readln("Introduce el año: "));
					int mes = Integer.parseInt(IO.readln("Introduce el mes: "));
					int dia = Integer.parseInt(IO.readln("Introduce el dia: "));
					e.registrarEntrega(dia,mes,anho);
					volcarAlFichero();
				}
			}//Fin primer if
		}//fin for
	}//metodo











//CASE 3
//metodo que muestra los envios por tipo introducido por el usuario
public void buscarPorTipo(String tipo) {
	if(tipo.equals("A")) {
		for(Envio e : envios) {
			if(e instanceof Estandar){
				System.out.println(e);
			}
		}
	}
	else if(tipo.equals("B")) {
		for(Envio e : envios) {
			if(e instanceof Urgente){
				System.out.println(e);
			}
		}
	}
	else if(tipo.equals("C")) {
		for(Envio e : envios) {
			if(e instanceof Fragil){
				System.out.println(e);
			}
		}
	}
	else if(tipo.equals("D")) {
		for(Envio e : envios) {
			if(e instanceof Internacional){
				System.out.println(e);
			}
		}
	}	

}

//CASE 4
//metodo que muestra los envios retrasados
public void enviosRetrasados() {
	for(Envio e : envios) {
		e.diasRestantesEntrega();
		if(e.getEstado().equals(EstadoEnvio.RETRASADO)) {
			System.out.println(e);
		}
	}
	volcarAlFichero();
}



//CASE 5
//Metodo que calcula los envios entregados
public void calcularFacturaciónTotal() {
	double suma = 0;

	for(Envio e : envios) {
		if(e.getEstado().equals(EstadoEnvio.ENTREGADO)) {
			suma += e.getPrecioFinal();
		}
	}

	if(suma == 0) {
		System.out.println("Aun no se ha facturado ningun envio");
	}
	else {

		System.out.println("**************************************");
		System.out.println("La facturacion total es de "+suma+"€");
		System.out.println("**************************************");
	}

}



//CASE 6
public void eliminarEnvio(String tracking) {
	Iterator<Envio> it = envios.iterator();

	while(it.hasNext()) {
		if(it.next().getTracking().equals(tracking)) {
			it.remove();
			volcarAlFichero();
			break;
		}
	}
}
public void buscarPorTracking(String tracking) {
	for(Envio e : envios) {
		if(e.getTracking().equals(tracking)) {
			System.out.println(e);
			break;
		}
	}
}
public boolean validarCodigo(String tracking) {
	boolean encontrado = false;
	for(Envio e : envios) {
		if(e.getTracking().equals(tracking)) {
			encontrado = true;
			break;
		}
	}
	return encontrado;
}









}
