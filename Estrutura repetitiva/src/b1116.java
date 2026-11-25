import java.util.Locale;
import java.util.Scanner;

public class b1116 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int N = sc.nextInt();

		for (int i = 0; i < N; i++) {

			int X = sc.nextInt();
			int Y = sc.nextInt();

			double divisao = (double) X / Y;

			if (Y == 0) {
				System.out.printf("divisao impossivel%n");
			} else {
				System.out.printf("%.1f%n", divisao);
			}

		}
		sc.close();
	}

}
