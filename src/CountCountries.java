import java.io.*;
import java.util.*;
public class CountCountries {
    public static void main(String[] args) throws IOException {
        System.out.print(countCountries());
    }

    private static String[] dividir(String s) {
        return s.split(",");
    }

    public static Map<String, Integer> countCountries() throws IOException{
        Map<String, Integer> valores = new HashMap<>();
        BufferedReader reader = new BufferedReader(new FileReader("resources/Colfuturo-Seleccionados.csv"));
        String line = reader.readLine();
        String pais;
        while ((line = reader.readLine()) != null) {
            pais = dividir(line)[6];
            valores.put(pais, valores.getOrDefault(pais, 0) + 1);
        }
        reader.close();
        return valores;
    }
}
