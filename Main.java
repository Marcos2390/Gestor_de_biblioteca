
//import models.Book;
import java.util.ArrayList;
import java.util.Scanner;
//import enums.MenuOption;
//import Biblioteca.enums.MenuOption;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        MenuOption option = null;

        do {
            try {
                MenuOption.printMenu();
                int input = scanner.nextInt();
                scanner.nextLine();
                option = MenuOption.fromCode(input);

                if (option == null) {
                    System.out.println("Opción inválida. Intente nuevamente.");
                    continue;
                }

                switch (option) {
                    case ADD_BOOK:
                        System.out.print("Título: ");
                        String title = scanner.nextLine();
                        System.out.print("Autor: ");
                        String author = scanner.nextLine();
                        System.out.print("Año de publicación: ");
                        int year = scanner.nextInt();
                        scanner.nextLine();
                        library.addBook(new Book(title, author, year));
                        break;

                    case SHOW_ALL_BOOKS:
                        library.showAllBooks();
                        break;

                    case REMOVE_BOOK:
                        System.out.print("Título del libro a eliminar: ");
                        String removeTitle = scanner.nextLine();
                        library.removeBook(removeTitle);
                        break;

                    case REMOVE_OLD_BOOKS:
                        System.out.print("Eliminar libros anteriores al año: ");
                        int yearLimit = scanner.nextInt();
                        scanner.nextLine();
                        library.removeOldBooks(yearLimit);
                        break;

                    case SEARCH_BY_AUTHOR:
                        System.out.print("Ingrese nombre del autor: ");
                        String authorQuery = scanner.nextLine();
                        library.searchByAuthor(authorQuery);
                        break;

                    case EXIT:
                        System.out.println("Saliendo del programa...");
                        break;
                }

            } catch (Exception e) {
                System.out.println("Error: entrada inválida, intente de nuevo.");
                scanner.nextLine();
            }

        } while (option != MenuOption.EXIT);

        scanner.close();
    }
}