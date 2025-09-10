
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class Series {
    ArrayList<SeriesModel> seriesList = new ArrayList<>();
    Scanner input = new Scanner(System.in);

    public void captureSeries() {
        System.out.print("Enter the series id: ");
        String id = input.nextLine();

        System.out.print("Enter the series name: ");
        String name = input.nextLine();

        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = input.nextLine();
            try {
                int ageInt = Integer.parseInt(age);
                if (ageInt >= 2 && ageInt <= 18) break;
                else System.out.println("You have entered an incorrect series age!!!");
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
            }
        }

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = input.nextLine();

        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
    }

    public void searchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = input.nextLine();
        boolean found = false;
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                s.displaySeries();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("----------------------------------------------");
            System.out.println("Series with Series Id: " + id + " was not found!");
            System.out.println("----------------------------------------------");
        }
    }

    public void updateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = input.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.print("Enter the series name: ");
                s.SeriesName = input.nextLine();

                String age;
                while (true) {
                    System.out.print("Enter the age restriction: ");
                    age = input.nextLine();
                    try {
                        int ageInt = Integer.parseInt(age);
                        if (ageInt >= 2 && ageInt <= 18) break;
                        else System.out.println("You have entered an incorrect series age!!!");
                    } catch (NumberFormatException e) {
                        System.out.println("You have entered an incorrect series age!!!");
                    }
                }
                s.SeriesAge = age;

                System.out.print("Enter the number of episodes: ");
                s.SeriesNumberOfEpisodes = input.nextLine();
                System.out.println("Series updated successfully!");
                return;
            }
        }
        System.out.println("Series not found.");
    }
/*
    *how to delete from an array list
    *Open AI chat
    *24 August 2025
    (N/A)
    https://chatgpt.com/c/68c16289-01e4-8330-8c25-946c579ea418
    */
    public void deleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = input.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete: ");
                String confirm = input.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(s);
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                return;
            }
        }
        System.out.println("Series not found.");
    }
//-------------------------------------------------End of code attributes----------------------------------------------------------
    public void seriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series data found!");
            return;
        }

        int count = 1;
        for (SeriesModel s : seriesList) {
            System.out.println("Series " + count++);
            s.displaySeries();
        }
    }

    public void exitSeriesApplication() {
        System.out.println("Exiting application...");
        System.exit(0);
    }
}
    

