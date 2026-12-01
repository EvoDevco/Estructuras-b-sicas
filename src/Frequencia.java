import java.util.*;

public class Frequencia {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<String> votos = new ArrayList<>();
        Map<String, Integer> resultados = new HashMap<>();
        System.out.println("Indique los numeros");
        String voto;
        do{ voto = input.nextLine();
            votos.add(voto);
        }while (!voto.isEmpty());
        for (String voto1:votos){
            resultados.merge(voto1.strip().toLowerCase(), 1, Integer::sum);
        }
        resultados.remove("");
        System.out.println(resultados);
    }
}
