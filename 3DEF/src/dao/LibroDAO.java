package dao;

import jakarta.persistence.*;
import modelo.Libro;

import java.util.List;

public class LibroDAO {

    private EntityManagerFactory emf;

    public LibroDAO() {


        emf = Persistence.createEntityManagerFactory("objectdb:libros.odb");
    }

    private EntityManager em() {
        return emf.createEntityManager();
    }


    public void insertarLibro(Libro libro) {

        EntityManager em = em();

        em.getTransaction().begin();
        em.persist(libro);
        em.getTransaction().commit();

        em.close();
    }


    public void borrarLibro(int id) {

        EntityManager em = em();

        em.getTransaction().begin();

        Libro l = em.find(Libro.class, id);
        if (l != null)
            em.remove(l);

        em.getTransaction().commit();
        em.close();
    }


    public Libro obtenerLibro(int id) {

        EntityManager em = em();
        Libro l = em.find(Libro.class, id);
        em.close();
        return l;
    }


    public List<Libro> obtenerTodos() {

        EntityManager em = em();

        List<Libro> lista =
                em.createQuery("SELECT l FROM Libro l", Libro.class)
                        .getResultList();

        em.close();
        return lista;
    }


    public List<Libro> librosGenero(String genero) {

        EntityManager em = em();

        List<Libro> lista =
                em.createQuery(
                                "SELECT l FROM Libro l WHERE l.genero = :g",
                                Libro.class)
                        .setParameter("g", genero)
                        .getResultList();

        em.close();
        return lista;
    }

    public List<Libro> pocosEjemplares() {

        EntityManager em = em();

        List<Libro> lista =
                em.createQuery(
                                "SELECT l FROM Libro l WHERE l.ejemplaresDisponibles < 3",
                                Libro.class)
                        .getResultList();

        em.close();
        return lista;
    }


    public List<Libro> desde2000() {

        EntityManager em = em();

        List<Libro> lista =
                em.createQuery(
                                "SELECT l FROM Libro l WHERE l.anyoPublicacion >= 2000",
                                Libro.class)
                        .getResultList();

        em.close();
        return lista;
    }

    public List<Libro> autorContiene(String texto) {

        EntityManager em = em();

        List<Libro> lista =
                em.createQuery(
                                "SELECT l FROM Libro l WHERE l.autor LIKE :a",
                                Libro.class)
                        .setParameter("a", "%" + texto + "%")
                        .getResultList();

        em.close();
        return lista;
    }


    public List<Libro> cincoMasCaros() {

        EntityManager em = em();

        List<Libro> lista =
                em.createQuery(
                                "SELECT l FROM Libro l ORDER BY l.precio DESC",
                                Libro.class)
                        .setMaxResults(5)
                        .getResultList();

        em.close();
        return lista;
    }


    public Long numeroLibros() {

        EntityManager em = em();

        Long total =
                em.createQuery(
                                "SELECT COUNT(l) FROM Libro l",
                                Long.class)
                        .getSingleResult();

        em.close();
        return total;
    }


    public Double precioMedio() {

        EntityManager em = em();

        Double media =
                em.createQuery(
                                "SELECT AVG(l.precio) FROM Libro l",
                                Double.class)
                        .getSingleResult();

        em.close();
        return media;
    }

    public void cerrar() {
        emf.close();
    }
}