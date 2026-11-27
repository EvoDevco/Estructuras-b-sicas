import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;
public class Regalos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Integer> numeros = new ArrayList<>(List.of(3, 2, 5, 1));
        System.out.println("Indique la posición en donde aterriza Santa");
        int aterrizaje = input.nextInt();
        numeros.removeIf(Predicate.isEqual(aterrizaje));
        List<Integer> orden = new ArrayList<>();
        int largaria = numeros.size();
        do { int mas_cercano = 0;
            int diferencia_minima= 10000;
            int diferencia = 0;
            for (int posicion:numeros){
                if (posicion>aterrizaje){
                    diferencia= posicion-aterrizaje;
                }else{
                    diferencia = aterrizaje-posicion;
                }
                if (diferencia<=diferencia_minima){
                    if (mas_cercano<posicion||diferencia<diferencia_minima){
                        mas_cercano=posicion;
                    }
                    diferencia_minima=diferencia;
                }
            }
            orden.add(mas_cercano);
            aterrizaje = mas_cercano;
            numeros.removeIf(Predicate.isEqual(mas_cercano));

        }while (!(orden.size()==largaria));
        System.out.println(orden);
    }
}
