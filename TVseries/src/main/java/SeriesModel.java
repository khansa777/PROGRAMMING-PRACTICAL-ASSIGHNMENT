/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class SeriesModel {
    public String SeriesId;
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfEpisodes;

    public SeriesModel(String id, String name, String age, String episodes) {
        this.SeriesId = id;
        this.SeriesName = name;
        this.SeriesAge = age;
        this.SeriesNumberOfEpisodes = episodes;
    }

    public void displaySeries() {
        System.out.println("----------------------------------------------");
        System.out.println("SERIES ID: " + SeriesId);
        System.out.println("SERIES NAME: " + SeriesName);
        System.out.println("SERIES AGE RESTRICTION: " + SeriesAge);
        System.out.println("NUMBER OF EPISODES: " + SeriesNumberOfEpisodes);
        System.out.println("----------------------------------------------");
    }
}

