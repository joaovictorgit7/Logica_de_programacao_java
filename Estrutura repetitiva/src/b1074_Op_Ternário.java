import java.util.Scanner;

public class b1074_Op_Ternário {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		for (int i = 0; i < n; i++) {
			int x = sc.nextInt();

			// Se for zero, não é positivo nem negativo, nem par nem ímpar para o problema
			if (x == 0) {
				System.out.println("NULL");
			} else {
				// Operador ternário: (condição) ? valor_se_verdadeiro : valor_se_falso
				// Se o resto da divisão por 2 for 0, é par; senão, é ímpar
				String paridade = (x % 2 == 0) ? "EVEN" : "ODD";

				// Se for maior que 0, é positivo; senão (só sobra negativo), é negativo
				String sinal = (x > 0) ? "POSITIVE" : "NEGATIVE";

				// Junta as duas palavras e imprime, ex: "EVEN POSITIVE"
				System.out.println(paridade + " " + sinal);
			}
		}

		sc.close();

	}

}
