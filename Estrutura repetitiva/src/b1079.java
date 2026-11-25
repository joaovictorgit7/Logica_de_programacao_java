import java.util.Locale;
import java.util.Scanner;

public class b1079 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int ValoresPositivos = 0;
		
		for (int i = 1; i <= 6; i++) {
			double v = sc.nextDouble();

			if (v > 0) {
				ValoresPositivos += 1;
			}
		}

		System.out.printf("%d valores positvios%n", ValoresPositivos);

		sc.close();
	}
}