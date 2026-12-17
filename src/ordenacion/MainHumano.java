package ordenacion;

import java.util.Objects;

public class MainHumano implements Comparable<MainHumano> {
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public MainHumano(String nombre, Double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    private String nombre;
    private Double salario;

    @Override
    public int compareTo(MainHumano other) {
        if (Objects.equals(other.salario, this.salario)){
            return this.nombre.compareTo(other.nombre);
        }
        return other.salario.compareTo(this.salario);
    }
}
