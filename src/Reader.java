import java.util.ArrayList;
import java.util.List;

public abstract class Reader {
    protected String name;
    protected List<Book> borrowedBooks = new ArrayList<>();

    public Reader(String name) {
        this.name = name;
    }

    public abstract int getMaxBooks();
    public abstract int getLoanDays();

    public void borrowBook(Book book, Department department) {
        if (borrowedBooks.size() >= getMaxBooks()) {
            System.out.println(name + " не може взяти більше книг! Ліміт: " + getMaxBooks());
            return;
        }
        if (!department.getBooks().contains(book)) {
            System.out.println("Книга \"" + book.getTitle() + "\" недоступна у відділі!");
            return;
        }
        department.removeBook(book);
        borrowedBooks.add(book);
        System.out.println(name + " взяв(ла) книгу: " + book.getTitle());
    }

    public void showBorrowedBooks() {
        if (borrowedBooks.isEmpty()) {
            System.out.println(name + " не має взятих книг.");
            return;
        }
        System.out.println(name + " взяв(ла) книги:");
        for (Book b : borrowedBooks) {
            System.out.println("  - " + b.getTitle());
        }
    }

    @Override
    public String toString() {
        return name + " (макс. книг: " + getMaxBooks() + ", днів: " + getLoanDays() + ")";
    }
}