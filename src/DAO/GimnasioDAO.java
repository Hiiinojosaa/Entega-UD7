package DAO;

import jakarta.persistence.*;
import model.Gimnasio; // Ajustado a tu estructura de carpetas
import model.Socio;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GimnasioDAO {
    private EntityManagerFactory emf;

    public GimnasioDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertarGimnasio(Gimnasio g) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(g);
        em.getTransaction().commit();
        em.close();
    }

    public void actualizarGimnasio(int id, String nombre, String ciudad, double cuota) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Gimnasio g = em.find(Gimnasio.class, id);
        if (g != null) {
            g.setNombre(nombre);
            g.setCiudad(ciudad);
            g.setCuotaMensual(cuota);
        }
        em.getTransaction().commit();
        em.close();
    }

    public void borrarGimnasio(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Gimnasio g = em.find(Gimnasio.class, id);
        if (g != null) em.remove(g);
        em.getTransaction().commit();
        em.close();
    }

    public List<Socio> obtenerSociosDeGimnasio(int id) {
        EntityManager em = emf.createEntityManager();
        Gimnasio g = em.find(Gimnasio.class, id);
        List<Socio> lista = g != null ? g.getSocios() : null;
        if (lista != null) lista.size();
        em.close();
        return lista;
    }

    // CORRECCIÓN DEL MAESTRO: Devolver Map en lugar de List
    public Map<String, Long> obtenerNumSociosPorGimnasio() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Object[]> q = em.createQuery(
                "SELECT g.nombre, COUNT(s) FROM Gimnasio g LEFT JOIN g.socios s GROUP BY g.nombre",
                Object[].class
        );
        List<Object[]> res = q.getResultList();

        Map<String, Long> mapa = new HashMap<>();
        for (Object[] fila : res) {
            mapa.put((String) fila[0], (Long) fila[1]);
        }

        em.close();
        return mapa;
    }

    public List<Gimnasio> obtenerGimnasiosPocosSocios() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Gimnasio> q = em.createQuery("SELECT g FROM Gimnasio g WHERE SIZE(g.socios) < 10", Gimnasio.class);
        List<Gimnasio> res = q.getResultList();
        em.close();
        return res;
    }

    public List<Gimnasio> obtenerTop5Caros() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Gimnasio> q = em.createQuery("SELECT g FROM Gimnasio g ORDER BY g.cuotaMensual DESC", Gimnasio.class);
        q.setMaxResults(5);
        List<Gimnasio> res = q.getResultList();
        em.close();
        return res;
    }

    public Gimnasio obtenerMasBaratoCiudad(String ciudad) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Gimnasio> q = em.createQuery("SELECT g FROM Gimnasio g WHERE g.ciudad = :c ORDER BY g.cuotaMensual ASC", Gimnasio.class);
        q.setParameter("c", ciudad);
        q.setMaxResults(1);
        Gimnasio g = q.getResultList().isEmpty() ? null : q.getSingleResult();
        em.close();
        return g;
    }
}