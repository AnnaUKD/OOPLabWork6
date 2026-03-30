import java.util.ArrayList;
import java.util.List;

public class Department {
    private String name;
    private List<Book> books = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Книгу додано до відділу \"" + name + "\"");
    }

    public void removeBook(Book book) {
        books.remove(book);
        System.out.println("Книгу видалено з відділу \"" + name + "\"");
    }

    public String getName() { return name; }
    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        return "Відділ: " + name + ", книг: " + books.size();
    }
}