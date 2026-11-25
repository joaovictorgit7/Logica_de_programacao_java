import java.util.Scanner;

public class b1049 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String tipo = sc.next();
		String classific = sc.next();
		String raca = sc.next();

		if (tipo.equals("vertebrado")) {
			if (classific.equals("ave")) {
				if (raca.equals("carnivoro")) {
					System.out.println("aguia");
				} else if (raca.equals("onivoro")) {
					System.out.println("pomba");
				}

			} else if (classific.equals("mamifero")) {
				if (raca.equals("onivoro")) {
					System.out.println("homem");
				} else if (raca.equals("herbivoro")) {
					System.out.println("vaca");
				}

			}
		} else if (tipo.equals("invertebrado")) {
			if (classific.equals("inseto")) {
				if (raca.equals("hematofago")) {
					System.out.println("pulga");
				} else if (raca.equals("herbivoro")) {
					System.out.println("lagarta");
				}
			} else if (classific.equals("anelideo")) {
				if (raca.equals("hematofago")) {
					System.out.println("sanguessuga");
				} else if (raca.equals("onivoro")) {
					System.out.println("minhoca");
				}
			}
		}

		sc.close();
	}

}
