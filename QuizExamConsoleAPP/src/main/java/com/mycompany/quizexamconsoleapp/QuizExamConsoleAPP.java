/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quizexamconsoleapp;

import java.util.Scanner;

/**
 *
 * @author Dell
 */
public class QuizExamConsoleAPP {

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

        System.out.println("===== QUIZ APP =====");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        Player player = new Player(name);

        while (true) {
            System.out.println("\nChoose Quiz Type:");
            System.out.println("1. Math Quiz");
            System.out.println("2. History Quiz");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            Quiz quiz = null;

            switch (choice) {
                case 1 -> quiz = new MathQuiz();
                case 2 -> quiz = new HistoryQuiz();
                case 3 -> {
                    System.out.println("Goodbye!");
                    return;
               }
                default -> {
                    System.out.println("Invalid choice, try again.");
                    continue;
               }
            }

           int startQuiz = quiz.startQuiz(player);
            quiz.showResults(player);
        }
    }
}
    
    

