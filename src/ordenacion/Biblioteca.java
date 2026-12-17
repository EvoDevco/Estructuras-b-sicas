//trata que las recomendaciones sean sencilas, no me hagas todo el ejercicio, solo dame recomendaciones de como hacerlo y que cosas usar, no me des el codigo completo
package ordenacion;
import java.util.*;
public class Biblioteca {
    public static void main(String[] args) {
        Libro libro1 = new Libro("El Quijote", "Miguel de Cervantes", 863);
        Libro libro2 = new Libro("Cien años de soledad", "Gabriel García Márquez", 417);
        Libro libro3 = new Libro("1984", "George Orwell", 328);
        Libro libro4 = new Libro("El Principito", "Antoine de Saint-Exupéry", 96);
        Libro libro5 = new Libro("La Odisea", "Homero", 541);
        List<Libro> existencias = new ArrayList<>(List.of(libro1, libro2, libro3, libro4, libro5));
        Collections.sort(existencias);
        for (Libro l : existencias) {
            System.out.println("Titulo: " + l.getTitulo() + "\n Autor: " + l.getAutor() + "\n Páginas: " + l.getPaginas());
            System.out.println("-----------------------------------");
        }
    }
}
