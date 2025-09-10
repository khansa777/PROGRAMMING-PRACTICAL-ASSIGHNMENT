/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quizexamconsoleapp;

/**
 *
 * @author Dell
 */
public class MathQuiz extends Quiz {
public MathQuiz() {
        super("Math Quiz", new Questions[]{
                new Questions(1, "What is 5 + 3?", new String[]{"5", "8", "10", "15"}, 1),
                new Questions(2, "What is 10 - 4?", new String[]{"6", "4", "8", "7"}, 0),
                new Questions(3, "What is 6 * 2?", new String[]{"8", "10", "12", "14"}, 2),
        });
    }
}    

