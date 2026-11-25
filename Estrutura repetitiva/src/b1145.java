import java.util.Scanner;

public class b1145 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int x = sc.nextInt();
		int y = sc.nextInt();

		int quebra = x;

		for (int i = 1; i <= y; i++) {

			System.out.print(i);

			if (i == quebra) {
				System.out.println();
				quebra += x;
			} else if (i < y) {
				System.out.print(" ");
			}
		}

		sc.close();
	}

}