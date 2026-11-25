import java.util.Scanner;

public class b1143 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {

			int multi = i;
			System.out.printf("%d ", multi);

			multi = multi * multi;
			System.out.printf("%d ", multi);

			multi *= i;
			System.out.printf("%d", multi);

			System.out.println();

		}

		sc.close();

	}

}
