package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cinema myCinema = new Cinema("Astana Mall Cinema");


        myCinema.addMovie(new Movie("Parasite", 132));
        myCinema.addMovie(new Movie("Train to Busan", 118));
        myCinema.addMovie(new Movie("Inception", 148));

        System.out.println("Welcome to the Cinema System!");

        while (true) {
            System.out.println("\nSelect action: 1-Show all, 2-Sort, 3-Filter (>120min), 4-Search, 5-Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                myCinema.showCatalog();
            } else if (choice == 2) {
                myCinema.sortMoviesByLength();
                System.out.println("Sorted!");
                myCinema.showCatalog();
            } else if (choice == 3) {
                System.out.println("Long movies:");
                myCinema.filterLongMovies(120).forEach(System.out::println);
            } else if (choice == 4) {
                System.out.print("Enter movie title: ");
                String title = scanner.nextLine();
                Movie found = myCinema.findMovieByName(title);
                System.out.println(found != null ? "Found: " + found : "Not found.");
            } else if (choice == 5) {
                break;
            }
        }
        scanner.close();
    }
}