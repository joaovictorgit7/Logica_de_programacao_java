import java.util.Scanner;

//nao foi eu que fiz
public class b1080 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		// vamos considerar o primeiro valor como sendo inicialmente o maior
		int maior = sc.nextInt(); 
		int posicao = 1;

		// agora vamos ler o segundo ate o centesimo 
		for (int i=2; i<=100; i++) {
			
			int x = sc.nextInt();
			
			if (x > maior) {
				maior = x;
				posicao = i;
			}
		}

		System.out.println(maior);
		System.out.println(posicao);

		sc.close();
	}
}