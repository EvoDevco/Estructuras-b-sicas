import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Aritmetrica {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(evaluar(input.nextLine()));
    }
    public static int evaluar(String expresion) {
        Deque<Integer> valores = new ArrayDeque<>();
        Deque<Character> operadores = new ArrayDeque<>();
        boolean esperaOperando = true;

        for (int i = 0; i < expresion.length();) {
            char caracter = expresion.charAt(i);
            if (Character.isWhitespace(caracter)) {
                i++;
            } else if (Character.isDigit(caracter)) {
                if (!esperaOperando) {
                    throw new IllegalArgumentException("Falta un operador antes del numero");
                }
                int inicio = i;
                while (i < expresion.length() && Character.isDigit(expresion.charAt(i))) {
                    i++;
                }
                valores.push(Integer.parseInt(expresion.substring(inicio, i)));
                aplicarUnarios(valores, operadores);
                esperaOperando = false;
            } else if (caracter == '(') {
                if (!esperaOperando) {
                    throw new IllegalArgumentException("Falta un operador antes del parentesis");
                }
                operadores.push(caracter);
                i++;
            } else if (caracter == ')') {
                if (esperaOperando) {
                    throw new IllegalArgumentException("Parentesis vacio o expresion incompleta");
                }
                while (!operadores.isEmpty() && operadores.peek() != '(') {
                    aplicar(valores, operadores.pop());
                }
                if (operadores.isEmpty()) {
                    throw new IllegalArgumentException("Parentesis de cierre sin pareja");
                }
                operadores.pop();
                aplicarUnarios(valores, operadores);
                i++;
                esperaOperando = false;
            } else if (esOperador(caracter)) {
                if (esperaOperando) {
                    if (caracter != '+' && caracter != '-') {
                        throw new IllegalArgumentException("Se esperaba un numero o parentesis");
                    }
                    operadores.push(caracter == '-' ? '~' : '#');
                } else {
                    while (!operadores.isEmpty()
                            && operadores.peek() != '('
                            && prioridad(operadores.peek()) >= prioridad(caracter)) {
                        aplicar(valores, operadores.pop());
                    }
                    operadores.push(caracter);
                    esperaOperando = true;
                }
                i++;
            } else {
                throw new IllegalArgumentException("Caracter no valido: " + caracter);
            }
        }

        if (esperaOperando) {
            throw new IllegalArgumentException("La expresion esta incompleta");
        }
        while (!operadores.isEmpty()) {
            char operador = operadores.pop();
            if (operador == '(') {
                throw new IllegalArgumentException("Parentesis de apertura sin pareja");
            }
            aplicar(valores, operador);
        }
        if (valores.size() != 1) {
            throw new IllegalArgumentException("Expresion no valida");
        }
        return valores.pop();
    }

    private static boolean esOperador(char caracter) {
        return caracter == '+' || caracter == '-' || caracter == '*' || caracter == '/';
    }

    private static int prioridad(char operador) {
        if (operador == '~' || operador == '#') {
            return 3;
        }
        return operador == '*' || operador == '/' ? 2 : 1;
    }

    private static void aplicarUnarios(Deque<Integer> valores, Deque<Character> operadores) {
        while (!operadores.isEmpty() && (operadores.peek() == '~' || operadores.peek() == '#')) {
            aplicar(valores, operadores.pop());
        }
    }

    private static void aplicar(Deque<Integer> valores, char operador) {
        if (operador == '~' || operador == '#') {
            if (valores.isEmpty()) {
                throw new IllegalArgumentException("Falta un operando");
            }
            int valor = valores.pop();
            valores.push(operador == '~' ? -valor : valor);
            return;
        }

        if (valores.size() < 2) {
            throw new IllegalArgumentException("Faltan operandos");
        }
        int derecho = valores.pop();
        int izquierdo = valores.pop();
        int resultado;
        switch (operador) {
            case '+':
                resultado = izquierdo + derecho;
                break;
            case '-':
                resultado = izquierdo - derecho;
                break;
            case '*':
                resultado = izquierdo * derecho;
                break;
            case '/':
                resultado = izquierdo / derecho;
                break;
            default:
                throw new IllegalArgumentException("Operador no valido: " + operador);
        }
        valores.push(resultado);
    }
}
