import java.util.Scanner;

public class b1020 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int N, resto, ano, meses, dias;

		N = sc.nextInt();

		ano = N / 365;

		System.out.println(ano + " ano(s)");

		resto = N % 365;
		meses = resto / 30;

		System.out.println(meses + " mes(es)");

		dias = resto % 30;

		System.out.println(dias + " dia(s)");

		sc.close();
	}
}
