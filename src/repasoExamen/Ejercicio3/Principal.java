package repasoExamen.Ejercicio3;

import java.util.ArrayList;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//Array donde almaceno envios
		ArrayList<Envio> envios = new ArrayList<Envio>();
		
		//Creo un gestor de envios
		
		GestorEnvio gte = new GestorEnvio(envios);
		
		//Meto los datos del fichero en el array
		gte.volcarAlArray(envios);
		
		//MENU DE USUARIO
		 //boolean de control del menu
		boolean entrada = true;
		
		do {
			
			System.out.println("\n"+"*************** GESTOR DE ENVIOS ***************"+"\n");
			System.out.println("1.	Registrar nuevo envío");
			System.out.println("2.	Confirmar entrega de paquete");
			System.out.println("3.	Filtrar envíos por tipo");
			System.out.println("4.	Listar envíos retrasados");
			System.out.println("5.	Calcular facturación total entregada");
			System.out.println("6.	Eliminar envío");
			System.out.println("7.	Salir");
			
			String opcion = IO.readln("Introduzca una opcion (1-7): ");
			
			switch(opcion) {
			case "1":
				String tipoEnvioAñadir = "";
				boolean añadir = false;
				do {
					System.out.println("Introduzca el tipo de envioa registrar: ");
					
					System.out.println("A)Estandar		B)Urgente");
					System.out.println("C)Fragil		D)Internacional");
					
					tipoEnvioAñadir = IO.readln("Selecciones una opcion (A-D): ");
					tipoEnvioAñadir = tipoEnvioAñadir.toUpperCase();
					
					if(tipoEnvioAñadir.equals("A") || tipoEnvioAñadir.equals("B") || 
							tipoEnvioAñadir.equals("C")|| tipoEnvioAñadir.equals("D")) {
						
						gte.añadirEnvio(tipoEnvioAñadir);
						añadir = true;
					}
					else {
						System.out.println("Opcion no valida");
						String confirmacionAñadir = IO.readln("Desea volver al menu inicial? (si/no): ");
						
						if(confirmacionAñadir.equalsIgnoreCase("si") || confirmacionAñadir.equalsIgnoreCase("s")) {
							tipoEnvioAñadir = null;
						}
					}
				}
				while(tipoEnvioAñadir!=null && añadir == false);
				
				break;
			case "2":
				String tracking = IO.readln("Introduce el codigo de tu pedido: ");
				
				gte.ConfirmarEntrega(tracking);
				
				break;
			case "3":
				
				System.out.println("Introduzca el tipo de envio a buscar: ");
				
				System.out.println("A)Estandar		B)Urgente");
				System.out.println("C)Fragil		D)Internacional");
				
				String tipoEnvioBuscar = IO.readln("Selecciones una opcion (A-D): ");
				tipoEnvioBuscar = tipoEnvioBuscar.toUpperCase();
				
				gte.buscarPorTipo(tipoEnvioBuscar);
				
				break;
			case "4":
				gte.enviosRetrasados();
				break;
			case "5":
				gte.calcularFacturaciónTotal();
				break;
			case "6":
				
				String trackingEliminar = IO.readln("Introduce el Codigo de su envio a eliminar: ");
				
				if(gte.validarCodigo(trackingEliminar)) {
					System.out.println("Esta seguro de eliminar el siguiente tracking?");
					gte.buscarPorTracking(trackingEliminar);
					
					String confirmacionEliminar = IO.readln("(si/no): ");
						if(confirmacionEliminar.equalsIgnoreCase("si")) {
							System.out.println("Eliminando tracking con el codigo ("+trackingEliminar+")");
							gte.eliminarEnvio(trackingEliminar);
						}
						else {
							System.out.println("Cancelando eliminacion...");
							System.out.println("Volviendo al menu principal...");
						}
				}
				else {
					System.out.println("Volviendo al menu principal...");
				}
				
				
				
				break;
			case "7":
				System.out.println("Guardando envios...");
				gte.volcarAlFichero();
				System.out.println("Saliendo del gestor....");
				entrada = false;
				break;
			default:
				System.out.println("Opcion no valida");
				break;
			}
		}
		while(entrada);
		
		
		
	}

}
