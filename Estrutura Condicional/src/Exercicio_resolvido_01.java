import java.util.Locale;
import java.util.Scanner;

public class Exercicio_resolvido_01 {
	public static void main(String[] args) {
	
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double n1 = sc.nextDouble();
		double n2 = sc.nextDouble();
		
		double notaF = n1 + n2;
		
		System.out.println("NOTA FINAAL = " + notaF);
		
		if (notaF < 60.0 ) {
			System.out.println("REPROVADO");
		}

		sc.close();
	}
}
