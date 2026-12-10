package repasoExamen.Ejercicio2;

import java.util.*;

public class Principal {

	public static void main(String[] args) {
	
		//Hago un array list para meter las reservas y crear un gestor de reservas
		ArrayList<Reserva> reservas = new ArrayList<Reserva>();
		
		//Creo un gestor de reservas
		GestorReserva gr = new GestorReserva(reservas);
		
		//Uso el metodo para recoger los datos del fichero
		gr.volcarAlArray();
		
		//Boolean para controlar el do while
		boolean entrada = true;
		
		do {
			System.out.println("************** GESTOR DE RESERVAS **************");
			System.out.println("1.	Registrar nueva reserva");
			System.out.println("2.	Realizar Check-In");
			System.out.println("3.	Listar reservas por tipo");
			System.out.println("4.	Mostrar reservas No Presentadas");
			System.out.println("5.	Calcular ingresos confirmados");
			System.out.println("6.	Eliminar reserva");
			System.out.println("7.	Salir");
			
			int opcion = Integer.parseInt(IO.readln("Introduzca una opcion (1-7): "));
			
			switch(opcion) {
			case 1:
				
				System.out.println("Introduzca una de las opciones: ");
				System.out.println("A) Estandar		B) Suite");
				System.out.println("C) Corporativa		D) Todo Incluido");
				
				String tipoReservaAñadir =IO.readln("Introduzca la reserva (A-D): ");
				
				tipoReservaAñadir = tipoReservaAñadir.toUpperCase();
				
				gr.añadirReserva(tipoReservaAñadir);
				
				break;
			case 2:
				String codigoCheckIn = IO.readln("Introduce el codigo de la reserva: ");
				
				gr.RealizarCheckIn(codigoCheckIn);
				
				break;
			case 3:
				System.out.println("Introduzca una de las opciones: ");
				System.out.println("A) Estandar		B) Suite");
				System.out.println("C) Corporativa		D) Todo Incluido");
				
				String tipoReservaBuscar =IO.readln("Introduzca la reserva (A-D): ");
				tipoReservaBuscar  = tipoReservaBuscar.toUpperCase();
				
				gr.buscarReservaPorTipo(tipoReservaBuscar);
				break;
			case 4:
				gr.mostrarReservasNoPresentadas();
				break;
			case 5:
				gr.mostrarIngresos();
				break;
			case 6:
				String codigoBorrar = IO.readln("Introduce el codigo de la reserva a borrar: ");
				
				System.out.println("Borrando reserva...");
				gr.borrarReserva(codigoBorrar);
				System.out.println("Reserva eliminada con exito");
				
				
				break;
			case 7:
				System.out.println("Saliendo del gestor de reservas....");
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
