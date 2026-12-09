/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.achievement;
import com.tristan.habitgarden.model.*;
/**
 * completion achievement is unlocked when a habit is completed.
 * @author Bones
 */
public class CompletionAchievement extends Achievement {    //this is a subclass of the Achievement class.
    
    private int requiredCompletions;                        // Required value to unlock completion achievement. 
    
    public CompletionAchievement(String title, String description, int requiredCompletions)
            /*
            Constructor that has parameters title, description and requiredCompletions.
            */
    {
        super(title, description);                          //super allows the use of parent constructor. 
        this.requiredCompletions = requiredCompletions; 
    }
    /**
     * Checks whether user has completed a certain amount of habits. 
     * 
     * If the user's total number of habits completed is greater than
     * or equal to the required completions, the achievement is unlocked. 
     */
    @Override
    public boolean checkRequirement(User user)
    {
        if(user.getTotalHabitsCompleted() >= this.requiredCompletions)
        {
            unlock();
            return true;
        }
        return false;
    }
          
}
