import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

class Time {
		String nome;
		String fatec;
		int resolvidos;
		int tempo;
		
		Time (String n, String f, int r, int t){
			this.nome = n;
			this.fatec = f;
			this.resolvidos = r;
			this.tempo = t;
		}
}


public class ScoreboardClassificatória {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Insira o nome da Fatec sede");
		String sede = sc.nextLine(); // nome fatec sede
		
		System.out.println("Insira o número total de vagas");
		int V = sc.nextInt(); // vagas
		
		System.out.println("Insira o número de vagas extras");
		int VEx = sc.nextInt(); //vaga sede
		
		System.out.println("Insira o número de times");
		int NT = sc.nextInt(); //numero times
		sc.nextLine(); // Limpar buffer
		
		List<Time> times = new ArrayList<>();
		
		for (int i = 0; i < NT; i++) {
			System.out.println("Time;Fatec;Resolvidos;Tempo");
			String linha = sc.nextLine();
			String[] parte = linha.split(";");
			times.add(new Time(
					parte[0], // nome time
					parte[1], // nome fatec
					Integer.parseInt(parte[2]), // problemas resolvidos
					Integer.parseInt(parte[3]) // tempo total
							));
		}
		
		List<Time> classificados = new ArrayList<>();
		List<Time> espera = new ArrayList<>();
		List<Time> desclassificados = new ArrayList<>();
		
		for (Time t : times) {
			if (t.resolvidos == 0)
				desclassificados.add(t);
		}
		
		times.removeIf(t -> t.resolvidos ==0);
		
		times.sort((a, b) -> {
			if (b.resolvidos != a.resolvidos) {
				return b.resolvidos - a.resolvidos;
			}
			return a.tempo - b.tempo;
		});
		
		Set<Time> usados = new HashSet<>();
		
		int vagasSede = VEx + 1;
		for (Time t : times) {
			if (t.fatec.equals(sede) && classificados.size() < vagasSede) {
				classificados.add(t);
				usados.add(t);
			}
		}
		
		Map<String, Time> melhor = new HashMap<>();
		for (Time t : times) {
			if (!melhor.containsKey(t.fatec)) {
				melhor.put(t.fatec, t);
			}
		}
		
		for (Time t : melhor.values()) {
			if (!usados.contains(t)) {
				classificados.add(t);
				usados.add(t);
			}
		}
		
		for (Time t : times) {
			if (classificados.size() >= V)
				break;
			if (!usados.contains(t)) {
				classificados.add(t);
				usados.add(t);
			}
		}
		
		for (Time t : times) {
			if (!usados.contains(t))
				espera.add(t);
		}
		
		classificados.sort(Comparator.comparing(a -> a.nome));
        desclassificados.sort(Comparator.comparing(a -> a.nome));
        
        System.out.println("Classificados para a Final");
        for (Time t : classificados)
            System.out.println(t.nome + " - " + t.fatec + " (" + t.resolvidos + "," + t.tempo + ")");

        System.out.println("\nLista de Espera");
        for (Time t : espera)
            System.out.println(t.nome + " - " + t.fatec + " (" + t.resolvidos + "," + t.tempo + ")");

        System.out.println("\nDesclassificados");
        for (Time t : desclassificados)
            System.out.println(t.nome + " - " + t.fatec + " (" + t.resolvidos + "," + t.tempo + ")");

        System.out.println("Apuracao concluida!");
        
        sc.close();
	}
}


