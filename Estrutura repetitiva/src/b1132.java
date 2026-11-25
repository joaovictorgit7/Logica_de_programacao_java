import java.util.Scanner;

public class b1132 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int X = sc.nextInt();
		int Y = sc.nextInt();
		int soma = 0, Xsalvo = 0;

		if (X > Y) {
			Xsalvo = X;
			X = Y;
			Y = Xsalvo;
		}

		for (int i = X; i <= Y; i++) {
			if (i % 13 != 0) {
				soma += i;
			}
		}

		System.out.println(soma);

		sc.close();
	}

}
