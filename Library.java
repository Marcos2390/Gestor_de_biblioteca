
import java.util.ArrayList;
import java.util.List;

//import Biblioteca.models.Book;

import java.util.Iterator;

public class Library {
    private List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void removeBook(String title) {
        Boolean removed = books.removeIf(book -> book.getTitle().equalsIgnoreCase(title)); // El método removeIf() es
                                                                                           // una función muy útil
                                                                                           // introducida en Java 8 que
                                                                                           // permite eliminar elementos
                                                                                           // de una colección (como una
                                                                                           // List, Set, etc.) de forma
                                                                                           // automática y segura,
                                                                                           // usando una condición
                                                                                           // (llamada predicado).
        if (removed) {
            System.out.println("Book removed: " + title);
        } else {
            System.out.println("Book not found: " + title);
        }
    }

    public void showallbooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            System.out.println("Books in the library: ");
            for (Book book : books) {
                System.out.println(book.toString());

            }
        }
    }

    public void removeOldBooks(int yearLimit) {
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getyear() < yearLimit) {
                System.out.println("Removing old book: " + book.getyear());
                iterator.remove();
            }
        }
    }

    public void searchByAuthor(String authorQuery) {
        boolean found = false;
        for (Book book : books) {
            if (book.getautor().toLowerCase().contains(authorQuery.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No se encontraron libros del autor: " + authorQuery);
        }
    }

    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            System.out.println("Books in the library: ");
            for (Book book : books) {
                System.out.println(book.toString());
            }
        }
    }

}

// private String [] Menuoption;
// public Library( String[] Menuoption){
// this.Menuoption= Menuoption;
// }
