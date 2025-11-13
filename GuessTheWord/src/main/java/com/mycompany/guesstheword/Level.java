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

// Abstract base class for the different game levels
// Each difficulty level is defined by a minimum and maximum word length range
// Subclasses (EasyLevel, MediumLevel, HardLevel)
public abstract class Level 
{
    private final int minLen;
    private final int maxLen;

    // Protected constructor to define a difficulty level
    protected Level(int minLen, int maxLen) 
    {
        this.minLen = minLen;
        this.maxLen = maxLen;
    }

    // Returns the difficulty name (Easy, Medium, Hard)
    // Extracted from the subclass name by removing the "Level" suffix
    public String getName() 
    {
        return this.getClass().getSimpleName().replace("Level", "");
    }

    // Selects a random word from the category word list that fits the length requirements of the level selected
    public String PickWord(String[] words, Random ran) {
        List<String> pool = new ArrayList<>();
        for (String str : words) 
        {
            int len = str.length();
            if (len >= minLen && len <= maxLen) 
            {
                pool.add(str);
            }
        }
        if (pool.isEmpty()) 
        {
            pool.addAll(Arrays.asList(words));
        }
        return pool.get(ran.nextInt(pool.size()));
    }
}

