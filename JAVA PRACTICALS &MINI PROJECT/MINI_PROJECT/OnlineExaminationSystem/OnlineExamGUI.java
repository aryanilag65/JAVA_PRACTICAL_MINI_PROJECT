import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class OnlineExamGUI extends JFrame {
    private final String studentName;
    private final Question[] questions;
    private int currentQuestion = 0;
    private int score = 0;
    private String selectedAnswer;

    private JLabel questionNumberLabel;
    private JLabel questionLabel;
    private JPanel optionsPanel;
    private ButtonGroup answerGroup;
    private JButton nextButton;

    public OnlineExamGUI(String studentName) {
        this.studentName = studentName;
        questions = new Question[] {
            new MCQQuestion("Which language is used for Android development?", new String[]{"Java", "HTML", "CSS", "SQL"}, "Java"),
            new TrueFalseQuestion("Java supports multiple inheritance using classes.", "False"),
            new MCQQuestion("Which keyword is used to inherit a class in Java?", new String[]{"implements", "extends", "import", "this"}, "extends"),
            new TrueFalseQuestion("Java is an object-oriented programming language.", "True"),
            new MCQQuestion("Which method is the entry point of a Java program?", new String[]{"start()", "run()", "main()", "init()"}, "main()")
        };
        setTitle("Online Examination System");
        setSize(600, 440);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        showQuestionScreen();
        setVisible(true);
    }

    private void showQuestionScreen() {
        JPanel main = new JPanel(new BorderLayout(10, 15));
        main.setBorder(new EmptyBorder(22, 28, 22, 28));
        main.setBackground(Color.WHITE);

        JPanel header = new JPanel(new GridLayout(0, 1, 4, 4));
        header.setBackground(Color.WHITE);
        JLabel title = new JLabel("Online Examination System");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        JLabel student = new JLabel("Student: " + studentName);
        student.setFont(new Font("Arial", Font.PLAIN, 14));
        questionNumberLabel = new JLabel();
        questionNumberLabel.setFont(new Font("Arial", Font.BOLD, 14));
        header.add(title);
        header.add(student);
        header.add(questionNumberLabel);

        JPanel center = new JPanel(new BorderLayout(8, 15));
        center.setBackground(Color.WHITE);
        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 17));
        optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        optionsPanel.setBackground(Color.WHITE);
        center.add(questionLabel, BorderLayout.NORTH);
        center.add(optionsPanel, BorderLayout.CENTER);

        nextButton = new JButton("Next Question");
        nextButton.addActionListener(e -> nextQuestion());
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(Color.WHITE);
        bottom.add(nextButton);

        main.add(header, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);
        main.add(bottom, BorderLayout.SOUTH);
        setContentPane(main);
        displayQuestion();
    }

    private void displayQuestion() {
        Question q = questions[currentQuestion];
        selectedAnswer = null;
        questionNumberLabel.setText("Question " + (currentQuestion + 1) + " of " + questions.length);
        questionLabel.setText("<html><body style='width:500px'>" + q.getQuestionText() + "</body></html>");
        optionsPanel.removeAll();
        answerGroup = new ButtonGroup();
        String[] options = q instanceof MCQQuestion
                ? ((MCQQuestion) q).getOptions() : new String[]{"True", "False"};
        for (String option : options) {
            JRadioButton radio = new JRadioButton(option);
            radio.setFont(new Font("Arial", Font.PLAIN, 15));
            radio.setBackground(Color.WHITE);
            radio.addActionListener(e -> selectedAnswer = option);
            answerGroup.add(radio);
            optionsPanel.add(radio);
            optionsPanel.add(Box.createVerticalStrut(8));
        }
        nextButton.setText(currentQuestion == questions.length - 1 ? "Submit Exam" : "Next Question");
        optionsPanel.revalidate();
        optionsPanel.repaint();
    }

    private void nextQuestion() {
        if (selectedAnswer == null) {
            JOptionPane.showMessageDialog(this, "Please select an answer.");
            return;
        }
        if (questions[currentQuestion].checkAnswer(selectedAnswer)) score++;
        currentQuestion++;
        if (currentQuestion < questions.length) displayQuestion();
        else showResult();
    }

    private void showResult() {
        double percentage = score * 100.0 / questions.length;
        JPanel result = new JPanel();
        result.setLayout(new BoxLayout(result, BoxLayout.Y_AXIS));
        result.setBorder(new EmptyBorder(35, 40, 35, 40));
        result.setBackground(Color.WHITE);

        JLabel heading = new JLabel("Examination Completed");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        JLabel name = new JLabel("Student: " + studentName);
        JLabel marks = new JLabel("Your Score: " + score + " / " + questions.length);
        JLabel percent = new JLabel(String.format("Percentage: %.1f%%", percentage));
        JLabel status = new JLabel(percentage >= 40 ? "Result: Pass" : "Result: Fail");
        marks.setFont(new Font("Arial", Font.BOLD, 18));
        percent.setFont(new Font("Arial", Font.PLAIN, 16));
        status.setFont(new Font("Arial", Font.BOLD, 16));
        JButton retake = new JButton("Retake Exam");
        retake.addActionListener(e -> {
            currentQuestion = 0;
            score = 0;
            showQuestionScreen();
        });
        JButton exit = new JButton("Exit");
        exit.addActionListener(e -> System.exit(0));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.setBackground(Color.WHITE);
        buttons.add(retake);
        buttons.add(exit);

        result.add(heading);
        result.add(Box.createVerticalStrut(18));
        result.add(name);
        result.add(Box.createVerticalStrut(12));
        result.add(marks);
        result.add(Box.createVerticalStrut(8));
        result.add(percent);
        result.add(Box.createVerticalStrut(8));
        result.add(status);
        result.add(Box.createVerticalStrut(22));
        result.add(buttons);
        setContentPane(result);
        revalidate();
        repaint();
    }
}
