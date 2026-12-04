import java.util.*;
import java.util.function.Predicate;

public class Pendientes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Indique cuantos pendientes tiene la sra");
        int cantidad = input.nextInt();
        int [] numeros = new int[cantidad];
        for (int i = 0; i<numeros.length-1;i++){
            System.out.println("Indique el pendiente numero " + (i+1));
            numeros[i] = input.nextInt();
        }
        System.out.println(parejasDePendientes(numeros));
    }
    public static int parejasDePendientes(int[] Pendientes) {
        Map<Integer,Integer> Parejas = new HashMap<>();
        int Pares=0;
        for (int pendiente : Pendientes) {
            Parejas.put(pendiente, Parejas.getOrDefault(pendiente , 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : Parejas.entrySet()) {
            if (entry.getValue() > 1) {
                Pares+=entry.getValue()/2;
            }
        }
        return Pares;
    }


}
