public class DVD extends Book {
    private String dvdFormat;

    public DVD(String title, int year, Author author, String dvdFormat) {
        super(title, year, author);
        this.dvdFormat = dvdFormat;
    }

    public String getDvdFormat() {
        return dvdFormat;
    }

    @Override
    public String toString() {
        return super.toString() + " [DVD, формат: " + dvdFormat + "]";
    }
}