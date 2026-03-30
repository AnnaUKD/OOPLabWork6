import java.util.ArrayList;
import java.util.List;

public class Rating {
    private List<Integer> scores = new ArrayList<>();
    private List<String> reviews = new ArrayList<>();

    public void addRating(int score, String review) {
        scores.add(score);
        reviews.add(review);
        System.out.println("Відгук додано: " + review + " (оцінка: " + score + ")");
    }

    public double getAverage() {
        if (scores.isEmpty()) return 0;
        int sum = 0;
        for (int s : scores) sum += s;
        return (double) sum / scores.size();
    }

    @Override
    public String toString() {
        return "Середній рейтинг: " + getAverage() + " (" + scores.size() + " відгуків)";
    }
}