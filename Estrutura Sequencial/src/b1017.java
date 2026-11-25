import java.util.Locale;
import java.util.Scanner;

public class b1017 {
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int tempo = sc.nextInt();
		int velocidade = sc.nextInt();
		double QuantidadeLitros = (double) (tempo * velocidade) / 12;
		
		System.out.printf("%.3f", QuantidadeLitros);
		System.out.println();
		
		sc.close();
	}
}
