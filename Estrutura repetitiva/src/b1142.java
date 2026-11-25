import java.util.Scanner;

public class b1142 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int extremidade = 4;
		int num = 1;
		int i = 0;

		for (int linha = 1; linha <= n; linha++) {

			// i é os numeros emprimidos da linha que ele está.
			for (i = num; i < extremidade; i++) {
				System.out.printf("%d ", i);
			}

			System.out.print("PUM");

			extremidade += 4;
			num = 1;
			num += i;
			System.out.println();

		}

		sc.close();
	}

}
