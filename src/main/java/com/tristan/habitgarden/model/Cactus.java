/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.model;

/**
 *
 * @author Bones
 * The Cactus class represents an extended Plant object that is able to grow.
 */
public class Cactus extends Plant {
    
    // Constructor for Flower object with custom name and inherits variables from Plant.
    public Cactus(String plantName)
    {
        super(plantName);
    }
    
     /**
     * Unique grow() method with a max growth stage of 5. Growth points increase 
     * by 8 and growth stage will increase once 100 growth points are achieved.
     * Growth points are carried over. 
     */
    @Override
    public void grow()
    {
        if (growthStage < 5)
        {
            growthPoints += 8; 
            
            if (growthPoints >= 100)
            {
                 ++this.growthStage;
                growthPoints = growthPoints - 100;
            } 
        }    
    }
     /**
     * Overrides wilt() method so Cactus health will decrease by 5. 
     * includes safeguard so health never goes below 0. 
     */
    @Override
    public void wilt()
    {
        health -= 5;
        
        if (health <= 0)
        {
            health = 0; 
        }
        
    }
}
   
