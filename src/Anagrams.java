import java.util.*;
import java.io.*;
public class Anagrams {
    public static void main(String[] args) throws IOException {
        System.out.println(anagrams(5));
    }
    private static String alphabetize(String s) {
        char[] a = s.toCharArray();
        Arrays.sort(a);
        return new String(a);
    }
    public static String anagrams(int minGroupSize )throws IOException {
        Map<String, ArrayList<String>> palabras = new HashMap<>();
        BufferedReader reader = new BufferedReader(new FileReader("resources/spanish-dict.txt"));
        String line;
        while ((line = reader.readLine()) != null) {
            String clave = alphabetize(line);
            palabras.computeIfAbsent(clave, k -> new ArrayList<>());
            palabras.get(clave).add(line);
        }
        reader.close();
        String resultado = "";
        for (List<String>lista : palabras.values()){
            if (lista.size()>=minGroupSize){
                resultado += lista.size() + ": " + lista + System.lineSeparator();
            }
        }
        return resultado;
    }
}
