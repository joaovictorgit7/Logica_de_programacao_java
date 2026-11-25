import java.util.Locale;
import java.util.Scanner;

public class b1011_casting {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int R = sc.nextInt();
		double volume = (4.0/3.0) * 3.14159 * Math.pow(R, 3);
		
		System.out.printf("VOLUME = %.3f", volume);
		System.out.println();
		
		sc.close();
	}
}