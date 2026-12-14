package repasoExamen.Ejercicio4;

import java.util.*;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Creo un arrayList
		ArrayList<Matricula> matriculas = new ArrayList<Matricula>();
		
		//Creo un gestor de matriculas
		GestorMatricula gtm = new GestorMatricula(matriculas);
		
		//Llamo al metodo de volcar datos del fichero al array antes de inicar el menu
		gtm.volcarALArray(matriculas);
		
		//Booleana de control del menu do-while
		boolean entrada = true;
		
		do {
			System.out.println("\n"+"*************** GESTOR DE MATRICULAS ***************"+"\n");
			System.out.println("1.	Alta de nueva matrícula");
			System.out.println("2.	Registrar pago de matrícula");
			System.out.println("3.	Mostrar matrículas por modalidad");
			System.out.println("4.	Mostrar matrículas impagadas");
			System.out.println("5.	Calcular total recaudado");
			System.out.println("6.	Dar de baja / eliminar matrícula");
			System.out.println("7.	Salir");
			
			String opcion = IO.readln("Inserte una opcion (1-7): ");
			
			switch(opcion) {
			case "1":
				System.out.println("TIPOS DE MATRICULA DE ALTA: ");
				System.out.println("A) Ordinaria	B) Becada");
				System.out.println("C) Intensiva	D) Empresa");
				
				String tipoAñadir = IO.readln("Introduce un tipo de matricula (A-D): ");
				
				gtm.añadirMatricula(tipoAñadir);
				
				break;
				
				
				
			case "2":
				String codigoPagar = IO.readln("Introduzca el codigo de la matricla que desea pagar");
				
				gtm.buscarMatriculaByCodigo(codigoPagar);
				
				String confirmacionPagar = IO.readln("Esta seguro de que desea pagar esta matricula? (si/no): ");
				
				if(confirmacionPagar.equalsIgnoreCase("si")) {
					System.out.println("Abonando importe matricula....");
					gtm.pagarMatricula(codigoPagar);
					gtm.volcarAlFichero();
				}
				else {
					System.out.println("Cancelando abonado...");
					System.out.println("Volviendo al menu inicial...."+"\n");
				}
				
				break;
				
				
			case "3":
				System.out.println("TIPOS DE MATRICULA DE ALTA: ");
				System.out.println("A) Ordinaria	B) Becada");
				System.out.println("C) Intensiva	D) Empresa");
				
				String tipoBuscar = IO.readln("Introduce un tipo de matricula (A-D)");
				
				gtm.buscarMatriculaByTipo(tipoBuscar);
				
				break;
				
				
			case "4":
				gtm.mostrarImpagadas();
				break;
				
				
			case "5":
				gtm.calcularRecaudado();
				break;
				
				
			case "6":
				String codigoEliminar = IO.readln("Introduzca el codigo de la matricla que desea eliminar");
				gtm.buscarMatriculaByCodigo(codigoEliminar);
				
				String confirmacionEliminar = IO.readln("Esta seguro de que desea eliminar esta matricula? (si/no): ");
				
				if(confirmacionEliminar.equalsIgnoreCase("si")) {
					System.out.println("Eliminando matricula....");
					gtm.eliminarMatricula(codigoEliminar);
					gtm.volcarAlFichero();
				}
				else {
					System.out.println("Cancelando borrado...");
					System.out.println("Volviendo al menu inicial....");
				}
				
				break;
				
				
			case "7":
				System.out.println("Guardando matriculas...");
				gtm.volcarAlFichero();
				System.out.println("Saliendo...");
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
