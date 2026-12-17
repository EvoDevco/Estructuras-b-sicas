package ordenacion;
import java.util.*;

public class Exclusivos {
    public static void main(String[] args) {
        MainJuegos juego1 = new MainJuegos("The Legend of Zelda: Breath of the Wild", "Aventura", "Nintendo", 2017);
        MainJuegos juego2 = new MainJuegos("The Witcher 3: Wild Hunt", "RPG", "CD Projekt Red", 2015);
        MainJuegos juego3 = new MainJuegos("Red Dead Redemption 2", "Acción/Aventura", "Rockstar Games", 2018);
        List<MainJuegos> Exclusivos = new ArrayList<>(List.of(juego1,juego2,juego3));
        for (MainJuegos j : Exclusivos) {
            System.out.println("Nombre: " + j.getNombre() + "\n Genero: " + j.getGenero() + "\n Desarrollador: " + j.getDesarollador() + "\n Año de lanzamiento: " + j.getAño_lanzamiento());
            System.out.println("-----------------------------------");
        }
    }
}
