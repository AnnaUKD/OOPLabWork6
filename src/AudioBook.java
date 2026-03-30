public class AudioBook extends Book {
    private int durationMinutes;

    public AudioBook(String title, int year, Author author, int durationMinutes) {
        super(title, year, author);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public String toString() {
        return super.toString() + " [Аудіокнига, " + durationMinutes + " хв]";
    }
}