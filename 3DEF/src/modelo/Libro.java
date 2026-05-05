package modelo;

import jakarta.persistence.*;

@Entity
public class Libro {

    @Id
    @GeneratedValue
    private int id;

    private String titulo;
    private String autor;
    private String isbn;
    private int anyoPublicacion;
    private String genero;
    private double precio;
    private int ejemplaresDisponibles;
    private boolean esBestSeller;

    public Libro() {}

    public Libro(String titulo, String autor, String isbn,
                 int anyoPublicacion, String genero,
                 double precio, int ejemplaresDisponibles,
                 boolean esBestSeller) {

        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anyoPublicacion = anyoPublicacion;
        this.genero = genero;
        this.precio = precio;
        this.ejemplaresDisponibles = ejemplaresDisponibles;
        this.esBestSeller = esBestSeller;
    }

    public int getId() { return id; }

    public String toString() {
        return titulo + " | " + autor + " | " + precio + "€";
    }
}