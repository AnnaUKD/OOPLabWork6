public class Main {
    public static void main(String[] args) {

        Author author1 = new Author("Стівен", "Кінг", "21.09.1947");
        Author author2 = new Author("Джоан", "Роулінг", "31.07.1965");

        Book book1 = new Book("Воно", 1986, author1);
        Book book2 = new Book("Гаррі Поттер і філософський камінь", 1997, author2);
        EBook ebook1 = new EBook("Сяйво", 1977, author1, "PDF", 3.2);


        Department dept1 = new Department("Жахи");
        Department dept2 = new Department("Фентезі");


        dept1.addBook(book1);
        dept1.addBook(ebook1);
        dept2.addBook(book2);


        Library library = new Library("Центральна бібліотека", "вул. Шевченка, 1", 1950);
        library.addDepartment(dept1);
        library.addDepartment(dept2);


        System.out.println(library);
        for (Department d : library.getDepartments()) {
            System.out.println("  " + d);
            for (Book b : d.getBooks()) {
                System.out.println("    " + b);
            }
        }
    }
}