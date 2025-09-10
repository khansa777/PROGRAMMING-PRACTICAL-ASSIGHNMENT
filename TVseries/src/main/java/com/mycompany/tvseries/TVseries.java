/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tvseries;

import java.util.Scanner;

/**
 *
 * @author Dell
 */
public class TVseries {

    public static void main(String[] args) {
        Series seriesApp = new Series();
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("LATEST SERIES - 2025");
                System.out.println("*********************************");
                System.out.print("Enter (1) to launch menu or any other key to exit: ");
                String choice = input.nextLine();
                
                if (!choice.equals("1")) break;
                
                while (true) {
                    System.out.println("\nPlease select one of the following menu items:");
                    System.out.println("(1) Capture a new series.");
                    System.out.println("(2) Search for a series.");
                    System.out.println("(3) Update series age restriction");
                    System.out.println("(4) Delete a series.");
                    System.out.println("(5) Print series report - 2025");
                    System.out.println("(6) Exit Application.");
                    
                    System.out.print(">> ");
                    String option = input.nextLine();
                    
                    switch (option) {
                        case "1" -> seriesApp.captureSeries();
                        case "2" -> seriesApp.searchSeries();
                        case "3" -> seriesApp.updateSeries();
                        case "4" -> seriesApp.deleteSeries();
                        case "5" -> seriesApp.seriesReport();
                        case "6" -> seriesApp.exitSeriesApplication();
                        default -> System.out.println("Invalid option.");
                    }
                    
                    System.out.print("Enter (1) to launch menu or any other key to exit: ");
                    if (!input.nextLine().equals("1")) {
                        seriesApp.exitSeriesApplication();
                    }
                }
            }
        }
    }
}
    

