abstract class Question {
    private final String questionText;
    private final int maximumMarks;

    Question(String questionText, int maximumMarks) {
        this.questionText = questionText;
        this.maximumMarks = maximumMarks;
    }

    abstract int evaluateAnswer(String answer);

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum marks: " + maximumMarks);
    }

    int getMaximumMarks() {
        return maximumMarks;
    }
}

class MultipleChoiceQuestion extends Question {
    private final String correctOption;

    MultipleChoiceQuestion(String text, int marks, String correctOption) {
        super(text, marks);
        this.correctOption = correctOption;
    }

    @Override
    int evaluateAnswer(String answer) {
        return correctOption.equalsIgnoreCase(answer.trim()) ? getMaximumMarks() : 0;
    }
}

class DescriptiveQuestion extends Question {
    private final String expectedKeyword;

    DescriptiveQuestion(String text, int marks, String expectedKeyword) {
        super(text, marks);
        this.expectedKeyword = expectedKeyword;
    }

    @Override
    int evaluateAnswer(String answer) {
        return answer.toLowerCase().contains(expectedKeyword.toLowerCase())
                ? getMaximumMarks() : 0;
    }
}

public class OnlineExaminationPlatform {
    public static void main(String[] args) {
        Question mcq = new MultipleChoiceQuestion(
                "Which language is used for Android development? (A) Java (B) HTML", 2, "A");
        Question descriptive = new DescriptiveQuestion(
                "Explain encapsulation in Java.", 5, "data");

        mcq.displayQuestion();
        System.out.println("Marks awarded: " + mcq.evaluateAnswer("A"));

        System.out.println();
        descriptive.displayQuestion();
        System.out.println("Marks awarded: "
                + descriptive.evaluateAnswer("Encapsulation wraps data and methods together."));
    }
}
