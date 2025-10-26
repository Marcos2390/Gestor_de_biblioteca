
public class Book {

    private String title;
    private String autor;
    private int year;

    public Book(String title, String autor, int year) {
        this.title = title;
        this.autor = autor;
        this.year = year;

    }

    public void setId(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setautor(String autor) {
        this.autor = autor;
    }

    public String getautor() {
        return autor;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getyear() {
        return year;
    }

    @Override
    public String toString() {
        return title + " " + autor + year;
    }

}
