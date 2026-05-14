package DAO;

import jakarta.persistence.*;
import model.Socio;
import model.Gimnasio;
import java.util.List;

public class SocioDAO {
    private EntityManagerFactory emf;

    public SocioDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertarSocio(Socio s) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(s);
        em.getTransaction().commit();
        em.close();
    }

    public void actualizarSocio(int id, String nombre, int edad, boolean vip) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Socio s = em.find(Socio.class, id);
        if (s != null) {
            s.setNombreCompleto(nombre);
            s.setEdad(edad);
            s.setVip(vip);
        }
        em.getTransaction().commit();
        em.close();
    }

    public void borrarSocio(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Socio s = em.find(Socio.class, id);
        if (s != null) em.remove(s);
        em.getTransaction().commit();
        em.close();
    }

    public void asignarSocio(int idSocio, int idGimnasio) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Socio s = em.find(Socio.class, idSocio);
        Gimnasio g = em.find(Gimnasio.class, idGimnasio);
        if (s != null && g != null) {
            g.getSocios().add(s);
            s.getGimnasios().add(g);
        }
        em.getTransaction().commit();
        em.close();
    }

    // ESTA ES LA FUNCIÓN QUE TE DA ERROR EN EL MAIN
    public void borrarSocioDeGimnasio(int idSocio, int idGimnasio) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Socio s = em.find(Socio.class, idSocio);
        Gimnasio g = em.find(Gimnasio.class, idGimnasio);
        if (s != null && g != null) {
            g.getSocios().remove(s);
            s.getGimnasios().remove(g);
        }
        em.getTransaction().commit();
        em.close();
    }

    public List<Gimnasio> obtenerGimnasiosDeSocio(int id) {
        EntityManager em = emf.createEntityManager();
        Socio s = em.find(Socio.class, id);
        List<Gimnasio> lista = s != null ? s.getGimnasios() : null;
        if (lista != null) lista.size();
        em.close();
        return lista;
    }

    public Double obtenerMediaEdad() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Double> q = em.createQuery("SELECT AVG(s.edad) FROM Socio s", Double.class);
        Double media = q.getSingleResult();
        em.close();
        return media;
    }

    public List<Socio> obtenerSociosSinGimnasio() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Socio> q = em.createQuery("SELECT s FROM Socio s WHERE s.gimnasios IS EMPTY", Socio.class);
        List<Socio> res = q.getResultList();
        em.close();
        return res;
    }
}