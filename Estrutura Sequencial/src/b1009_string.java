import java.util.Locale;
import java.util.Scanner;

public class b1009_string {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
	    Scanner sc = new Scanner(System.in);
	    
	    sc.next();
	    double salario = sc.nextDouble();
	    double venda = sc.nextDouble();

	    double total = salario + (venda * 0.15);

	    System.out.printf("TOTAL = R$ %.2f", total);
	    System.out.println();
	    
	    sc.close();
	}
}