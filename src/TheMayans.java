import java.util.Scanner;

public class TheMayans {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("Insira os simbolos: \n* para finalizar");
			String linha = sc.nextLine().trim();

			String[] digitos = linha.split(" ");
			long resultado = 0;
			long base = 1;

			for (int i = digitos.length - 1; i >= 0; i--) {
				String d = digitos[i];
				
				int valor = 0;
				
				if (d.equals("*")) {
					valor = 0;
				} else {
					for (char c : d.toCharArray()) {
						if (c == '.') 
							valor += 1;
						if (c == '-') 
							valor += 5;
					}
				}
				resultado += valor * base;
				base *= 20;
			}
			System.out.println(resultado);
			
			if (linha.equals("*"))
				break;
		}
		sc.close();
	}
}
