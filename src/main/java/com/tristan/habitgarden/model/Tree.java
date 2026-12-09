/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.model;

/**
 *
 * @author Bones
 * The Tree class represents an extended Plant object that is able to grow.
 */
public class Tree extends Plant {
    
    // Constructor for Flower object with custom name and inherits variables from Plant.
    public Tree(String plantName)
    {
        super(plantName);
    }
     /**
     * Unique grow() method with a max growth stage of 5. Growth points increase 
     * by 10 and growth stage will increase once 75 growth points are achieved.
     * Growth points are carried over. 
     */
    @Override
    public void grow()
    {
        if (growthStage < 5)
        {
            growthPoints += 10;           
        if (growthPoints >= 75)
        {
             ++this.growthStage;
          growthPoints = growthPoints - 75;
        } 
        
        }
        
    }
    
}
