import java.util.Scanner;

public class b1094 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		int Rato = 0, Sapo = 0, Coelho = 0, TotalCobais = 0;

		for (int i = 1; i <= n; i++) {

			int quant = sc.nextInt();
			char tipo = sc.next().charAt(0);

			if (tipo == 'R') {
				Rato += quant;
			} else if (tipo == 'S') {
				Sapo += quant;
			} else if (tipo == 'C') {
				Coelho += quant;
			}

			TotalCobais += quant;

		}

		System.out.printf("Total: %d cobaias%n", TotalCobais);
		System.out.printf("Total de coelhos: %d%n", Coelho);
		System.out.printf("Total de ratos: %d%n", Rato);
		System.out.printf("Total de sapos: %d%n", Sapo);

		double PercenCoelho = ((double) Coelho / TotalCobais) * 100;
		double PercenRato = ((double) Rato / TotalCobais) * 100;
		double PercenSapo = ((double) Sapo / TotalCobais) * 100;

		System.out.printf("Percentual de coelhos: %.2f %%%n", PercenCoelho);
		System.out.printf("Percentual de ratos: %.2f %%%n", PercenRato);
		System.out.printf("Percentual de sapos: %.2f %%%n", PercenSapo);

		sc.close();

	}

}
