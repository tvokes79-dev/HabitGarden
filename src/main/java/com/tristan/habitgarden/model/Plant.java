/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.model;

/**
 * @author Bones
 * 
 * An abstract base class representing a generic plant. 
 * Cannot be instantiated directly; it is designed to be extended by specific plant subclasses.
 */
public abstract class Plant        
{
    //protected variables allow classes, subclasses, and packages to access variables. 
    protected String plantName;     
    protected int growthStage;
    protected int growthPoints;
    protected int health; 
    
    /**
     * Constructor for Plant object that sets a custom name and 
     * default values.
     */
    public Plant(String plantName) 
    {
        this.plantName = plantName; // name of plant.     
        this.growthStage = 1;       // Start at stage 1. 
        this.growthPoints = 0;      // Start with 0 growth points. 
        this.health = 100;          // Start with 100 health. 
    }
    // Accessor (getter) method to retrieve the plant's name.
    public String getPlantName()       
    {
        return this.plantName;
    }
    // Accessor method to retrieve the current growth stage.
    public int getGrowthStage()
    {
        return this.growthStage;
    }
    // Accessor method to retrieve accumulated growth points.
    public int getGrowthPoints()
    {
        return this.growthPoints;
    }
    // Accessor method to retrieve current health.
    public int getHealth()
    {
        return this.health;
    }
    
    /**
     * Abstract method for growing the plant. 
     * Forces subclasses to provide their own unique implementation of how they grow.
     */
    public abstract void grow();   
    
    /**
     * Decreases the plant's health by 10 points when it wilts.
     * Includes a safeguard to ensure health never drops below a minimum value of 0.
     */
    public void wilt()
    {
        this.health -= 10;
        // Clamp health to 0 so it never goes into negative numbers.
        if (this.health < 0)
        {
            this.health = 0;
        }
    }
    /**
     * Overrides the default toString method to return a formatted summary 
     * of the plant's current state (Name, Stage, Growth Points, and Health).
     */
    @Override
    public String toString()
    {
        return "Plant Name: " + this.plantName
                + ", Stage: " + this.growthStage 
                + ", Growth Points: " + this.growthPoints 
                + ", Health: " + this.health;
    }

        
}
