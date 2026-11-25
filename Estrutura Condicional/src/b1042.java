import java.util.Scanner;

public class b1042 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Não foi eu que fiz

		int v1, v2, v3, menor1, menor2 = 0, menor3 = 0;
		v1 = sc.nextInt();
		v2 = sc.nextInt();
		v3 = sc.nextInt();

		menor1 = Math.min(v1, Math.min(v2, v3));

		if (menor1 == v1) {
			menor2 = Math.min(v2, v3);
			menor3 = Math.max(v2, v3);
		}

		if (menor1 == v2) {
			menor2 = Math.min(v1, v3);
			menor3 = Math.max(v1, v3);
		}

		if (menor1 == v3) {
			menor2 = Math.min(v1, v2);
			menor3 = Math.max(v1, v2);
		}

		System.out.println(menor1);
		System.out.println(menor2);
		System.out.println(menor3);
		System.out.println();
		System.out.println(v1);
		System.out.println(v2);
		System.out.println(v3);

		sc.close();
	}

}
