
abstract class Question {

    String questionText;
    final int marks;

    Question(String questionText, int marks) {
        this.questionText = questionText;
        this.marks = marks;
    }

    abstract void evaluateAnswer();

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + marks);
    }
}

class MCQ extends Question {

    String correctAnswer;
    String studentAnswer;

    MCQ(String questionText, int marks,
        String correctAnswer, String studentAnswer) {

        super(questionText, marks);
        this.correctAnswer = correctAnswer;
        this.studentAnswer = studentAnswer;
    }

    @Override
    void evaluateAnswer() {
        if (correctAnswer.equalsIgnoreCase(studentAnswer)) {
            System.out.println("Correct Answer");
            System.out.println("Marks Obtained: " + marks);
        } else {
            System.out.println("Wrong Answer");
            System.out.println("Marks Obtained: 0");
        }
    }
}

class DescriptiveQuestion extends Question {

    int awardedMarks;

    DescriptiveQuestion(String questionText, int marks,
                        int awardedMarks) {

        super(questionText, marks);
        this.awardedMarks = awardedMarks;
    }

    @Override
    void evaluateAnswer() {
        if (awardedMarks >= 0 && awardedMarks <= marks) {
            System.out.println("Descriptive Answer Evaluated");
            System.out.println("Marks Obtained: " + awardedMarks);
        } else {
            System.out.println("Invalid Marks");
        }
    }
}

public class OnlineExam {
    public static void main(String[] args) {

        MCQ m = new MCQ("Java is a programming language?",
                        5, "Yes", "Yes");

        DescriptiveQuestion d =
            new DescriptiveQuestion("Explain Java OOP Concepts",
                                    10, 8);

        System.out.println("MCQ Details");
        m.displayQuestion();
        m.evaluateAnswer();

        System.out.println();

        System.out.println("Descriptive Question Details");
        d.displayQuestion();
        d.evaluateAnswer();
    }
}
