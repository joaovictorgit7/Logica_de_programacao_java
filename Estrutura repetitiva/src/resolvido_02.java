import java.util.Locale;
import java.util.Scanner;

public class resolvido_02 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int idade = sc.nextInt();
		int quantidade = 0, soma = 0;
		double media = 0;

		if (idade < 0) {
			System.out.println("impossivel calcular");
		} else {
			while (idade >= 0) {
				quantidade += 1;
				soma += idade;
				idade = sc.nextInt();
			}

			media = (double) soma / quantidade;
			System.out.printf("%.2f%n", media);
		}

		sc.close();
	}
}
