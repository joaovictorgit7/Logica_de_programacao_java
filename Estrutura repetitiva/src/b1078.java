import java.util.Scanner;

public class b1078 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int N = sc.nextInt();
		
		for (int i = 1; i<11; i++) {
			int valor = N * i;
			System.out.println( i + " x " + N + " = " + valor);
		}
		
		sc.close();
	}
}
