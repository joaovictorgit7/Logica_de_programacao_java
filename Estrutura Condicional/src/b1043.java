import java.util.Locale;
import java.util.Scanner;

public class b1043 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double A, B, C, perimetro, area;

		A = sc.nextDouble();
		B = sc.nextDouble();
		C = sc.nextDouble();

		if ((A + B > C) && (A + C > B) && (B + C > A)) {
			perimetro = A + B + C;
			System.out.printf("Perimetro = %.1f", perimetro);
		} else {
			area = ((A + B) * C) / 2;
			System.out.printf("Area = %.1f", area);
		}

		sc.close();
	}

}
