import DAO.GimnasioDAO;
import DAO.SocioDAO;
import model.Gimnasio; // IMPORTANTE: Importar tus modelos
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

        System.out.println("--- INICIANDO EJECUCIÓN DE MÉTODOS ---");

        // 2. Inserciones (Gimnasios y Socios)
        gymDAO.insertarGimnasio(new Gimnasio("Iron Temple", "Madrid", 45.99));
        gymDAO.insertarGimnasio(new Gimnasio("Sparta Fitness", "Barcelona", 29.90));
        gymDAO.insertarGimnasio(new Gimnasio("Yoga & Flow", "Valencia", 60.00));
        gymDAO.insertarGimnasio(new Gimnasio("LowCost Gym", "Sevilla", 19.95));
        gymDAO.insertarGimnasio(new Gimnasio("Elite Performance", "Madrid", 85.00));

        socioDAO.insertarSocio(new Socio("Ana García", 28, true));
        socioDAO.insertarSocio(new Socio("Carlos Pérez", 45, false));
        socioDAO.insertarSocio(new Socio("Lucía Fernández", 19, false));

        // 3. Asignación de Socios a Gimnasios
        socioDAO.asignarSocio(1, 1);
        socioDAO.asignarSocio(1, 3);
        socioDAO.asignarSocio(2, 2);

        // 4. Test de Actualización
        gymDAO.actualizarGimnasio(1, "Iron Temple Premium", "Madrid", 55.00);

        // 5. Consulta: Media de edad de los socios
        System.out.println("1. Media de edad: " + socioDAO.obtenerMediaEdad());

        // 6. Consulta: Gimnasio más barato en Madrid
        Gimnasio barato = gymDAO.obtenerMasBaratoCiudad("Madrid");
        if (barato != null) {
            System.out.println("2. Gimnasio más barato en Madrid: " + barato.getNombre());
        }

        // 7. CORRECCIÓN CLAVE: Obtener número de socios por gimnasio (Usando el Map)
        System.out.println("3. Conteo de socios por gimnasio:");
        Map<String, Long> conteo = gymDAO.obtenerNumSociosPorGimnasio();
        conteo.forEach((nombre, total) -> {
            System.out.println("   - " + nombre + ": " + total + " socios.");
        });

        // 8. Consulta: Top 5 gimnasios más caros
        List<Gimnasio> caros = gymDAO.obtenerTop5Caros();
        System.out.println("4. Top 5 gimnasios caros: " + caros);

        // 9. Borrado de un gimnasio (creamos uno temporal para borrarlo)
        Gimnasio tempG = new Gimnasio("Gym Temporal", "Borrar", 10.0);
        gymDAO.insertarGimnasio(tempG);
        gymDAO.borrarGimnasio(tempG.getId());
        System.out.println("5. Borrado de prueba ejecutado.");

        // Cerramos la conexión
        emf.close();
        System.out.println("--- PROCESO FINALIZADO ---");
    }
}