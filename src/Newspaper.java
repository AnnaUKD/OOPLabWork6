public class Newspaper {
    private String title;
    private int issueNumber;
    private String date;

    public Newspaper(String title, int issueNumber, String date) {
        this.title = title;
        this.issueNumber = issueNumber;
        this.date = date;
    }

    public String getTitle() {
        return title;
    }
    public int getIssueNumber() {
        return issueNumber;
    }
    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Газета \"" + title + "\", №" + issueNumber + ", " + date;
    }
}