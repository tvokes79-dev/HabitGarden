/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Tests;
import com.tristan.habitgarden.model.*;
import com.tristan.habitgarden.achievement.*;
/**
 *
 * @author Bones
 */
public class AchievementTester {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        User user = new User("Tristan"); 
        Achievement streakAchievement = new StreakAchievement("7-Day streak", "Maintain a streak of 7 days", 7);
        
        user.addAchievement(streakAchievement);
        user.updateLongestStreak(8);
        user.checkAchievement();
        
        System.out.println(streakAchievement.toString());
        
        Achievement completionAchievement = new CompletionAchievement("1 habit completed", "complete reading habit", 1);
        
        user.addAchievement(completionAchievement);
        user.incrementTotalHabitsCompleted();
        user.checkAchievement();
        
        System.out.println(completionAchievement.toString());
        
        
        Flower flower = new Flower("Rose");
        user.getGarden().addPlant(flower);
         Achievement plantGrowthAchievement = new PlantGrowthAchievement("first bloom", "grow plant to final stage", 1);
        user.addAchievement(plantGrowthAchievement);
        for (int i = 0; i < 20; i++)
        {
            flower.grow();
        }
        user.checkAchievement();
        System.out.println(flower);
        System.out.println(plantGrowthAchievement.toString());
        
        Tree oak = new Tree("Oak");
        user.getGarden().addPlant(oak);
        Achievement ach2 = new PlantGrowthAchievement("Second Bloom", "Grow two plants", 2);
        user.addAchievement(ach2);
        for (int i = 0; i < 35; i++)
        {
            oak.grow();
        }
        user.checkAchievement();
        System.out.println(oak);
        System.out.println(ach2);
        
          
    }
    
}
