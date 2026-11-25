import java.util.Scanner;

//Nao foi eu que fiz
public class b1144 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {

			int quadrado = i * i;
			int cubo = i * i * i;

			System.out.printf("%d %d %d%n", i, quadrado, cubo);
			System.out.printf("%d %d %d%n", i, quadrado + 1, cubo + 1);
		}

		sc.close();
	}
}