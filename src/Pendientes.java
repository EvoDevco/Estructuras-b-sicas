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
    public static Integer parejasDePendientes(int[] numeros){
        int contador = 0;
        List<Integer> numerosp = new ArrayList<>();
        for (int numero : numeros){
            if (!(numerosp.contains(numero))){
                numerosp.add(numero);
            }else{
                numerosp.removeIf(Predicate.isEqual(numero));
                contador++;
            }
        }
        return contador;
    }
}
