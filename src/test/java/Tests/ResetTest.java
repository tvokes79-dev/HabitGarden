/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Tests;
import com.tristan.habitgarden.model.*;
/**
 *
 * @author Bones
 */
public class ResetTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Flower flower = new Flower("Rose");
        
        Habit readingHabit = new Habit("read my book", "read 20 pages at night", flower);
        
        System.out.println(readingHabit.getName());
        System.out.println(readingHabit.getDescription());
        System.out.println(readingHabit.getCompletedToday());
        System.out.println(readingHabit.getStreakCount());
        System.out.println(readingHabit.getLinkedPlant().getPlantName());
        System.out.println("---------------------------");
    
        
        
        readingHabit.resetDaily();
        
        System.out.println(readingHabit.getCompletedToday());
        System.out.println(readingHabit.getStreakCount());
        System.out.println(flower.getGrowthPoints());
        System.out.println(flower.getGrowthStage());
        System.out.println(flower.getHealth());
        System.out.println("---------------------------");
    
  
    }
    
}
