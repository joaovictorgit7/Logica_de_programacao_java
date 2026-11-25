import java.util.Locale;
import java.util.Scanner;

public class b1008 {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int funcionario, Hotrabalhadas;
		double valorHo, salario;

		funcionario = sc.nextInt();
		Hotrabalhadas = sc.nextInt();
		valorHo = sc.nextDouble();

		salario = Hotrabalhadas * valorHo;

		System.out.println("NUMBER = " + funcionario);
		System.out.printf("SALARY = U$ %.2f%n", salario);

		sc.close();

	}

}
