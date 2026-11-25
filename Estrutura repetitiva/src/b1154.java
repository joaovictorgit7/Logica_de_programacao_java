import java.util.Locale;
import java.util.Scanner;
	
public class b1154 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int idade = sc.nextInt();
		int quantidade = 0;
		int somaIdade = 0;

		while (idade > 0) {
			quantidade += 1;
			somaIdade += idade;
			idade = sc.nextInt();
		}

		double media = (double) somaIdade / quantidade;

		System.out.printf("%.2f%n", media);

		sc.close();
	}

}
