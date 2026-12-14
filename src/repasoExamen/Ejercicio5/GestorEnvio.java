package repasoExamen.Ejercicio5;

import java.util.*;
import java.io.*;
import java.time.LocalDate;

public class GestorEnvio {

	//atributos
	private ArrayList<Envio> envios;

	
	//contructor
	public GestorEnvio(ArrayList<Envio> envios) {
		this.envios = envios;
	}
	
	
	//METODOS DE VOLCADO DE DATOS
	
	//metodo privado de la ruta del archivo
	public String rutaFicheroEnvios() {
		String ruta = System.getProperty("user.dir")+"/src/repasoExamen/Ejercicio5/envios.txt";
		
		return ruta;
	}
	
	//metodo para volcar los datos del array al fichero
	public void volcarFichero() {
		try(BufferedWriter bf = new BufferedWriter(new FileWriter(rutaFicheroEnvios()))){
			
			String registro = "";
			
			for(Envio e : envios) {
				registro = e.formateadoFichero();
				
				bf.write(registro);
				bf.newLine();
			}
		} 
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	//metodo para volcar los datos del fichero al array
	public void volcarArray() {
		try(BufferedReader bf = new BufferedReader(new FileReader(rutaFicheroEnvios()))){
			
			String registro = "";
			
			while(registro!=null) {
				registro = bf.readLine();
				
				if(registro!=null) {
					
					String[] datos = registro.split(";");
					
					//Orden: "IDENTIFICADOR";codigo;destinatario;pesoKg;precioBaseKg;importeFinal;fechaEnvio;
					//fechaEntrega;fechaLimiteEntrega;estado
					
					if(datos[0].equals("Estandar")) {
						
						String codigo = datos[1];
						String destinatario = datos[2];
						float pesoKg =Float.parseFloat(datos[3]);
						float precioBaseKg =Float.parseFloat(datos[4]);
						float importeFinal =Float.parseFloat(datos[5]);
						LocalDate fechaEnvio = LocalDate.parse(datos[6]);
						
						LocalDate fechaEntrega;
						if(datos[7]==null || datos[7].equals("null")) {
							fechaEntrega = null;
						}
						else {
							fechaEntrega = LocalDate.parse(datos[7]);
						}
						
						LocalDate fechaLimiteEntrega = LocalDate.parse(datos[8]);
						
						ESTADO estado = ESTADO.valueOf(datos[9]);
						
						envios.add(new Estandar(codigo,destinatario,pesoKg,
								precioBaseKg,importeFinal,fechaEnvio,fechaEntrega,
								fechaLimiteEntrega,estado));
						
					}
					
					
					else if(datos[0].equals("Urgente")) {
						
						String codigo = datos[1];
						String destinatario = datos[2];
						float pesoKg =Float.parseFloat(datos[3]);
						float precioBaseKg =Float.parseFloat(datos[4]);
						float importeFinal =Float.parseFloat(datos[5]);
						LocalDate fechaEnvio = LocalDate.parse(datos[6]);
						
						LocalDate fechaEntrega;
						if(datos[7]==null || datos[7].equals("null")) {
							fechaEntrega = null;
						}
						else {
							fechaEntrega = LocalDate.parse(datos[7]);
						}
						
						LocalDate fechaLimiteEntrega = LocalDate.parse(datos[8]);
						
						ESTADO estado = ESTADO.valueOf(datos[9]);
						
						envios.add(new Urgente(codigo,destinatario,pesoKg,
								precioBaseKg,importeFinal,fechaEnvio,fechaEntrega,
								fechaLimiteEntrega,estado));
						
						
					}
					
					else if(datos[0].equals("Fragil")) {
						
						String codigo = datos[1];
						String destinatario = datos[2];
						float pesoKg =Float.parseFloat(datos[3]);
						float precioBaseKg =Float.parseFloat(datos[4]);
						float importeFinal =Float.parseFloat(datos[5]);
						LocalDate fechaEnvio = LocalDate.parse(datos[6]);
						
						LocalDate fechaEntrega;
						if(datos[7]==null || datos[7].equals("null")) {
							fechaEntrega = null;
						}
						else {
							fechaEntrega = LocalDate.parse(datos[7]);
						}
						
						LocalDate fechaLimiteEntrega = LocalDate.parse(datos[8]);
						
						ESTADO estado = ESTADO.valueOf(datos[9]);
						
						float embalajeEspecial = Float.parseFloat(datos[10]);
						
						envios.add(new Fragil(codigo,destinatario,pesoKg,
								precioBaseKg,importeFinal,fechaEnvio,fechaEntrega,
								fechaLimiteEntrega,estado,embalajeEspecial));
						
					}
					
					else if(datos[0].equals("Internacional")) {
						String codigo = datos[1];
						String destinatario = datos[2];
						float pesoKg =Float.parseFloat(datos[3]);
						float precioBaseKg =Float.parseFloat(datos[4]);
						float importeFinal =Float.parseFloat(datos[5]);
						LocalDate fechaEnvio = LocalDate.parse(datos[6]);
						
						LocalDate fechaEntrega;
						if(datos[7]==null || datos[7].equals("null")) {
							fechaEntrega = null;
						}
						else {
							fechaEntrega = LocalDate.parse(datos[7]);
						}
						
						LocalDate fechaLimiteEntrega = LocalDate.parse(datos[8]);
						
						ESTADO estado = ESTADO.valueOf(datos[9]);
						
						String paisDestino = datos[10];
						
						envios.add(new Internacional(codigo,destinatario,pesoKg,
								precioBaseKg,importeFinal,fechaEnvio,fechaEntrega,
								fechaLimiteEntrega,estado,paisDestino));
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
	
	
	
	
	//METODOS DEL MENU PRINCIPAL
	
	//CASE 1
	public void añadirEnvio(String tipo) {
		if(tipo.equalsIgnoreCase("A")) {
				String destinatario = IO.readln("Introduce un destinatario: ");
				float pesoKg = Float.parseFloat(IO.readln("Introduce un peso: "));
				float tarifaBase = Float.parseFloat(IO.readln("Introduce la tarifa base: "));
				
				envios.add(new Estandar(destinatario,pesoKg,tarifaBase));
				volcarFichero();
		}
			
		else if(tipo.equalsIgnoreCase("B")) {
			String destinatario = IO.readln("Introduce un destinatario: ");
			float pesoKg = Float.parseFloat(IO.readln("Introduce un peso: "));
			float tarifaBase = Float.parseFloat(IO.readln("Introduce la tarifa base: "));
			
			envios.add(new Urgente(destinatario,pesoKg,tarifaBase));
			volcarFichero();
		}

			
		else if(tipo.equalsIgnoreCase("C")) {
			String destinatario = IO.readln("Introduce un destinatario: ");
			float pesoKg = Float.parseFloat(IO.readln("Introduce un peso: "));
			float tarifaBase = Float.parseFloat(IO.readln("Introduce la tarifa base: "));
			float embalajeEspecial = Float.parseFloat(IO.readln("Precio de embalaje especial: "));
			
			
			envios.add(new Fragil(destinatario,pesoKg,tarifaBase,embalajeEspecial));
			volcarFichero();
		}
			
		else if(tipo.equalsIgnoreCase("D")) {
			String destinatario = IO.readln("Introduce un destinatario: ");
			float pesoKg = Float.parseFloat(IO.readln("Introduce un peso: "));
			float tarifaBase = Float.parseFloat(IO.readln("Introduce la tarifa base: "));
			String paisDestino = IO.readln("Pais de destino: ");
			
			
			envios.add(new Internacional(destinatario,pesoKg,tarifaBase,paisDestino));
			volcarFichero();
		}
		
	}
	//CASE 2
	public void abonarByCodigo(String codigo) {
		for(Envio e : envios) {
			if(e.getCodigo().equals(codigo)) {
				e.diasRestantesLimite();
				
				System.out.println("Esta seguro de abonar "+e.getImporteFinal()+"€ ?");
				String confirmarAbonado = IO.readln("Introduce una opcion (si/no): ");
				
				if(confirmarAbonado.equalsIgnoreCase("si")) {
					
					String confirmarFecha = IO.readln("Desea insertar la fecha actual? (si/no):  ");
					
					if(confirmarFecha.equalsIgnoreCase("si")) {
						e.registrarEntrega();
					}
					else {
						int anio = Integer.parseInt(IO.readln("Introduce el año de abonado: "));
						int mes = Integer.parseInt(IO.readln("Introduce el mes de abonado: "));
						int dia = Integer.parseInt(IO.readln("Introduce el dia de abonado: "));
						
						e.registrarEntrega(dia, mes, anio);
					}
					
				}
				else {
					System.out.println("Cancelando abonado...");
				}
			}
		}
	}
	//CASE 3
	public void MostrarPortipo(String tipo) {
		for(Envio e : envios) {
			if(tipo.equalsIgnoreCase("A")) {
				if(e instanceof Estandar) {
					System.out.println(e);
				}
			}//fin case a
			
			else if(tipo.equalsIgnoreCase("B")) {
				if(e instanceof Urgente) {
					System.out.println(e);
				}
			}//fin case b
			
			else if(tipo.equalsIgnoreCase("C")) {
				if(e instanceof Fragil) {
					System.out.println(e);
				}
			}//fin case c
			
			else if(tipo.equalsIgnoreCase("D")) {
				if(e instanceof Internacional) {
					System.out.println(e);
				}
			}//fin case d
		}
	}
	//CASE 4
	public void MostrarRetrasados() {
		for(Envio e : envios) {
			if(e!=null) {
				if(e.getEstado().equals(ESTADO.RETRASADO)) {
					System.out.println(e);
					
				}
			}
		}
	}
	//CASE 5
	public void facturado() {
		float suma = 0;
		
		for(Envio e : envios) {
			if(e.getEstado().equals(ESTADO.ENTREGADO)) {
				suma += e.getImporteFinal();
			}
		}
		
		System.out.println("***************************");
		System.out.println("Importe facturado: "+suma+"€");
		System.out.println("***************************");
	}

}
