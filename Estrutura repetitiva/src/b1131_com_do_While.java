import java.util.Scanner;

public class b1131_com_do_While {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int novogrenal;
		int grenais = 0;
		int vInter = 0, vGremio = 0, Empate = 0;

		do {
			int NG_inter = sc.nextInt();
			int NG_gremio = sc.nextInt();

			if (NG_inter > NG_gremio) {
				vInter += 1;
			} else if (NG_inter < NG_gremio) {
				vGremio += 1;
			} else {
				Empate += 1;
			}

			grenais += 1;
			System.out.println("Novo grenal (1-sim 2-nao)");
			novogrenal = sc.nextInt();
		} while (novogrenal == 1);

		String Vmais;
		if (vInter > vGremio) {
			Vmais = "Inter";
		} else {
			Vmais = "Gremio";
		}

		System.out.printf("%d grenais%n", grenais);
		System.out.printf("Inter:%d%n", vInter);
		System.out.printf("Gremio:%d%n", vGremio);
		System.out.printf("Empates:%d%n", Empate);
		System.out.printf("%s venceu mais%n", Vmais);

		sc.close();

	}

}
