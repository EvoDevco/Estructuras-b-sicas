import java.util.*;

public class Pais {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Map<String, String> mapa1 = new HashMap<>(Map.of("Espana","Madrid","Francia","Paris","Alemania","Berlin"));
        System.out.println("Indique el pais del que desea la capital");
        String pais = input.nextLine();
        if (mapa1.containsKey(pais)){
        System.out.println(mapa1.get(pais));}
        else{
            System.out.println("El valor indicado NO esta en la lista.");
        }
    }
}
