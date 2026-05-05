

import dao.LibroDAO;
import modelo.Libro;

public class Main {

    public static void main(String[] args) {

        LibroDAO dao = new LibroDAO();

        if (dao.numeroLibros() == 0) {

            dao.insertarLibro(new Libro("Cien años de soledad",
                    "Gabriel García Márquez",
                    "978-8437604947",
                    1967,"Novela",45.50,5,true));

            dao.insertarLibro(new Libro("Sapiens",
                    "Yuval Noah Harari",
                    "978-0062316097",
                    2011,"Ensayo",30.00,12,true));

            dao.insertarLibro(new Libro("El resplandor",
                    "Stephen King",
                    "978-0307743657",
                    1977,"Terror",22.00,2,false));

            dao.insertarLibro(new Libro("El principito",
                    "Antoine de Saint-Exupéry",
                    "978-0156012195",
                    1943,"Infantil",15.00,20,true));

            dao.insertarLibro(new Libro("La ciudad de los prodigios",
                    "Eduardo Mendoza",
                    "978-8432205552",
                    1986,"Novela",18.90,8,false));

            dao.insertarLibro(new Libro("It",
                    "Stephen King",
                    "978-1501142970",
                    1986,"Terror",35.00,4,true));

            dao.insertarLibro(new Libro("Breve historia del tiempo",
                    "Stephen Hawking",
                    "978-0553380163",
                    1988,"Ensayo",28.00,1,false));

            dao.insertarLibro(new Libro("Harry Potter y la piedra filosofal",
                    "J.K. Rowling",
                    "978-8478884451",
                    1997,"Infantil",40.00,15,true));

            dao.insertarLibro(new Libro("Patria",
                    "Fernando Aramburu",
                    "978-8490663196",
                    2016,"Novela",24.50,10,true));

            dao.insertarLibro(new Libro("El código Da Vinci",
                    "Dan Brown",
                    "978-0307474278",
                    2003,"Novela",12.00,25,true));
        }


        System.out.println("\n--- TODOS LOS LIBROS ---");
        dao.obtenerTodos().forEach(System.out::println);

        System.out.println("\n--- LIBRO ID 1 ---");
        System.out.println(dao.obtenerLibro(1));

        System.out.println("\n--- GENERO NOVELA ---");
        dao.librosGenero("Novela").forEach(System.out::println);

        System.out.println("\n--- MENOS DE 3 EJEMPLARES ---");
        dao.pocosEjemplares().forEach(System.out::println);

        System.out.println("\n--- PUBLICADOS DESDE 2000 ---");
        dao.desde2000().forEach(System.out::println);

        System.out.println("\n--- AUTOR CONTIENE 'King' ---");
        dao.autorContiene("King").forEach(System.out::println);

        System.out.println("\n--- 5 MAS CAROS ---");
        dao.cincoMasCaros().forEach(System.out::println);

        System.out.println("\n--- NUMERO TOTAL LIBROS ---");
        System.out.println(dao.numeroLibros());

        System.out.println("\n--- PRECIO MEDIO ---");
        System.out.println(dao.precioMedio());


        System.out.println("\n--- INSERTAR Y BORRAR PRUEBA ---");

        Libro prueba = new Libro(
                "Libro Temporal",
                "Autor Test",
                "0000",
                2024,
                "Test",
                10,
                1,
                false);

        dao.insertarLibro(prueba);

        System.out.println("Insertado libro temporal");

        dao.borrarLibro(prueba.getId());

        System.out.println("Libro temporal borrado");

        dao.cerrar();
    }
}