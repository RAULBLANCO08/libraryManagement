package es.ing.tomillo.library.model;

import java.util.Objects;
public class Book {
//private hace que la variable sea privada
//String guarda texto
private String title;

        private String autor;

        private String isbn;

        public boolean isDisponible;

        public Book(String title, String autor, String isbn) {
            this.title = title;
            this.autor = autor;
            this.isbn = isbn;
            this.isDisponible = true;
//el this es como señalar al objeto actual en este caso señala a (titulo, autor, isbn, disponible) a continuacion del = asigna un valor

        }

        // public String getTitle() Crea un metodo, que es un metodo? un codigo reutilizable.
// return devuelve un valor el que se escribe a continuacion, en este caso titulo, autor, isbn.
        public String getTitle() {
            return title;


        }

        public String getAuthor() {
            return autor;
        }

        public String getIsbn() {
            return isbn;

        }

        //void "este metodo no hace nada"
        public void setTitle(String titulo) {
            this.title = titulo;
        }


        public void setAutor(String autor) {
            this.autor = autor;
        }


        public void setIsbn(String isbn) {
            this.isbn = isbn;
        }

        public void setDisponible(boolean disponible) {
            this.isDisponible = disponible;
        }

        @Override
        public String toString() {
            return "Book{title='" + title + "', autor='" + autor + "', isbn='" + isbn + "', disponible=" + isDisponible + "}";


        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Book book)) return false;
            return Objects.equals(isbn, book.isbn);
        }

        @Override
        public int hashCode() {
            return Objects.hash(isbn);

        }


    public boolean isDisponible() {
    return (isDisponible);
        }
}
