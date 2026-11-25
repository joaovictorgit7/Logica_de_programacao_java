import java.util.Locale;
import java.util.Scanner;

public class b1051_imposto_de_renda {

	// Não foi eu que fiz
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double salario = sc.nextDouble();
		double aPagar = 0;

		if (salario <= 2000.00) {
			System.out.println("Isento");
		} else if (salario <= 3000.00) {

			aPagar = (salario - 2000.00) * 0.08;
			System.out.printf("R$ %.2f%n", aPagar);
		} else if (salario <= 4500.00) {

			aPagar = 1000.00 * 0.08 + (salario - 3000.00) * 0.18;
			System.out.printf("R$ %.2f%n", aPagar);
		} else {

			aPagar = 1000.00 * 0.08 + 1500.00 * 0.18 + (salario - 4500.00) * 0.28;
			System.out.printf("R$ %.2f%n", aPagar);
		}

		sc.close();
	}

}