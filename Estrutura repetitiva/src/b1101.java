import java.util.Scanner;

public class b1101 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int m = sc.nextInt(); // menor
		int n = sc.nextInt(); // maior

		int quardarM, soma = 0;

		while (m > 0 && n > 0) {

			if (m > n) {
				quardarM = m;
				m = n;
				n = quardarM;

			}

			for (int i = m; i <= n; i++) {

				System.out.print(i + " ");
				soma += i;

			}

			System.out.println("Sum=" + soma);

			m = sc.nextInt();
			n = sc.nextInt();

			soma = 0;

		}

		sc.close();
	}

}
