import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Parentesis {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Indique la frase que desea analizar: ");
        String frase = input.nextLine();
        System.out.println(esBalanceado(frase));

    }

    public static boolean esBalanceado(String frase) {
        Deque<Character> aperturas = new ArrayDeque<>();
        for (int posicion = 0; posicion < frase.length(); posicion++) {
            char caracter = frase.charAt(posicion);
            if (caracter == '(' || caracter == '{' || caracter == '[') {
                aperturas.push(caracter);
            } else if (caracter == ')' || caracter == '}' || caracter == ']') {
                if (aperturas.isEmpty() || !coinciden(aperturas.pop(), caracter)) {
                    return false;
                }
            }
        }
        return aperturas.isEmpty();
    }

    private static boolean coinciden(char apertura, char cierre) {
        return apertura == '(' && cierre == ')'
                || apertura == '{' && cierre == '}'
                || apertura == '[' && cierre == ']';
    }
}