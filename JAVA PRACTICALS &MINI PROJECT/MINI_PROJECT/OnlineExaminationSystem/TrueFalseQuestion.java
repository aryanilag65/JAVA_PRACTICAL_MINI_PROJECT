public class TrueFalseQuestion extends Question {

    public TrueFalseQuestion(String questionText,
                             String correctAnswer) {

        super(questionText, correctAnswer);
    }

    @Override
    public boolean checkAnswer(String answer) {
        return correctAnswer.equalsIgnoreCase(answer);
    }
}