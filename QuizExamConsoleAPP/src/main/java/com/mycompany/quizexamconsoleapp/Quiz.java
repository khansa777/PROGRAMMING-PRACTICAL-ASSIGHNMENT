/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quizexamconsoleapp;

import java.util.Scanner;

/**
 *
 * @author Dell
 */
public class Quiz {
private final String title;
    protected Questions[] questions; // accessible to child classes

    public Quiz(String title, Questions[] questions) {
        this.title = title;
        this.questions = questions;
    }

    public String getTitle() {
        return title;
    }
/**
 * How to check user answer
 * Open AI chat gpt
 * 25 August 2025 
 * https://chatgpt.com/c/68af0b73-7070-8329-842e-3825b4802764
 */
    public int startQuiz(Player player) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        System.out.println("\n--- " + title + " ---");
        for (Questions q : questions) {
            System.out.println("\nQ" + q.getId() + ": " + q.getQuestionText());

            String[] opts = q.getOptions();
            for (int i = 0; i < opts.length; i++) {
                System.out.println((i + 1) + ". " + opts[i]);
            }

            System.out.print("Your answer (1-" + opts.length + "): ");
            int ans = scanner.nextInt();

            if (ans - 1 == q.getCorrectAnswer()) {
                score++;
                System.out.println(" Correct!");
            } else {
                System.out.println(" Wrong! Correct answer: " + opts[q.getCorrectAnswer()]);
            }
        }

        player.setScore(score);
        return score;
    }
//-----------------------------------------------------End of code attribute---------------------------------------
    public void showResults(Player player) {
        System.out.println("\n=== RESULTS ===");
        System.out.println("Player: " + player.getName());
        System.out.println("Score: " + player.getScore() + "/" + questions.length);
        double percentage = ((double) player.getScore() / questions.length) * 100;
        System.out.println("Percentage: " + percentage + "%");
    }
}    

