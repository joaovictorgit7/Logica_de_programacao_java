import java.util.Locale;
import java.util.Scanner;

public class Exercício_06 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		String[] nome = new String[n];
		int[] idade = new int[n];

		String maisVelho = null;
		int antigoMaisVelho = 0;

		for (int i = 0; i < n; i++) {

			nome[i] = sc.next();
			idade[i] = sc.nextInt();

			if (idade[i] > antigoMaisVelho) {
				maisVelho = nome[i];

			}
			
			antigoMaisVelho = idade[i];
		}

		System.out.println();
		System.out.println("Pessoa mais velha: " + maisVelho);

		sc.close();

	}

}
