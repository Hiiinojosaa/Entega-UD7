import DAO.GimnasioDAO;
import DAO.SocioDAO;
import model.Gimnasio;
import model.Socio;
import jakarta.persistence.*;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // 1. Conexión a la base de datos ObjectDB
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("gimnasio.odb");
        GimnasioDAO gymDAO = new GimnasioDAO(emf);
        SocioDAO socioDAO = new SocioDAO(emf);

        System.out.println("--- INICIANDO LAS 19 FUNCIONES REQUERIDAS ---");

        // [1] Función: Insertar Gimnasio
        Gimnasio g1 = new Gimnasio("Iron Temple", "Madrid", 45.0);
        gymDAO.insertarGimnasio(g1);

        // [2] Función: Insertar Socio
        Socio s1 = new Socio("Ana García", 28, true);
        socioDAO.insertarSocio(s1);

        // [3] Función: Actualizar Gimnasio
        gymDAO.actualizarGimnasio(g1.getId(), "Iron Temple Pro", "Madrid", 50.0);

        // [4] Función: Actualizar Socio
        socioDAO.actualizarSocio(s1.getId(), "Ana G. Pro", 29, true);

        // [5] Función: Asignar Socio a Gimnasio (Crear relación)
        socioDAO.asignarSocio(s1.getId(), g1.getId());

        // [6] Función: Obtener Socios de un Gimnasio específico
        List<Socio> sociosEnGym = gymDAO.obtenerSociosDeGimnasio(g1.getId());
        System.out.println("Socios del gym: " + sociosEnGym);

        // [7] Función: Obtener Gimnasios de un Socio específico
        List<Gimnasio> gymsDelSocio = socioDAO.obtenerGimnasiosDeSocio(s1.getId());
        System.out.println("Gimnasios del socio: " + gymsDelSocio);

        // [8] Función: Calcular Media de Edad de todos los socios
        Double media = socioDAO.obtenerMediaEdad();
        System.out.println("Media de edad global: " + media);

        // [9] Función: Obtener número de socios por gimnasio (CORRECCIÓN: Devuelve Map)
        Map<String, Long> estadisticas = gymDAO.obtenerNumSociosPorGimnasio();
        System.out.println("Estadísticas (Map): " + estadisticas);

        // [10] Función: Obtener Gimnasios con pocos socios (< 10)
        List<Gimnasio> pocosSocios = gymDAO.obtenerGimnasiosPocosSocios();
        System.out.println("Gyms casi vacíos: " + pocosSocios);

        // [11] Función: Obtener Top 5 Gimnasios más caros
        List<Gimnasio> topCaros = gymDAO.obtenerTop5Caros();
        System.out.println("Top 5 caros: " + topCaros);

        // [12] Función: Obtener Gimnasio más barato de una ciudad
        Gimnasio barato = gymDAO.obtenerMasBaratoCiudad("Madrid");
        System.out.println("Más barato en Madrid: " + (barato != null ? barato.getNombre() : "N/A"));

        // [13] Función: Obtener Socios que no están en ningún gimnasio
        List<Socio> huerfanos = socioDAO.obtenerSociosSinGimnasio();
        System.out.println("Socios sin gym: " + huerfanos);

        // [14] Función: Borrar Socio de un Gimnasio (Quitar relación)
        socioDAO.borrarSocioDeGimnasio(s1.getId(), g1.getId());
        System.out.println("Relación borrada correctamente.");

        // Preparación para funciones de borrado [15, 16]
        Gimnasio gTemp = new Gimnasio("Temporal", "Test", 0.0);
        gymDAO.insertarGimnasio(gTemp); // [15] Función: Insertar temporal
        Socio sTemp = new Socio("Socio Temporal", 20, false);
        socioDAO.insertarSocio(sTemp); // [16] Función: Insertar temporal

        // [17] Función: Borrar un Gimnasio por ID
        gymDAO.borrarGimnasio(gTemp.getId());

        // [18] Función: Borrar un Socio por ID
        socioDAO.borrarSocio(sTemp.getId());

        // [19] Función: Desvincular Socio desde GimnasioDAO (Método adicional)
        gymDAO.desvincularSocioDeGimnasio(g1.getId(), s1.getId());

        System.out.println("--- TODAS LAS FUNCIONES (19) EJECUTADAS CON ÉXITO ---");

        emf.close();
    }
}