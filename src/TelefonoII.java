import java.util.*;
public class TelefonoII {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Map<String, ArrayList<String>> mapa1 = new HashMap<>(Map.of(
                "Samuel", new ArrayList<>(List.of("15442154","1654747872154","45748721"))
                , "Santiago", new ArrayList<>(List.of("15442154","1654747872154","45748721"))
                , "Diego", new ArrayList<>(List.of("15442154","1654747872154","45748721"))));
        System.out.println("Indique el contacto del que desee el numero");
        String contacto = input.nextLine();
        if (mapa1.containsKey(contacto)) {
            System.out.println(mapa1.get(contacto));
        } else {
            System.out.println("El valor indicado NO esta en la lista.");
        }
    }
}