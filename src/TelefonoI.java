import java.util.*;
public class TelefonoI {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Map<String, String> mapa1 = new HashMap<>(Map.of("Samuel", "675949794", "Santiago", "67548972", "Diego", "489177125"));
        System.out.println("Indique el contacto del que desee el numero");
        String contacto = input.nextLine();
        if (mapa1.containsKey(contacto)) {
            System.out.println(mapa1.get(contacto));
        } else {
            System.out.println("El valor indicado NO esta en la lista.");
        }
    }
}