import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class quiz {
    public static void main(String[] args) {
        String fileName = "quiz.csv";
        Scanner sc = new Scanner(System.in);
        int score = 0;
        int total = 0;

        System.out.println("Welcome to the Quiz Game!\n");

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                // Remove extra quotes and split safely
                String[] parts = line.split("\",\"");
                if (parts.length != 6) continue;

                // Clean up quotes
                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].replaceAll("^\"|\"$", "").trim();
                }

                String question = parts[0];
                String[] options = {parts[1], parts[2], parts[3], parts[4]};
                int correctAnswer = Integer.parseInt(parts[5]);

                total++;
                System.out.println(total + ". " + question);
                for (int i = 0; i < options.length; i++) {
                    System.out.println((i + 1) + ". " + options[i]);
                }

                System.out.print("Your answer: ");
                int userAnswer;
                try {
                    userAnswer = Integer.parseInt(sc.nextLine());
                } catch (Exception e) {
                    System.out.println("Invalid input! Skipping question.\n");
                    continue;
                }

                if (userAnswer == correctAnswer) {
                    System.out.println("Correct!\n");
                    score++;
                } else {
                    System.out.println("Wrong! Correct answer is option " + correctAnswer + ".\n");
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }

        System.out.println("Quiz Completed!");
        System.out.println("Your final score: " + score + " out of " + total);

        if (score == total) {
            System.out.println("Excellent! You got all answers correct.");
        } else if (score >= total / 2) {
            System.out.println("Good job! Keep practicing.");
        } else {
            System.out.println("Better luck next time.");
        }

        sc.close();
    }
}
