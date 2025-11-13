/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.guesstheword;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Naris
 */

// The main class that runs the game
public class GuessTheWord {

    public static void main(String[] args) {
       // Runs the game
        runGame();
    }

    // Runs the Guess The Word game
    // Greets the player 
    // Displays menu
    // Handles gameplay rounds 
    // Tracks and displays the score
    private static void runGame() 
    {
        Scanner input = new Scanner(System.in); 
        Random random = new Random(); 

        System.out.println(" G U E S S     T H E     W O R D ");
        System.out.println("-------------------------------------");

        // Create a Player object using the name the user entered
        Player player = new Player(PromptUser(input, "Enter your name: "));
        System.out.println("Welcome, " + player.getName() + "!");

        boolean running = true; // Controls the main menu loop 

        while (running) 
        { 
            // Game menu
            System.out.println();
            System.out.println("Main Menu");
            System.out.println("-----------------");
            System.out.println("(1) Play");
            System.out.println("(2) View Score");
            System.out.println("(3) Exit");
            System.out.print("Enter option number: ");
            String option = input.nextLine();

            switch (option) 
            {
                case "1": 
                    // Choose category, difficulty, rounds, and lives
                    Category category = ChooseCategory(input); 
                    Level level = ChooseLevel(input); 
                    int rounds = EnterInt(input, "How many rounds would you like to play? (1-10): ", 1, 10); 
                    int lives = EnterInt(input, "How many lives per round? (3-10): ", 3, 10); 

                    // Play each round
                    for (int i = 1; i <= rounds; i++) 
                    {
                        System.out.println(); 
                        System.out.println("Round " + i + " of " + rounds + " - " + category + " (" + level.getName() + ")");
                        
                        // Select words based on the category the user selected 
                        String[] words = (category == Category.Animals) ? CategoryWords.animals : CategoryWords.food;
                        
                        Round game = new Round(level, words, lives, random); // Create a new game for the round

                        boolean won = game.PlayRound(input); // Play the round
                        
                        // Calculate and add score
                        int earned = game.CalculateScore(won); 
                        player.addScore(earned);
                        
                        // Show results of the round
                        System.out.println((won ? "You won!" : "You lost.") 
                                           + " The word was: " + game.getSecretWord() 
                                           + ". Score +" + earned + " (Total: " + player.getScore() + ")");
                    }
                    break;

                case "2":
                    // Display the user's current score 
                    System.out.println("Current score for " + player.getName() + ": " + player.getScore());
                    break;

                // Exit the game
                case "3":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1-3.");
            }
        }

        // Exit message
        System.out.println("Thanks for playing, " + player.getName() + "! Final score: " + player.getScore());
        input.close();
    }

    // Prompts the user for input until they enter a non-empty string
    private static String PromptUser(Scanner input, String prompt) {
        String s;
        do 
        {
            System.out.print(prompt);
            s = input.nextLine();
        } while (s.isEmpty());
        return s;
    }

    // Prompts the user to enter an integer within a valid range
    // Keeps asking until valid input is provided
    private static int EnterInt(Scanner input, String prompt, int min, int max) {
        while (true) 
        {
            System.out.print(prompt);
            String line = input.nextLine();
            try 
            {
                int num = Integer.parseInt(line);
                if (num < min || num > max) {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                    continue;
                }
                return num;
            } 
            catch (NumberFormatException e) 
            {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // For the user to choose a category (animals or food)
    private static Category ChooseCategory(Scanner input) {
        while (true) 
        {
            System.out.println();
            System.out.println("Choose a Category");
            System.out.println("-----------------");
            System.out.println("1) Animals");
            System.out.println("2) Food");
            System.out.print("Your choice: ");
            String category = input.nextLine();
            if ("1".equals(category)) return Category.Animals;
            if ("2".equals(category)) return Category.Food;
            System.out.println("Please choose 1 or 2.");
        }
    }

    // Lets the user choose a difficulty level
    private static Level ChooseLevel(Scanner input) {
        while (true) 
        {
            System.out.println();
            System.out.println("Choose a Level");
            System.out.println("-------------------");
            System.out.println("1) Easy (2-4 letters)");
            System.out.println("2) Medium (5-8 letters)");
            System.out.println("3) Hard (9+ letters)");
            System.out.print("Your choice: ");
            String level = input.nextLine();
            if ("1".equals(level)) return new EasyLevel();
            if ("2".equals(level)) return new MediumLevel();
            if ("3".equals(level)) return new HardLevel();
            System.out.println("Please choose 1, 2, or 3.");
        }
    }
}

