/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.achievement;
import com.tristan.habitgarden.model.*;
/**
 *
 * @author Bones
 * A StreakAchievement is unlocked when a user reaches
 * a specified streak length.
 *
 * Examples:
 * - 7-Day Streak
 * - 30-Day Streak
 * - 100-Day Streak
 *
 * This class extends Achievement and implements
 * its own requirement-checking logic.
 */
public class StreakAchievement extends Achievement{
    
    private int requiredStreak;                 // Streak value required to unlock achievement. 
    /**
     * Constructor that creates a streak-based achievement and holds a 
     * title, description, and streak value. 
     */
    public StreakAchievement(String title, String description, int requiredStreak)
    {
        super(title, description);              // Allows use of parent constructor. 
        this.requiredStreak = requiredStreak;  
    }
     /**
     * Checks whether the user has reached the required streak.
     *
     * If the user's longest streak is greater than or equal
     * to the required streak, the achievement is unlocked.
      */
    @Override
    public boolean checkRequirement(User user)
    {
        if (user.getLongestStreak() >= this.requiredStreak)
        {
            unlock();
            return true;
        } 
            return false; 
    }
}
