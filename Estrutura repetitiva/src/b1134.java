import java.util.Scanner;

public class b1134 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int codigo = sc.nextInt();
		int alcool = 0, gasolina = 0, diesel = 0;

		while (codigo != 4) {
			if (codigo >= 1 && codigo < 4) {
				if (codigo == 1) {
					alcool += 1;
				} 
				else if (codigo == 2) {
					gasolina += 1;
				} 
				else {
					diesel += 1;
				}
			}

			codigo = sc.nextInt();
		}

		System.out.println("MUITO OBRIGADO");
		System.out.printf("Alcool: %d%n", alcool);
		System.out.printf("Gasolina: %d%n", gasolina);
		System.out.printf("Diesel: %d%n", diesel);

		sc.close();
	}
}
