import java.util.Locale;
import java.util.Scanner;

public class b1048 {
	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double salario = sc.nextDouble();

		double aumento, novoSalario;
		String percentual;

		if (salario >= 0 && salario <= 400.00) {
			aumento = (15.00 / 100.00) * salario;
			novoSalario = salario + aumento;
			percentual = "15 %";
		} else if (salario >= 400.01 && salario <= 800.00) {
			aumento = (12.00 / 100.00) * salario;
			novoSalario = salario + aumento;
			percentual = "12 %";
		} else if (salario >= 800.01 && salario <= 1200.00) {
			aumento = (10.00 / 100.00) * salario;
			novoSalario = salario + aumento;
			percentual = "10 %";
		} else if (salario >= 1200.01 && salario <= 2000.00) {
			aumento = (7.00 / 100.00) * salario;
			novoSalario = salario + aumento;
			percentual = "7 %";
		} else {
			aumento = (4.00 / 100.00) * salario;
			novoSalario = salario + aumento;
			percentual = "4 %";
		}

		System.out.printf("Novo salario: %.2f%n",novoSalario);
		System.out.printf("Reajuste ganho: %.2f%n",aumento);
		System.out.printf("Em percentual: %s%n",percentual);

		sc.close();
	}

}
