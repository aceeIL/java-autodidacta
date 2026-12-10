package repasoExamen.Ejercicio1;

import java.time.LocalDate;

public class Prueba {

	public static String volcarFichero() {
		// TODO Auto-generated method stub
		
		//USo el caracter separador ";"
		
		//Orden: ID;CONCEPTO;BASE;PRECIOFINAL;FECHAEMISION;FECHAPAGO;FECHAVENCIMIENTO;
		//		 ESTADO
		
		String volcado = "123"+";"+"ordenador"+";"+Integer.toString(67)+";"
		+Integer.toString(100)+";"+LocalDate.now();
		
		return volcado;
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String a = volcarFichero();
		
		System.out.println(a);
		
		
	}

}
