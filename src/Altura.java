import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Altura {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Indique las alturas de los alumnos, para terminar escribe 3.0");
        List<Double> alturas = new ArrayList<>();
        int alumnos = numeroAlumnos();
        alturas=leerAlturas(alturas,alumnos);
        double mediaa= calcularMedia(alturas);
        int altos = calcularAlumnosAlturaSuperior(alturas,mediaa);
        int bajos = calcularAlumnosAlturaInferior(alturas,mediaa);
        System.out.println(mostrarResultados(alturas,altos,bajos,mediaa,alumnos));
    }
    public static int numeroAlumnos() {
        Scanner input = new Scanner(System.in);
        System.out.println("Indique el numero de alumnos");
        int contador = input.nextInt();
        return contador;
    }
    public static List<Double> leerAlturas(List<Double> alturas,int alumnos){
        Scanner input = new Scanner(System.in);
        System.out.println("Indique las alturas de los alumnos");
        for (int i=1;i<=alumnos;i++){
            alturas.add(input.nextDouble());
        }
        return alturas;
    }
    public static Double calcularMedia(List<Double> alturas){
        double suma = 0.0;
        for (double elementos:alturas){
            suma+= elementos;
        }
        suma = suma/alturas.size();
        return suma;
    }
    public static int calcularAlumnosAlturaSuperior(List<Double> alturas, Double mediana){
        int contador2 = 0;
        for (double elementos:alturas){
            if (elementos>mediana){
                contador2++;
            }
        }
        return contador2;
    }
    public static int calcularAlumnosAlturaInferior(List<Double> alturas, Double mediana){
        int contador3 = 0;
        for (double elementos:alturas){
            if (elementos<mediana){
                contador3++;
            }
        }
        return contador3;
    }
    public static String mostrarResultados(List<Double> alturas,int altos, int bajos, double mediaa,int alumnos){
        return "Tenemos en la lista un numero de " + alumnos + " Alumnos. "+ "\n" + "Esta lista de alumnos tiene una media de altura de : " + mediaa + " m de los cuales " +altos + " tienen una altura mayor que la media y " + bajos + " tienen una altura menor que la media. " + "\n" + "Para finalizar la lista de alumnos es la siguiente: " + alturas;
        }
}