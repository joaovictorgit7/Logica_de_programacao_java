import java.util.Locale;
import java.util.Scanner;

public class Exercício_08 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        double[] altura = new double[n];
        char[] sexo = new char[n];

        double menorAltura = 0, maiorAltura = 0, soma = 0;
        int quantidadeF = 0, quantidadeM = 0;

        for (int i = 0; i < n; i++) {
            altura[i] = sc.nextDouble();
            sexo[i] = sc.next().charAt(0);
        }

        menorAltura = altura[0];
        for (int i = 1; i < n; i++) {
            if (altura[i] < menorAltura) {
                menorAltura = altura[i];
            }
        }

        System.out.printf("Menor altura = %.2f%n", menorAltura);

        maiorAltura = altura[0];
        for (int i = 1; i < n; i++) {
            if (altura[i] > maiorAltura) {
                maiorAltura = altura[i];
            }
        }

        System.out.printf("Maior altura = %.2f%n", maiorAltura);

        for (int i = 0; i < n; i++) {
            if (sexo[i] == 'F'){
                soma += altura[i];
                quantidadeF++;
            } else {
                quantidadeM++;
            }
        }
        
        double MediaAlturaMulheres = (double) soma / quantidadeF;
        System.out.printf("Media das alturas das mulheres = %.2f%n", MediaAlturaMulheres);

        System.out.printf("Numero de homens = %d%n", quantidadeM);

        sc.close();
    }

}
