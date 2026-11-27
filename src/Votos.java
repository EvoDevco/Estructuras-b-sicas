import java.util.*;
import java.util.stream.Collectors;
public class Votos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<String> votos = new ArrayList<>();
        Map<String, Integer> resultados = new HashMap<>();
        System.out.println("Indique los votos");
        String voto;
        do{ voto = input.nextLine();
            votos.add(voto);
        }while (!voto.isEmpty());
        for (String voto1:votos){
            resultados.merge(voto1.strip().toLowerCase(), 1, Integer::sum);
        }
        resultados.remove("");
        Map<String, Integer> ordenadoDesc = resultados.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        List<Map.Entry<String, Integer>> entradas = new ArrayList<>(resultados.entrySet());
        Map.Entry<String, Integer> entrada = entradas.get(1);
        System.out.println(ordenadoDesc);
        System.out.println("El candidato mas votado ha sido " + entrada.getKey() + " con un total de votos de " + entrada.getValue()  );
    }
}