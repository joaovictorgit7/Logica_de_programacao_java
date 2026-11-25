import java.util.Locale;
import java.util.Scanner;

public class b1071 {

	public static void main(String[] args) {

		// Não foi eu que fiz
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int x = sc.nextInt();
		int y = sc.nextInt();

		if (x > y) {
			int xsalvo = x;
			x = y;
			y = xsalvo;
		}

		int somaimpar = 0;

		for (int i = x + 1; i < y; i++) {
			if (i % 2 != 0) {
				somaimpar += i;
			}
		}

		System.out.println(somaimpar);
		sc.close();
	}
}