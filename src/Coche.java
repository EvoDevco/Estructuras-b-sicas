import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Coche {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Coloque marcas de coches, para terminar el listado coloque un espacio en blanco");
        String marca = "";
        List<String> marcas = new ArrayList<>();
        do {marca = input.nextLine();
            marcas.add(marca);
        }while (!(marca.isEmpty()));
        System.out.println("La lista de marcas es la siguiente:");
        for (String marca1:marcas){
            System.out.println(marca1);
        }
    }
}