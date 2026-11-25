import java.util.Locale;
import java.util.Scanner;

public class Problema_exemplo01_DoVictor {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int soma = 0;
		int valorPagar = 50;
		
		if (n > 100) {
			while (n > 100) {
				soma += 2;
				n -= 1;
			}	
			valorPagar = valorPagar + soma;
			System.out.println("Valor a pagar: " + valorPagar);
		}
		else {
			System.out.println("Valor a pagar: " + valorPagar);
		}
		
		sc.close();
	}
}
