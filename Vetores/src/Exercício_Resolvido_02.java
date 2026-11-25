import java.util.Locale;
import java.util.Scanner;

public class Exercício_Resolvido_02 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		double[] vet = new double[n];
		double soma = 0, media;

		for (int i = 0; i < n; i++) {
			vet[i] = sc.nextDouble();
			soma += vet[i];
		}

		media = soma / n;

		for (int i = 0; i < n; i++) {
			System.out.print(vet[i] + " ");
		}

		System.out.println();
		System.out.printf("%.2f%n", soma);
		System.out.printf("%.2f%n", media);

		sc.close();
	}

}
