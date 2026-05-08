package onlinequizapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizFrame extends JFrame
        implements ActionListener {

    Question[] questions;

    JLabel questionLabel;
    JRadioButton[] options;

    ButtonGroup group;

    JButton nextButton;

    JLabel timerLabel;

    int currentQuestion = 0;
    int score = 0;

    Timer timer;

    int timeLeft = 15;

    String playerName;

    public QuizFrame(String name) {

        this.playerName = name;

        questions = new Question[]{

            new Question(
                    "Which language is used for Android Development?",
                    new String[]{
                        "Python",
                        "Java",
                        "C++",
                        "PHP"
                    },
                    1),

            new Question(
                    "What does JVM stand for?",
                    new String[]{
                        "Java Virtual Machine",
                        "Java Vendor Machine",
                        "Joint Virtual Method",
                        "None"
                    },
                    0),

            new Question(
                    "Which company developed Java?",
                    new String[]{
                        "Microsoft",
                        "Sun Microsystems",
                        "Google",
                        "Apple"
                    },
                    1)
        };

        setTitle("Online Quiz Application");

        setSize(600, 400);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        questionLabel = new JLabel();

        questionLabel.setFont(
                new Font("Arial", Font.BOLD, 18));

        add(questionLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();

        centerPanel.setLayout(
                new GridLayout(4, 1));

        options = new JRadioButton[4];

        group = new ButtonGroup();

        for (int i = 0; i < 4; i++) {

            options[i] = new JRadioButton();

            group.add(options[i]);

            centerPanel.add(options[i]);
        }

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        timerLabel = new JLabel("Time Left: 15");

        timerLabel.setFont(
                new Font("Arial", Font.BOLD, 16));

        nextButton = new JButton("Next");

        nextButton.addActionListener(this);

        bottomPanel.add(timerLabel);

        bottomPanel.add(nextButton);

        add(bottomPanel, BorderLayout.SOUTH);

        loadQuestion();

        setVisible(true);
    }

    private void loadQuestion() {

        if (currentQuestion >= questions.length) {

            finishQuiz();

            return;
        }

        Question q = questions[currentQuestion];

        questionLabel.setText(q.question);

        for (int i = 0; i < 4; i++) {

            options[i].setText(q.options[i]);
        }

        group.clearSelection();

        timeLeft = 15;

        startTimer();
    }

    private void startTimer() {

        if (timer != null) {

            timer.stop();
        }

        timer = new Timer(1000, e -> {

            timerLabel.setText(
                    "Time Left: " + timeLeft);

            timeLeft--;

            if (timeLeft < 0) {

                timer.stop();

                checkAnswer();

                currentQuestion++;

                loadQuestion();
            }
        });

        timer.start();
    }

    private void checkAnswer() {

        Question q = questions[currentQuestion];

        for (int i = 0; i < 4; i++) {

            if (options[i].isSelected()) {

                if (i == q.correctAnswer) {

                    score++;
                }
            }
        }
    }

    private void finishQuiz() {

        LeaderboardManager
                .saveScore(playerName, score);

        String leaderboard =
                LeaderboardManager.getLeaderboard();

        JOptionPane.showMessageDialog(
                this,
                "Quiz Finished!\n\nScore: "
                + score
                + "\n\nLeaderboard:\n"
                + leaderboard
        );

        System.exit(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        timer.stop();

        checkAnswer();

        currentQuestion++;

        loadQuestion();
    }
}
