/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guesstheword;

/**
 *
 * @author Naris
 */
// Player class for a user playing the game
public class Player 
{
    private final String name;
    private int score;

    public Player(String name) 
    {
        this.name = name;
        this.score = 0;
    }

    public String getName() { return name; }
    public int getScore() { return score; }
    public void addScore(int delta) { this.score += Math.max(0, delta); }
    public void resetScore() { this.score = 0; }
}

