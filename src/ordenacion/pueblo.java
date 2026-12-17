package ordenacion;
import java.util.*;
public class pueblo {
    public static void main(String[] args) {
        MainHumano John = new MainHumano("John", 50000.0);
        MainHumano Alice = new MainHumano("Alice", 50000.0);
        MainHumano Bob = new MainHumano("Bob", 55000.0);
        List<MainHumano> habitantes = new ArrayList<>(List.of(John, Alice, Bob));
        System.out.println("Antes de ordenar:");
        for (MainHumano h : habitantes) {
            System.out.println("Nombre: " + h.getNombre() + ", Salario: " + h.getSalario());
            System.out.println("-----------------------------------");
        }
        Collections.sort(habitantes);
        System.out.println("\nDespués de ordenar:");
        for (MainHumano h : habitantes) {
            System.out.println("Nombre: " + h.getNombre() + ", Salario: " + h.getSalario());
            System.out.println("-----------------------------------");
        }
    }
}
