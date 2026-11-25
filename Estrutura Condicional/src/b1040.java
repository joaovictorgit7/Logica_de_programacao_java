import java.util.Locale;
import java.util.Scanner;

public class b1040 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double n1 = sc.nextDouble();
		double n2 = sc.nextDouble();
		double n3 = sc.nextDouble();
		double n4 = sc.nextDouble();

		double media = (n1 * 2.0 + n2 * 3.0 + n3 * 4.0 + n4 * 1.0) / 10.0;

		if (media >= 7.0) {
			System.out.printf("Media: %.1f%n", (float) media);
			System.out.println("Aluno aprovado.");
		} else if (media < 5.0) {
			System.out.printf("Media: %.1f%n", (float) media);
			System.out.println("Aluno reprovado.");
		} else if (media >= 5.0 && media <= 6.9) {
			double exame = sc.nextDouble();
			double mediaRecauculo = (media + exame) / 2;
			System.out.printf("Media: %.1f%n", (float) media);
			System.out.printf("Aluno em exame.%n");
			System.out.printf("Nota do exame: %.1f%n",exame);
			if (mediaRecauculo >= 5.0) {
				System.out.println("Aluno aprovado.");
				System.out.printf("Media final: %.1f%n", mediaRecauculo);
			} else if (mediaRecauculo <= 4.9) {
				System.out.println("Aluno reprovado.");
				System.out.printf("Media final: %.1f%n", mediaRecauculo);
			}
		}

		sc.close();
	}

}
