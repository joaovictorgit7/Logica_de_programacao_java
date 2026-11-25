import java.util.Scanner;

public class b1158 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		int somaimpar = 0;

		for (int i = 1; i <= n; i++) {

			int x = sc.nextInt();
			int y = sc.nextInt();

			for (int quantImpar = 1; quantImpar <= y; quantImpar++) {

				if (x % 2 != 0) {
					somaimpar += x;
				} else {
					quantImpar--;
				}

				x++;

			}

			System.out.println(somaimpar);
			somaimpar = 0;
		}

		sc.close();
	}

}
