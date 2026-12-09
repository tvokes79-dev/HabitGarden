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
public class UserTester {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       User user1 = new User("Tristan");
       
       
       System.out.println(user1.getUsername());
       System.out.println(user1.getTotalHabitsCompleted());
       System.out.println(user1.getLongestStreak());
       System.out.println("--------------------------");
       
       user1.incrementTotalHabitsCompleted();
       user1.incrementTotalHabitsCompleted();
       user1.incrementTotalHabitsCompleted();
       user1.incrementTotalHabitsCompleted();
       
       user1.updateLongestStreak(5);
       user1.updateLongestStreak(2);
       user1.updateLongestStreak(10);
       
       System.out.println(user1.getLongestStreak());
       System.out.println(user1.getTotalHabitsCompleted());
       
       
       
    }
    
}
