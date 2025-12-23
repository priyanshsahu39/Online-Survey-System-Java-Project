import java.util.ArrayList;
import java.util.List;

public class Survey {

    private String title;
    private List<Question> questions = new ArrayList<>();

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void addQuestion(Question q) {
        questions.add(q);
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void showResults() {
        if (questions.isEmpty()) {
            System.out.println("❌ No results to show!");
            return;
        }

        System.out.println("\n===== SURVEY RESULTS =====");
        for (Question q : questions) {
            q.displayResult();
        }
    }
}
