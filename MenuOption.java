

/*public Enum Menuoption {
    add_book (1, "Agegar libro"),
    remove_book (2, "Eliminar libro"),
    show_all_books (3, "Mostrar todos los libros"),
    rmove_old_books (4, "Eliminar libros antiguos"),
    exit (5, "Salir");
}

private final int code;
private final String description;

menu option(int code,String descripcion) {
    super(title,autor,year);
    this.code=code;
    this.descripcion=descripcion;
}/* */
//package enums;
public enum MenuOption {
    ADD_BOOK(1, "Agregar libro"),
    SHOW_ALL_BOOKS(2, "Mostrar todos los libros"),
    REMOVE_BOOK(3, "Eliminar libro por título"),
    REMOVE_OLD_BOOKS(4, "Eliminar libros anteriores al año"),
    SEARCH_BY_AUTHOR(5, "Buscar libros por autor"),
    EXIT(0, "Salir");

    private final int code;
    private final String description;

    MenuOption(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static MenuOption fromCode(int code) {
        for (MenuOption option : MenuOption.values()) {
            if (option.getCode() == code) return option;
        }
        return null;
    }

    public static void printMenu() {
        System.out.println("\n--- Biblioteca ---");
        for (MenuOption option : MenuOption.values()) {
            System.out.println(option.code + ". " + option.description);
        }
        System.out.print("Seleccione una opción: ");
    }
}


