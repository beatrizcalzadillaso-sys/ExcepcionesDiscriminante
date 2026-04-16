/**
 * 
 */
package discriminante;

import java.util.Scanner;

/**
 * 
 */
public class EcuacionSegundo {

	public static Scanner teclado = new Scanner(System.in);
	
	static int a;
	static int b;
	static int c;
	
	public static void main(String[] args) {
		System.out.println("*********************************");
		System.out.println("***Ecuaciones de segundo grado***");
		System.out.println("*********************************");
		System.out.println("       y = Ax² + Bx + C         ");
		System.out.println("*********************************");
		System.out.println("Introduzca A: ");
		a = Integer.parseInt(teclado.nextLine());
		System.out.println("Introduzca B: ");
		b = Integer.parseInt(teclado.nextLine());
		System.out.println("Introduzca C: ");
		c = Integer.parseInt(teclado.nextLine());

		System.out.println("y="+a+"x²+");
	}

	
	
}
