package ordenacion;

public class MainJuegos {
    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getDesarollador() {
        return desarollador;
    }

    public void setDesarollador(String desarollador) {
        this.desarollador = desarollador;
    }

    public Integer getAño_lanzamiento() {
        return año_lanzamiento;
    }

    public void setAño_lanzamiento(Integer año_lanzamiento) {
        this.año_lanzamiento = año_lanzamiento;
    }

    private String genero;
    private String desarollador;
    private Integer año_lanzamiento;

    public MainJuegos(String nombre, String genero, String desarollador, Integer año_lanzamiento) {
        this.nombre = nombre;
        this.genero = genero;
        this.desarollador = desarollador;
        this.año_lanzamiento = año_lanzamiento;
    }
}
