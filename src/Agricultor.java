import java.util.Scanner;

public class Agricultor {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Insira a quantidade de leitura por linhas");
		int n = sc.nextInt();
		
		for (int i = 0; i < n; i++) {
			System.out.println("Insira temperatura atual");
			double t = sc.nextDouble();
			
			System.out.println("Insira a umidade do solo (%)");
			double u = sc.nextDouble();
			
			System.out.println("Há previsão de chuva? 0 - Não, 1 - Sim");
			int p = sc.nextInt();
			
			if (p == 1) {
				System.out.println("Não regar");
			} else if ( t > 30.0 && u < 50.0){
				System.out.println("Regar");
			} else {
				System.out.println("Não regar");
			}
		}
		sc.close();
	}
	
}
