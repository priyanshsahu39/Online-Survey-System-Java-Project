import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Survey survey = new Survey();

        while (true) {
            System.out.println("\n===== ONLINE SURVEY SYSTEM =====");
            System.out.println("1. Create Survey");
            System.out.println("2. Attempt Survey");
            System.out.println("3. View Results");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Survey Title: ");
                    String title = sc.nextLine();
                    survey.setTitle(title);

                    System.out.print("Enter number of questions: ");
                    int qCount = sc.nextInt();
                    sc.nextLine();

                    for (int i = 1; i <= qCount; i++) {
                        System.out.println("\nEnter Question " + i + ":");
                        String qText = sc.nextLine();

                        String[] options = new String[4];
                        for (int j = 0; j < 4; j++) {
                            System.out.print("Option " + (j + 1) + ": ");
                            options[j] = sc.nextLine();
                        }

                        Question q = new Question(qText, options);
                        survey.addQuestion(q);
                    }

                    System.out.println("✅ Survey Created Successfully!");
                    break;

                case 2:
                    if (survey.getQuestions().isEmpty()) {
                        System.out.println("❌ No survey available!");
                        break;
                    }

                    System.out.println("\nSurvey: " + survey.getTitle());

                    for (Question q : survey.getQuestions()) {
                        System.out.println("\n" + q.getQuestionText());

                        String[] ops = q.getOptions();
                        for (int i = 0; i < ops.length; i++) {
                            System.out.println((i + 1) + ". " + ops[i]);
                        }

                        System.out.print("Enter your choice (1-4): ");
                        int ans = sc.nextInt();
                        q.addResponse(ans);
                    }

                    System.out.println("✅ Survey Submitted Successfully!");
                    break;

                case 3:
                    survey.showResults();
                    break;

                case 4:
                    System.out.println("Thank you for using Online Survey System!");
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid Choice!");
            }
        }
    }
}
# Online-Survey-System-Java-Project
