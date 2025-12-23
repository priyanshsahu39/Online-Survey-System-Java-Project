import java.util.HashMap;
import java.util.Map;

public class Question {

    private String questionText;
    private String[] options;
    private Map<Integer, Integer> responses = new HashMap<>();

    public Question(String questionText, String[] options) {
        this.questionText = questionText;
        this.options = options;

        for (int i = 1; i <= options.length; i++) {
            responses.put(i, 0);
        }
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public void addResponse(int option) {
        responses.put(option, responses.get(option) + 1);
    }

    public void displayResult() {
        System.out.println("\n" + questionText);
        for (int i = 1; i <= options.length; i++) {
            System.out.println(options[i - 1] + " → " + responses.get(i) + " votes");
        }
    }
}
