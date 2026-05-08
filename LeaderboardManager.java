package onlinequizapp;

import java.io.*;

public class LeaderboardManager {

    private static final String FILE_NAME = "leaderboard.txt";

    public static void saveScore(String name, int score) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(FILE_NAME, true));

            writer.write(name + " - " + score);

            writer.newLine();

            writer.close();

        } catch (IOException e) {

            System.out.println(
                    "Error saving leaderboard.");
        }
    }

    public static String getLeaderboard() {

        StringBuilder data = new StringBuilder();

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(FILE_NAME));

            String line;

            while ((line = reader.readLine()) != null) {

                data.append(line).append("\n");
            }

            reader.close();

        } catch (IOException e) {

            return "No leaderboard available.";
        }

        return data.toString();
    }
}