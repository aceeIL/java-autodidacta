package repasoExamen.Ejercicio1;

import java.util.*;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Hago un ArrayList de facturas
		
		ArrayList<Factura> facturas = new ArrayList<Factura>();
		
		//Creo un gestor
		
		GestorFactura gf = new GestorFactura(facturas);
		
		//Llamo a volcarArray para meter lo del fichero al array
		gf.volcarArray(facturas);
		
		//variable de entrada al do-while
		boolean entradaDoWhile = true;
		
		do {
			//MENU DE USUARIO
			System.out.println("********* GESTOR DE FACTURAS *********");
			System.out.println("1.	Ingresar una factura nueva");
			System.out.println("2.	Pagar factura");
			System.out.println("3.	Mostrar Facturas por Tipo");
			System.out.println("4.	Mostrar Facturas Vencidas");
			System.out.println("5.	Calcular el total recaudado");
			System.out.println("6.	Salir");
			
			int opcion = Integer.parseInt(IO.readln("Introduzca una opcion (1-6): "));
			
			switch(opcion) {
			case 1:
				String tipoFactura = "";
				boolean salidaRapida = false;
				
				while(!"A".equals(tipoFactura) && !"B".equals(tipoFactura) &&
						!"C".equals(tipoFactura) && !"D".equals(tipoFactura) && !salidaRapida) {
					
					System.out.println("Opciones de facturas a Introducir: ");
					System.out.println("A)	Nacional	B)Exportacion");
					System.out.println("C)	Servicios	D)Intracomunitaria");
					
					tipoFactura = IO.readln("Introduzca una letra (A-D): ");
					tipoFactura = tipoFactura.toUpperCase().trim();
					
					if(!"A".equals(tipoFactura) && !"B".equals(tipoFactura) &&
							!"C".equals(tipoFactura) && !"D".equals(tipoFactura) && !salidaRapida) {
						System.out.println("Tipo de factura no valida");
						String salidaRapidaOpcion = IO.readln("Desea volver al menu? (si/no): ");
						salidaRapidaOpcion.toLowerCase().trim();
						
						if(salidaRapidaOpcion.equals("si")) {
							System.out.println("Volviendo al menu...");
							salidaRapida = true;
						}
						
					}
					else {
						gf.añadirFacturaPorTipo(tipoFactura);
					}
				}
				
				
				break;
			case 2:
				String codigo = IO.readln("Introduzca el codigo de la factura: ");
				
				if(gf.existeFactura(codigo)) {
					Factura aux = gf.buscarFactura(codigo);
					
					System.out.println("El precio de esta factura es de "+aux.getPrecioFinal()+"€");
					
					String confirmacionPagar = IO.readln("Esta seguro de que desea pagar esta factura? (si/no): ");
					confirmacionPagar = confirmacionPagar.toLowerCase().trim();
					if(confirmacionPagar.equals("si")) {
						String pagar = IO.readln("Desea pagar cin la fecha actual? (si/no)");
						pagar = pagar.toLowerCase().trim();
						if(pagar.equals("si")) {
							aux.pagarFactura();
							gf.volcarDatosFichero();
						}
						else{
							int anho = Integer.parseInt(IO.readln("Introduzca el año: "));
							int mes = Integer.parseInt(IO.readln("Introduzca el mes: "));
							int dia = Integer.parseInt(IO.readln("Introduzca el dia: "));
							
							aux.pagarFactura(dia, mes, dia);
							gf.volcarDatosFichero();
						}
						
					}
				}
				else {
					System.out.println("Codigo no Encontrado");
				}
				break;
			case 3:
				System.out.println("Opciones de facturas a mostrar: ");
				System.out.println("A)	Nacional	B)Exportacion");
				System.out.println("C)	Servicios	D)Intracomunitaria");
				
				String opcionMostrar = IO.readln("Introduzca un letra (A-D): ");
				opcionMostrar = opcionMostrar.toUpperCase().trim();
				
				gf.mostrarFacturaPorTipo(opcionMostrar);
				
				break;
			case 4:
				gf.mostrarVencidas();
				break;
			case 5:
				gf.calcularRecaudado();
				break;
			case 6:
				System.out.println("Saliendo del menu...");
				System.out.println("Gracias por usar el Gestor de facturas.");
				gf.volcarDatosFichero();
				entradaDoWhile = false;
				break;
			default:
				System.out.println("Opcion no valida");
				break;
			}
		}
		while(entradaDoWhile);
	}

}
