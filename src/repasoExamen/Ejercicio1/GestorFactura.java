package repasoExamen.Ejercicio1;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.io.*;

public class GestorFactura {

	//ATRIBUTOS
	private ArrayList<Factura> facturas;

	//CONSTRUCTOR
	public GestorFactura(ArrayList<Factura> facturas) {
		this.facturas = facturas;
	}

	
	//METODOS PARA VOLCAR AL FICHERO Y VOLCAR AL ARRAY
	
	private LocalDate pasarALocalDate(String fecha) {
		if(fecha.equals("null")) {
			return null;
		}
	    int posGuion = fecha.indexOf("-");
	    int posGuion2 = fecha.indexOf("-", posGuion + 1);
	    
	    int anho = Integer.parseInt(fecha.substring(0, posGuion));
	    int mes = Integer.parseInt(fecha.substring(posGuion + 1, posGuion2));
	    int dia = Integer.parseInt(fecha.substring(posGuion2 + 1));
	    
	    return LocalDate.of(anho, mes, dia);
	}

	
	//Este metodo lee el fichero y mete los datos de las facturas en el array
	public void volcarArray(ArrayList<Factura> facturas) {
		try(BufferedReader bfLector = new BufferedReader(new FileReader(Recursos.rutaFichero()))){
			String registro = "";
			
			while(registro!=null) {
				registro = bfLector.readLine();
				
				if(registro!=null) {
					String[] datos = registro.split(";");
					
					//Orden regular de datos:
					//ID;CONCEPTO;BASE;PRECIOFINAL;FECHAEMISION;FECHAPAGO;
					//FECHAVENCIMIENTO;ESTADO
					
					String id = datos[0];
					String concepto = datos[1];
					
					String baseString = datos[2];
					float base = Float.parseFloat(baseString);
					
					String precioFinalString = datos[3];
					float precioFinal = Float.parseFloat(precioFinalString);
				
					String fechaEmisionString = datos[4];
					LocalDate fechaEmision = pasarALocalDate(fechaEmisionString);
					
					
					String fechaPagoString = datos[5];
					LocalDate fechaPago = pasarALocalDate(fechaPagoString);
					
					String fechaVencimientoString = datos[6];
					LocalDate fechaVencimiento = pasarALocalDate(fechaVencimientoString);
					
					
					String estadoString = datos[7];
					
					ESTADO estado = ESTADO.valueOf(estadoString);
				
					if(datos[datos.length-1].equals("Servicios")) {
						float IRPF = Float.parseFloat(datos[8]);
						
						facturas.add(new Servicios(id,concepto,base,precioFinal,fechaEmision,
								fechaPago,fechaVencimiento,estado,IRPF));
					}
					
					else if(datos[datos.length-1].equals("Exportacion")) {
						String pais = datos[8];
						
						facturas.add(new Exportacion(id,concepto,base,precioFinal,fechaEmision,
								fechaPago,fechaVencimiento,estado,pais));
					}
					else if(datos[datos.length-1].equals("Intracomunitaria")) {
						float IVA = Float.parseFloat(datos[8]);
						facturas.add(new Intracomunitaria(id,concepto,base,precioFinal,fechaEmision,
								fechaPago,fechaVencimiento,estado,IVA));
					}
					else {
						facturas.add(new Nacional(id,concepto,base,precioFinal,fechaEmision,
								fechaPago,fechaVencimiento,estado));
						}
					}//fin de if(registro!=null)
				}
			}//fin try
		catch(FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} 
		
		catch(IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		}
	
	
	//Este metodo recorre el array y mete los datos en el fichero
	public void volcarDatosFichero() {
		try(BufferedWriter bfEscritor = new BufferedWriter(new FileWriter(Recursos.rutaFichero()))){
			
			String registro = "";
			
			for(Factura f :facturas) {
				registro = f.volcarFichero();
				bfEscritor.write(registro);
				bfEscritor.newLine();
			}
			
		} 
		
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	//METODOS PARA LA CLASE PRINCIPAL
	
	
	//CASE 1

	//Este metodo añade una factura segun el tipo que se le pase
	public void añadirFacturaPorTipo(String tipo) {
		if(tipo.equals("A")) {
			System.out.println("Ha elegido una factura NACIONAL"+"\n");

			String confirmacion1 = IO.readln("Esta seguro de que desea añadir una factura NACIONAL? (si/no): ");
			confirmacion1 = confirmacion1.toLowerCase().trim();

			if(confirmacion1.equals("si")) {
				String concepto1 = IO.readln("Introduzca el concepto de la factura: ");
				float base1 =Float.parseFloat(IO.readln("Introduzca el precio base de la factura: "));

				facturas.add(new Nacional(concepto1,base1));
				System.out.println("Factura añadida correctamente!");
				volcarDatosFichero();
			}
			else {
				System.out.println("Cancelando...");
			}
		}
		else if(tipo.equals("B")) {

			System.out.println("Ha elegido una factura de EXPORTACION"+"\n");

			String confirmacion2 = IO.readln("Esta seguro de que desea añadir una factura de EXPORTACION? (si/no): ");
			confirmacion2 = confirmacion2.toLowerCase().trim();

			if(confirmacion2.equals("si")) {
				String concepto2 = IO.readln("Introduzca el concepto de la factura: ");
				float base2 =Float.parseFloat(IO.readln("Introduzca el precio base de la factura: "));
				String pais = IO.readln("Pais de exportacion: ");

				facturas.add(new Exportacion(concepto2,base2,pais));
				System.out.println("Factura añadida correctamente!");
				volcarDatosFichero();
			}
			else {
				System.out.println("Cancelando...");
			}
		}
		else if(tipo.equals("C")) {
			System.out.println("Ha elegido una factura de SERVICIOS"+"\n");

			String confirmacion3 = IO.readln("Esta seguro de que desea añadir una factura de EXPORTACION? (si/no): ");
			confirmacion3 = confirmacion3.toLowerCase().trim();

			if(confirmacion3.equals("si")) {
				String concepto3 = IO.readln("Introduzca el concepto de la factura: ");
				float base3 =Float.parseFloat(IO.readln("Introduzca el precio base de la factura: "));	

				facturas.add(new Servicios(concepto3,base3));
				System.out.println("Factura añadida correctamente!");
				volcarDatosFichero();
			}
			else {
				System.out.println("Cancelando...");
			}
		}
		else if(tipo.equals("D")) {
			System.out.println("Ha elegido una factura de INTRACOMUNITARIA"+"\n");

			String confirmacion4 = IO.readln("Esta seguro de que desea añadir una factura de EXPORTACION? (si/no): ");
			confirmacion4  =confirmacion4.toLowerCase().trim();

			if(confirmacion4.equals("si")) {
				String concepto4 = IO.readln("Introduzca el concepto de la factura: ");
				float base4 =Float.parseFloat(IO.readln("Introduzca el precio base de la factura: "));

				facturas.add(new Intracomunitaria(concepto4,base4));
				System.out.println("Factura añadida correctamente!");
				volcarDatosFichero();
			}
			else {
				System.out.println("Cancelando...");
			}
		}

	}

	
	
	
	
	//CASE 2
	

	//Este metodo busca facturas por codigo
	public boolean existeFactura(String codigo) {

		for(Factura f : facturas) {
			if(f.getId().equals(codigo)) {
				f.calcularPrecioFinal();
				return true;
			}
		}
		return false;
	}

	//Este metodo busca facturas por codigo y devuelve la factura
	public Factura buscarFactura(String codigo) {

		for(Factura f : facturas) {
			if(f.getId().equals(codigo)) {
				f.calcularPrecioFinal();
				return f;
			}
		}
		return null;
	}
	
	
	
	//CASE 3
	
	//este metodo enseña facturas segun su tipo de factura
	public void mostrarFacturaPorTipo(String tipo) {
		if(tipo.equals("A")) {
			for(Factura f : facturas) {
				if(f instanceof Nacional) {
					System.out.println(f);
				}
			}
		}
		if(tipo.equals("B")) {
			
			for(Factura f : facturas) {
				if(f instanceof Exportacion) {
					System.out.println(f);
				}
			}
		}
		if(tipo.equals("C")) {
			for(Factura f : facturas) {
				if(f instanceof Servicios) {
					System.out.println(f);
				}
			}
		}
		if(tipo.equals("D")) {
			for(Factura f : facturas) {
				if(f instanceof Intracomunitaria) {
					System.out.println(f);
				}
			}
		}
	}
	
	
	
	
	//CASE 4
	
	//Este metodo busca y muestra facturas vencidad
	public void mostrarVencidas() {
		
		
		
		for(Factura f : facturas) {
			if(!f.getEstado().equals(ESTADO.PAGADA)) {
				if(LocalDate.now().isAfter(f.getFechaVencimiento())) {
					f.setEstado(ESTADO.VENCIDA);
					volcarDatosFichero();
					System.out.println(f);
				}
			}
		}
	}
	
	
	
	//CASE 5
	
	//este metodo suma cada precio final de las facturas pagada y muestra el total
	public void calcularRecaudado() {
		//variable para encontrar el total
		float suma = 0;
		
		for(Factura f : facturas) {
			if(f.getEstado().equals(ESTADO.PAGADA)) {
				suma += f.getPrecioFinal();
			}
		}
		
		
		System.out.println("====================================");
		System.out.println("El total recaudado es de: "+suma+"€");
		System.out.println("====================================");
	}
	
	
	
	
	


}
