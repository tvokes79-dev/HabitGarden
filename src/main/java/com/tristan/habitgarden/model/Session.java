/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.model;
import com.tristan.habitgarden.achievement.CompletionAchievement;
import com.tristan.habitgarden.achievement.PlantGrowthAchievement;
import com.tristan.habitgarden.achievement.StreakAchievement;

/**
 *
 * @author Bones
 */
public class Session 
{
    public static User currentUser = new User("Tristan");
    
    static 
    {
    Session.currentUser.addAchievement(new StreakAchievement(
                                    "7 Day Streak",
                                    "Maintain a streak of 7 days",
                                    7));

    Session.currentUser.addAchievement(new CompletionAchievement(
                                    "2 Completions",
                                    "Complete 2 habits",
                                    2));

    Session.currentUser.addAchievement(new PlantGrowthAchievement(
                                    "First Bloom",
                                    "Grow a plant to stage 5",
                                    5));
    }

}
