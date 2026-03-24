public class EBook extends Book {
    private String fileFormat;
    private double sizeMB;

    public EBook(String title, int year, Author author, String fileFormat, double sizeMB) {
        super(title, year, author);
        this.fileFormat = fileFormat;
        this.sizeMB = sizeMB;
    }

    public String getFileFormat() {
        return fileFormat;
    }
    public double getSizeMB() {
        return sizeMB;
    }

    @Override
    public String toString() {
        return super.toString() + " [" + fileFormat + ", " + sizeMB + " MB]";
    }
}