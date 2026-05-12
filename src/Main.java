import jakarta.persistence.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Para ObjectDB, la ruta suele ser un archivo .odb
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("gimnasio.odb");

        GimnasioDAO gymDAO = new GimnasioDAO(emf);
        SocioDAO socioDAO = new SocioDAO(emf);

        //INSERCIONES DE PRUEBA
        gymDAO.insertarGimnasio(new Gimnasio("Iron Temple", "Madrid", 45.99));
        gymDAO.insertarGimnasio(new Gimnasio("Sparta Fitness", "Barcelona", 29.90));
        gymDAO.insertarGimnasio(new Gimnasio("Yoga & Flow", "Valencia", 60.00));
        gymDAO.insertarGimnasio(new Gimnasio("LowCost Gym", "Sevilla", 19.95));
        gymDAO.insertarGimnasio(new Gimnasio("Elite Performance", "Madrid", 85.00));
        gymDAO.insertarGimnasio(new Gimnasio("CrossFit Box 33", "Bilbao", 70.00));
        gymDAO.insertarGimnasio(new Gimnasio("Padel & Gym", "Málaga", 35.50));
        gymDAO.insertarGimnasio(new Gimnasio("Wellness Center", "Zaragoza", 55.00));
        gymDAO.insertarGimnasio(new Gimnasio("Heavy Metal Lifting", "Vigo", 25.00));
        gymDAO.insertarGimnasio(new Gimnasio("Zumba Party", "Alicante", 32.00));

        socioDAO.insertarSocio(new Socio("Ana García", 28, true));
        socioDAO.insertarSocio(new Socio("Carlos Pérez", 45, false));
        socioDAO.insertarSocio(new Socio("Lucía Fernández", 19, false));
        socioDAO.insertarSocio(new Socio("Marcos Ruiz", 34, true));
        socioDAO.insertarSocio(new Socio("Elena Sanz", 52, false));
        socioDAO.insertarSocio(new Socio("David León", 23, true));
        socioDAO.insertarSocio(new Socio("Sara Cano", 31, false));
        socioDAO.insertarSocio(new Socio("Roberto Gómez", 60, true));
        socioDAO.insertarSocio(new Socio("Irene Molina", 26, false));
        socioDAO.insertarSocio(new Socio("Javier Ortiz", 40, false));

        //Asignaciones
        socioDAO.asignarSocio(1, 1); socioDAO.asignarSocio(1, 3);
        socioDAO.asignarSocio(2, 2); socioDAO.asignarSocio(2, 4);
        socioDAO.asignarSocio(4, 1); socioDAO.asignarSocio(4, 5);

        //Test Actualización y Borrado
        Gimnasio tempG = new Gimnasio("Temp", "Borrar", 0.0);
        gymDAO.insertarGimnasio(tempG);
        gymDAO.actualizarGimnasio(tempG.getId(), "Cerrado", "Borrar", 0.0);
        gymDAO.borrarGimnasio(tempG.getId());

        //Test Asignar/Borrar Socio de Gym
        socioDAO.asignarSocio(10, 10);
        socioDAO.borrarSocioDeGimnasio(10, 10);

        //Consultas
        System.out.println("Media de edad: " + socioDAO.obtenerMediaEdad());
        System.out.println("Gimnasio más barato en Madrid: " + gymDAO.obtenerMasBaratoCiudad("Madrid").getNombre());

        List<Object[]> conteo = gymDAO.obtenerNumSociosPorGimnasio();
        for(Object[] fila : conteo) System.out.println(fila[0] + " tiene " + fila[1] + " socios.");

        emf.close();
    }
}