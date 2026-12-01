import java.util.*;
public class Sorteo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Indique los numeros de loteria.");
        String[] numeros = {"58975", "25894", "52985", "98598"};
        System.out.println(terminaciones(numeros));
    }
    public static Map<Integer, Integer> terminaciones (String[] numeros ){
        Map<Integer, Integer> resultados = new HashMap<>();
        for (String numero:numeros){
            int contador = 0;
            char terminacion = numero.charAt(numero.length()-1);
            for (String numero2:numeros){
                if (numero2.charAt(numero2.length()-1) == terminacion){
                    contador++;
                }
                Integer numero_final = Integer.parseInt(String.valueOf(terminacion));
                resultados.put(numero_final,contador);
            }
        }
        return resultados;
    }

}
