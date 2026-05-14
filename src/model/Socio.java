package model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombreCompleto;
    private int edad;
    private boolean vip;

    // Relación Muchos a Muchos: mappedBy indica que el dueño de la relación es el campo 'socios' en Gimnasio
    @ManyToMany(mappedBy = "socios")
    private List<Gimnasio> gimnasios = new ArrayList<>();

    // Constructor vacío obligatorio para JPA/Hibernate
    public Socio() {}

    // Constructor con parámetros para facilitar las inserciones en el Main
    public Socio(String nombreCompleto, int edad, boolean vip) {
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.vip = vip;
    }

    // --- GETTERS Y SETTERS ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public boolean isVip() { return vip; }
    public void setVip(boolean vip) { this.vip = vip; }

    public List<Gimnasio> getGimnasios() { return gimnasios; }
    public void setGimnasios(List<Gimnasio> gimnasios) { this.gimnasios = gimnasios; }

    // --- MÉTODO TOSTRING (Corrección del maestro) ---
    // Permite que al hacer System.out.println(socio) se vean los datos y no la dirección de memoria
    @Override
    public String toString() {
        return "Socio{" +
                "id=" + id +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", edad=" + edad +
                ", vip=" + vip +
                '}';
    }
}