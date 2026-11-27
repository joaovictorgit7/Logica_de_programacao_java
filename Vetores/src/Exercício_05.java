import java.util.Locale;
import java.util.Scanner;

public class Exercício_05 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int[] vet = new int[n];

		int somaPares = 0;
		int totalPares = 0;

		for (int i = 0; i < n; i++) {

			vet[i] = sc.nextInt();

			if (vet[i] % 2 == 0) {
				somaPares += vet[i];
				totalPares++;
			}
		}

		double media = (double) somaPares / totalPares;

		System.out.println(media);

		sc.close();
	}

}
