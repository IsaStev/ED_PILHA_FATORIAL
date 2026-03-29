package view;
import java.util.Scanner;
import controller.PilhaFatorialController;

public class Principal {
 
	public static void main(String [] args) throws Exception {
		
		Scanner scanner = new Scanner(System.in);
		int n;
				
		do {
			System.out.print("Digite um Valor entra 0 e 10:");
			n = scanner.nextInt();
		} while (n < 0 || n > 10);
		
		PilhaFatorialController controller = new PilhaFatorialController();
		long resultado = controller.fatorial(n);
		
		System.out.println("Fatorial de " + n + " = " + resultado);
		
		scanner.close();
	}
}