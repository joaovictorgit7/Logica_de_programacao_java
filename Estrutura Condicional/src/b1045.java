import java.util.Locale;
import java.util.Scanner;

public class b1045 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double A = sc.nextDouble();
		double B = sc.nextDouble();
		double C = sc.nextDouble();

		if (A < B) {
			double Asalvo = A;
			A = B;
			B = Asalvo;
		}

		if (A < C) {
			double Asalvo = A;
			A = C;
			C = Asalvo;
		}

		if (B < C) {
			double Bsalvo = B;
			B = C;
			C = Bsalvo;
		}

		if (A >= B + C) {
			System.out.println("NAO FORMA TRIANGULO");
		} else if (Math.pow(A, 2) == Math.pow(B, 2) + Math.pow(C, 2)) {
			System.out.println("TRIANGULO RETANGULO");
		} else if (Math.pow(A, 2) > Math.pow(B, 2) + Math.pow(C, 2)) {
			System.out.println("TRIANGULO OBTUSANGULO");
		} else if (Math.pow(A, 2) < Math.pow(B, 2) + Math.pow(C, 2)) {
			System.out.println("TRIANGULO ACUTANGULO");
		}

		if (A == B && B == C) {
			System.out.println("TRIANGULO EQUILATERO");
		} else if (A == B || A == C || B == C) {
			System.out.println("TRIANGULO ISOSCELES");
		}

		sc.close();
	}

}
