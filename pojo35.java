/*Q4. Problem:
Create a POJO class Player with fields: playerId, name, runs, and matches.
Store details of 5 players using an array of objects. Perform the following operations:
Calculate the average runs per match for each player.
Find and display the player with the highest batting average.
Print the details of players whose batting average is above the team average.
Why?
 This teaches ratio calculations, finding max averages, and filtering players — 
 same aggregation + comparison style.*/
import java.util.*;

class Player 
{
    private int playerId;
    private String name;
    private double runs;
    private int matches;

    // Setters & Getters
    public void setplayerId(int playerId)
	{
        this.playerId = playerId;
    }

    public int getplayerId() {
        return playerId;
    }

    public void setname(String name) {
        this.name = name;
    }

    public String getname() {
        return name;
    }

    public void setruns(double runs) {
        this.runs = runs;
    }

    public double getruns() {
        return runs;
    }

    public void setmatches(int matches) {
        this.matches = matches;
    }

    public int getmatches() {
        return matches;
    }

    // Calculate batting average
    public double getAverage() {
        if (matches == 0) return 0;
        return runs / matches;
    }
}

class MainPlayer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Player[] p = new Player[5];

        // Taking input of 5 players
        for (int i = 0; i < p.length; i++) {
            p[i] = new Player();

            System.out.println("Enter Player ID:");
            p[i].setplayerId(sc.nextInt());

            System.out.println("Enter Name:");
            p[i].setname(sc.next());

            System.out.println("Enter Total Runs:");
            p[i].setruns(sc.nextDouble());

            System.out.println("Enter Matches Played:");
            p[i].setmatches(sc.nextInt());
        }

        // 1. Calculate average runs for each player
        System.out.println("\n--- Player Averages ---");
        for (int i = 0; i < p.length; i++) {
            System.out.println(p[i].getname() + " Average: " + p[i].getAverage());
        }

        // 2. Find player with highest average
        Player best = p[0];
        for (int i = 1; i < p.length; i++) {
            if (p[i].getAverage() > best.getAverage()) {
                best = p[i];
            }
        }

        System.out.println("\n--- Player with Highest Batting Average ---");
        System.out.println("ID: " + best.getplayerId());
        System.out.println("Name: " + best.getname());
        System.out.println("Highest Average: " + best.getAverage());

        // 3. Team average calculation
        double totalAvg = 0;
        for (Player pl : p) {
            totalAvg += pl.getAverage();
        }
        double teamAvg = totalAvg / p.length;

        System.out.println("\nTeam Average: " + teamAvg);

        // Display players above team average
        System.out.println("\n--- Players Above Team Average ---");
        for (Player pl : p) {
            if (pl.getAverage() > teamAvg) {
                System.out.println("ID: " + pl.getplayerId() + ", Name: " + pl.getname() +
                        ", Average: " + pl.getAverage());
            }
        }
    }
}
