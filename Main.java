package onlinequizapp;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        String name =
                JOptionPane.showInputDialog(
                        "Enter Your Name");

        if (name != null && !name.isEmpty()) {

            new QuizFrame(name);

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Name cannot be empty.");
        }
    }
}