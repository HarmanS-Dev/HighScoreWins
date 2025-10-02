package com.pluralsight;

import java.util.Scanner;

public class HighScoreWins {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("What is the game score? (Format: \"Home:Visitor|21:9\"");
        String score = input.nextLine();

        String[] scoreSplit = score.split("\\|");
        String[] scoreTeam = scoreSplit[0].split(":");
        String[] scoreScore = scoreSplit[1].split(":");

        int scoreA = Integer.parseInt(scoreScore[0]);
        int scoreB = Integer.parseInt(scoreScore[1]);

        if (scoreA > scoreB){
            System.out.printf("Winner: %s",scoreTeam[0]);
        } else if (scoreA < scoreB) {
            System.out.printf("Winner: %s",scoreTeam[1]);
        } else {
            System.out.println("Game is tied");
        }
    }
}
