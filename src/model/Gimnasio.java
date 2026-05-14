package model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Gimnasio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private String ciudad;
    private double cuotaMensual;

    @ManyToMany
    private List<Socio> socios = new ArrayList<>();

    // Constructor vacío obligatorio para JPA
    public Gimnasio() {}

    public Gimnasio(String nombre, String ciudad, double cuotaMensual) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.cuotaMensual = cuotaMensual;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public double getCuotaMensual() { return cuotaMensual; }
    public void setCuotaMensual(double cuotaMensual) { this.cuotaMensual = cuotaMensual; }
    public List<Socio> getSocios() { return socios; }
    public void setSocios(List<Socio> socios) { this.socios = socios; }

    // 2. Corrección: Añadir toString para visualizar los datos (POJO completo)
    @Override
    public String toString() {
        return "Gimnasio{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", cuotaMensual=" + cuotaMensual +
                '}';
    }
}