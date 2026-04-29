import java.util.Scanner;

public class Helicon {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Insira o tamanho do vetor");
		int n = sc.nextInt();
		int[] a = new int[n];
		
		for (int i = 0; i < n; i ++) {
			System.out.println("Insira o " + (i + 1) + "º elemento");
			a[i] = sc.nextInt();
		}
		
		long max = Long.MIN_VALUE;
		
		for (int j = 1; j <= (n / 2); j++) {
			for (int k = 0; k < j; k++) {
				long atual = 0;
				
				for (int i = k; i < n; i += j) {
					atual = Math.max(a[i], atual + a[i]);
					max = Math.max(max, atual);
				}
			}
		}
		System.out.println(max);
		sc.close();
	}
}
