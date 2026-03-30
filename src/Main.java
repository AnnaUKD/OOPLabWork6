public class Main {
    public static void main(String[] args) {


        Author author1 = new Author("Стівен", "Кінг", "21.09.1947");
        Author author2 = new Author("Джоан", "Роулінг", "31.07.1965");


        Book book1 = new Book("Воно", 1986, author1);
        Book book2 = new Book("Гаррі Поттер і філософський камінь", 1997, author2);
        EBook ebook1 = new EBook("Сяйво", 1977, author1, "PDF", 3.2);
        DVD dvd1 = new DVD("Воно (фільм)", 2017, author1, "Blu-ray");
        AudioBook audio1 = new AudioBook("Сяйво (аудіо)", 2020, author1, 540);


        Department dept1 = new Department("Жахи");
        Department dept2 = new Department("Фентезі");

        dept1.addBook(book1);
        dept1.addBook(ebook1);
        dept1.addBook(dvd1);
        dept1.addBook(audio1);
        dept2.addBook(book2);


        Library library = new Library("Центральна бібліотека", "вул. Шевченка, 1", 1950);
        library.addDepartment(dept1);
        library.addDepartment(dept2);


        Reader student = new Student("Аня");
        Reader employee = new Employee("Олег");
        Reader guest = new Guest("Марія");

        library.addReader(student);
        library.addReader(employee);
        library.addReader(guest);


        System.out.println("\n--- Бібліотека ---");
        System.out.println(library);
        for (Department d : library.getDepartments()) {
            System.out.println("  " + d);
            for (Book b : d.getBooks()) {
                System.out.println("    " + b);
            }
        }


        System.out.println("\n--- Читачі беруть книги ---");
        student.borrowBook(book1, dept1);
        student.borrowBook(book2, dept2);
        guest.borrowBook(book1, dept1);
        student.showBorrowedBooks();
        guest.showBorrowedBooks();


        Magazine magazine = new Magazine("Фокус", 12, "01.03.2024");
        Newspaper newspaper = new Newspaper("Дзеркало тижня", 5, "15.03.2024");
        System.out.println("\n--- Періодика ---");
        System.out.println(magazine);
        System.out.println(newspaper);


        Rating rating = new Rating();
        rating.addRating(5, "Чудова книга!");
        rating.addRating(4, "Дуже цікаво");
        rating.addRating(3, "Непогано");
        System.out.println("\n--- Рейтинг книги \"Воно\" ---");
        System.out.println(rating);
    }
}