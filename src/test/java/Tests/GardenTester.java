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
public class GardenTester {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Garden garden = new Garden();
        
        Flower flower = new Flower("Rose");
        Tree oak = new Tree("Oak Tree");
        Cactus cac = new Cactus("Cactus");
        
        garden.addPlant(flower);
        garden.addPlant(oak);
        garden.addPlant(cac);
        
        flower.grow();
        
        System.out.println(flower);
        System.out.println("-------------------");
        System.out.println(oak);
        
    }
    
}
