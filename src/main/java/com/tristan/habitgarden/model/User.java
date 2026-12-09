/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.model;
import com.tristan.habitgarden.achievement.*;
import java.util.ArrayList;
/**
 *
 * @author Bones
 * The User class represents a player using the Habit Garden application.
 * A user owns a Garden and can earn achievements by completing habits,
 * maintaining streaks, and growing plants. 
 * 
 * The User class stores overall statistics and tracks achievement progress. 
 */
public class User {
    
    private String username;                    // The User's display name. 
    private int longestStreak;                  // Highest streak achieved by user.
    private int totalHabitsCompleted;           // Total number of habits completed by the user. 
    private Garden garden;                      // The user's Garden containing plants and habits. 
    private ArrayList<Achievement> achievements;// Variable that stores earned achievments. 
    
    /**
     * Constructor that holds user's display name and holds default values 
     * for highest streak, habits completed, an empty Garden, and an 
     * empty achievement list. 
     */
    public User(String username)
    {
        this.username = username;              
        this.longestStreak = 0;
        this.totalHabitsCompleted = 0;
        this.garden = new Garden();
        this.achievements = new ArrayList<>();
    }
    // Accessor that retrieves username. 
    public String getUsername()
    {
        return this.username;
    }
    // Accessor that retrieves the highest streak recorded.
    public int getLongestStreak()
    {
        return this.longestStreak;
    }
    // Accessor method that retrieves total habits completed by user
    public int getTotalHabitsCompleted()
    {
        return this.totalHabitsCompleted;
    }
    // Accessor method that retrieves a user's Garden 
    public Garden getGarden()
    {
        return this.garden;
    }
    // Accessor method that retrieves achievements recorded. 
    public ArrayList<Achievement> getAchievements()
    {
        return this.achievements;
    }
    // Increases the total completed habit count by one. 
    public void incrementTotalHabitsCompleted()
    {
        ++totalHabitsCompleted; 
    }
    /**
     * Updates the user's longest streak recorded. Record is updated
     * when the new streak is greater than the stored longest streak. 
     */
    public void updateLongestStreak(int streak)
    {
        if (streak > this.longestStreak)
        {
            this.longestStreak = streak; 
        }
    }
    //Method that adds a new achievement to the user's achievement list. 
    public void addAchievement(Achievement achievement)
    {
        this.achievements.add(achievement);
    }
    /**
     * Checks all achievements owned by the user.
     *
     * Each achievement determines for itself whether
     * its requirements have been met through the
     * polymorphic checkRequirement() method.
      */
    public void checkAchievement()
    {
        for (Achievement achievement : achievements)
        {
            achievement.checkRequirement(this);
        }
    }
    public int getUnlockedAchievementCount()
    {
    int count = 0;

    for (Achievement achievement : achievements)
    {
        if (achievement.isUnlocked())
        {
            count++;
        }
    }

    return count;
    }   
}
