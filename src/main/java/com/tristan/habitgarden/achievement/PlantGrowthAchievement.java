/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.achievement;
import com.tristan.habitgarden.model.*;
import com.tristan.habitgarden.achievement.*;

/** 
 * Growth achievement is unlocked when a plant reaches a new growth stage.
 * @author Bones
 */
public class PlantGrowthAchievement extends Achievement //this is a subclass of the Achievement class.
    {
    
    private int requiredGrowthStage;                    // Required value to unlock growth achievement. 
    
    public PlantGrowthAchievement(String title, String description, int requiredGrowthStage)
         /**
          * Constructor that includes the parameters title, description and requiredGrowthStage.
          */
    {
        super(title, description);                      //super allows the use of parent constructor.
        this.requiredGrowthStage = requiredGrowthStage;
    }
    /**
     * Checks whether any plant in the user's garden
     * has reached the required growth stage.
     *
     * The user's garden is searched and each plant's
     * growth stage is compared to the required stage.
     *
     * If a qualifying plant is found, the achievement
     * is unlocked and true is returned.
     */
    @Override 
    public boolean checkRequirement(User user)
    {
        for (Plant plant : user.getGarden().getPlants())
            if (plant.getGrowthStage() >= requiredGrowthStage)
        {
            unlock();
            return true;
        }
        return false;

    }   
}
