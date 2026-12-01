import java.util.*;
public class Botin {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Indique el numero de participantes");
        int participantes = input.nextInt();
        int[] Billetes = {50, 20, 100, 200, 500, 10, 50};
        System.out.println( repartir(participantes,Billetes));
    }

    public static Map<Integer, ArrayList<Integer>> repartir (int participantes, int[] Billetes){
        Map<Integer, ArrayList<Integer>> repartido = new HashMap<>();
        int saltos = 0;
        ArrayList<Integer> numeros = new ArrayList<>();
            for (int billete : Billetes) {
                repartido.computeIfAbsent(saltos,k -> new ArrayList<>());
                repartido.get(saltos).add(billete);
                if (saltos<participantes-1){
                    saltos++;
                }else {
                    saltos=0;
                }
            }
        return repartido;
    }
}
