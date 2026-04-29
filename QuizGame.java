import java.util.Scanner;

class Question {
    String question;
    String optionA, optionB, optionC, optionD;
    char correctAnswer;

    Question(String q, String a, String b, String c, String d, char correct) {
        question = q;
        optionA = a;
        optionB = b;
        optionC = c;
        optionD = d;
        correctAnswer = correct;
    }
}

public class QuizGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Question[] quiz = {
            new Question("What is the capital of France?",
                    "A. Berlin", "B. Madrid", "C. Paris", "D. Rome", 'C'),

            new Question("Which language is used for Java programming?",
                    "A. Python", "B. Java", "C. C++", "D. Ruby", 'B'),

            new Question("What is 5 + 3?",
                    "A. 5", "B. 8", "C. 10", "D. 6", 'B')
        };

        int score = 0;

        System.out.println("=== Welcome to Quiz Game ===");

        for (int i = 0; i < quiz.length; i++) {
            System.out.println("\n" + (i + 1) + ". " + quiz[i].question);
            System.out.println(quiz[i].optionA);
            System.out.println(quiz[i].optionB);
            System.out.println(quiz[i].optionC);
            System.out.println(quiz[i].optionD);

            System.out.print("Enter your answer (A/B/C/D): ");
            char answer = sc.next().toUpperCase().charAt(0);

            if (answer == quiz[i].correctAnswer) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer is: " + quiz[i].correctAnswer);
            }
        }

        System.out.println("\n=== Quiz Finished ===");
        System.out.println("Your Score: " + score + "/" + quiz.length);

        if (score == quiz.length) {
            System.out.println("Excellent!");
        } else if (score >= 2) {
            System.out.println("Good job!");
        } else {
            System.out.println("Keep practicing!");
        }

        sc.close();
    }
}