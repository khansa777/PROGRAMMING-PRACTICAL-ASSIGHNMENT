/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quizexamconsoleapp;

/**
 *
 * @author Dell
 */
public class HistoryQuiz extends Quiz {
public HistoryQuiz() {
        super("History Quiz", new Questions[]{
                new Questions(1, "Who was the first President of the USA?", new String[]{"Lincoln", "Washington", "Jefferson", "Adams"}, 1),
                new Questions(2, "In which year did WW2 end?", new String[]{"1942", "1945", "1950", "1939"}, 1),
                new Questions(3, "Which empire built the pyramids?", new String[]{"Roman", "Greek", "Egyptian", "Mayan"}, 2),
        });
    }
}    

