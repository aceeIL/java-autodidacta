package repasoExamen.Ejercicio5;

import java.util.ArrayList;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Creo un ArrayList para guardar envios
		ArrayList<Envio> envios = new ArrayList<Envio>();
	
		
		//Creo un gestor de envios
		GestorEnvio gte = new GestorEnvio(envios);
		
		//vuelco los datos del fichero al array
		gte.volcarArray();
		
		
		//MENU PRINCIPAL
		
		//variable de control de do-while del menu
		boolean entrada = true;
		
		do {
			System.out.println("************* GESTOR DE ENVIOS *************");
			System.out.println("1.	Registrar nuevo envío");
			System.out.println("2.	Registrar entrega de envío");
			System.out.println("3.	Listar envíos por tipo");
			System.out.println("4.	Mostrar envíos retrasados");
			System.out.println("5.	Calcular facturación de envíos entregados");
			System.out.println("6.	Salir");
			
			String opcion = IO.readln("Introduce una opcion (1-7): ");
			
			switch(opcion) {
			case "1":
				System.out.println("INTRODUCE UN TIPO:");
				
				System.out.println("A)Estandar 	B)Urgente");
				System.out.println("C)Fragil 	D)Internacional");
				
				String tipoAñadir = IO.readln("Introduce una opcion (A-D): ");
				
				gte.añadirEnvio(tipoAñadir);
				
				break;
				
			case "2":
				String codigo = IO.readln("Introduce el codigo del envio a abonar: ");
				
				gte.abonarByCodigo(codigo);
				gte.volcarFichero();
				
				break;
				
			case "3":
				System.out.println("INTRODUCE UN TIPO:");
				
				System.out.println("A)Estandar 	B)Urgente");
				System.out.println("C)Fragil 	D)Internacional");
				
				String tipoBuscar = IO.readln("Introduce una opcion (A-D): ");
				
				gte.MostrarPortipo(tipoBuscar);
				break;
				
			case "4":
				gte.MostrarRetrasados();
				break;
				
			case "5":
				gte.facturado();
				break;
				
			case "6":
				System.out.println("Guardando datos...");
				gte.volcarFichero();
				System.out.println("Saliendo...");
				entrada = false;
				break;
				
			default:
				System.out.println("\nOpcion no valida. Introduce una opcion de la (A-D)\n");
				break;
			}
		}
		while(entrada);
		
	}

}
