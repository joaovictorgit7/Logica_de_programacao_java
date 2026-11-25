import java.util.Scanner;

public class Exercício_02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int[] vet = new int[n];

		int quantidade = 0;

		for (int i = 0; i < n; i++) {
			vet[i] = sc.nextInt();

			if (vet[i] % 2 == 0) {
				System.out.print(vet[i] + " ");
				quantidade++;
			}
		}

		System.out.println();
		System.out.println(quantidade);

		sc.close();
	}

}
