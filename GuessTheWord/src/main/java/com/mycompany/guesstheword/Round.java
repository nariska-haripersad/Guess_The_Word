/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guesstheword;

import java.util.*;

/**
 *
 * @author Naris
 */
// Represents a single round of the game
// Handles the secret word, guesses, lives and score calculation
public class Round {
    private final String secretWord; // The word to guess (chosen from the category + difficulty level)
    private final int maxLives; // Maximum lives allowed at the start of the round
    private int livesLeft;  // Lives remaining during the current round
    private final boolean[] guessed; // Tracks which letters A-Z have been guessed (true = guessed)
    private final char[] mask; // Masked version of the word
    private int wrongGuesses; // Count of wrong guesses made so far

    // Constructor to initialize a new game
    public Round(Level level, String[] categoryWords, int lives, Random ran) {
        
        // Pick a secret word based on the level’s rules and convert to uppercase
        this.secretWord = level.PickWord(categoryWords, ran).toUpperCase(Locale.ROOT);
        this.maxLives = lives;
        this.livesLeft = lives;
        this.guessed = new boolean[26]; // 26 booleans for A-Z to track guessed letters
        
        // Masked word initially all '*'
        this.mask = new char[secretWord.length()];
        Arrays.fill(this.mask, '*'); 
        
        this.wrongGuesses = 0;
    }

    // Getters 
    public String getSecretWord() { return secretWord; }
    public int getLivesLeft() { return livesLeft; }
    public int getMaxLives() { return maxLives; }
    public int getWrongGuesses() { return wrongGuesses; }

    // Runs the round gameplay loop until the player wins or loses
    public boolean PlayRound(Scanner input) 
    {
        while (livesLeft > 0 && !IsComplete()) // Continue until either all letters are revealed OR no lives remain
        {
            PrintStatus(); // Show current status (lives, masked word, used letters)
            char guess = promptLetter(input);
            int index = guess - 'A';
            
            // Validate letter range
            if (index < 0 || index >= 26) {
                System.out.println("Please enter a letter A-Z.");
                continue;
            }
            
             // Prevent duplicate guesses
            if (guessed[index]) 
            {
                System.out.println("You already guessed '" + guess + "'. No life lost.");
                continue;
            }
            guessed[index] = true; // Mark letter as guessed
            
            // Reveal occurrences of the guessed letter in the word
            if (Reveal(guess)) 
            {
                System.out.println("Good guess!");
            } else 
            {
                // A wrong guess = lose one life
                livesLeft--;
                wrongGuesses++;
                System.out.println("Nope! Lives left: " + livesLeft);
            }
        }
        
        System.out.println("Word: " + new String(mask)); // Shows the state of the word
        return IsComplete(); // Return whether the word is fully guessed
    }

    // Calculates the score for the round
    public int CalculateScore(boolean won) {
        if (!won) return 0;
        return 10 + 2 * livesLeft;  // Base 10 points + 2 points per life remaining
    }

    // Checks if the entire word has been revealed (round complete)
    private boolean IsComplete() {
        for (char c : mask) {
            if (c == '*') return false;
        }
        return true;
    }

    // Prints the current game status (lives, masked word and used letters)
    private void PrintStatus() {
        System.out.println();
        System.out.println("Lives: " + LivesBar());
        System.out.println("Word: " + new String(mask));
        System.out.println("Used: " + UsedLetters());
    }

    // Builds a string representing lives remaining
    // Each life is shown as 'X'
    private String LivesBar() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < livesLeft; i++) sb.append('X');
        return sb.toString();
    }

    // Builds a string of letters that the player has already guessed
    private String UsedLetters() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 26; i++) 
        {
            if (guessed[i]) sb.append((char) ('A' + i)).append(' ');
        }
        return sb.toString();
    }

    // Reveals all positions of the guessed letter in the word.
    private boolean Reveal(char guess) {
        boolean hit = false;
        for (int i = 0; i < secretWord.length(); i++) {
            if (secretWord.charAt(i) == guess) 
            {
                mask[i] = guess;
                hit = true;
            }
        }
        return hit;
    }

    // Prompts the player for a letter until valid input is entered
    private char promptLetter(Scanner input) {
        while (true) {
            System.out.print("Enter a letter: ");
            String s = input.nextLine().toUpperCase(Locale.ROOT);
            if (s.length() == 1 && Character.isLetter(s.charAt(0))) {
                return s.charAt(0);
            }
            System.out.println("Please enter a single letter A–Z.");
        }
    }
}

