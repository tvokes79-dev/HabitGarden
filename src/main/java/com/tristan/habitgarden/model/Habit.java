/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.model;

/**
 *
 * @author Bones
 * The Habit class represents a user habit that can be completed each day. 
 * Every habit is linked to a Plant object. Completing the habit cause the 
 * linked plant to grow, while missing the habit causes the plant to wilt. 
 * 
 */
public class Habit {
    
    private String name;                // String vairable for name of habit
    private String description;         // String variable for description of habit
    private boolean completedToday;     // Variable for daily completion of habit based on true or false. 
    private int streakCount;            // Variable that holds an integer for streakCount.
    private Plant linkedPlant;          // An association varaible that links to a plant object.  
    
    /**
     * Constructor for Habit that holds two strings a linked variable (plant object) and 
     * default values. 
    */
    public Habit(String name, String description, Plant linkedPlant)
    {
        this.name = name;                   // name of habit.   
        this.description = description;     // description of habit
        this.linkedPlant = linkedPlant;     // plant object. 
        this.completedToday = false;        // value set to false.
        this.streakCount = 0;               // start at 0. 
    }
    // Accessor method to retrieve name of habit.
    public String getName()
    {
        return this.name;
    }
    // Accessor method to retrieve the description of habit.
    public String getDescription()
    {
        return this.description;
    }
    // Accessor method to retrieve the true or false value for completions.
    public boolean getCompletedToday()
    {
        return this.completedToday;
    }
    // Accessor method to retrieve the streakCount.
    public int getStreakCount()
    {
        return this.streakCount;
    }
    // Accessor method to retrieve the plant object.
    public Plant getLinkedPlant()
    {
        return this.linkedPlant;
    }
    /**
     * when method is called, set completedToday to true and increase streakCount
     * by one. Call grow() method. 
     */
    public void markCompleted()
    {
        if (this.completedToday == false)
        {
            completedToday = true;
            ++streakCount;
            linkedPlant.grow();
        }
       
    }
    /**
     * method that resets completedToday when markCompleted method is called. 
     * If markCompleted isn't called, set streakCount to 0 and call wilt() method. 
     */
    public void resetDaily()
    {
        if (this.completedToday == false)
        {
            this.streakCount = 0;
            linkedPlant.wilt();
        }
        this.completedToday = false; 
    }    
}
