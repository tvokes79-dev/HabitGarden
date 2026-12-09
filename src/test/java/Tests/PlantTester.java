/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Tests;

import com.tristan.habitgarden.model.Flower;

/**
 *
 * @author Bones
 */
public class PlantTester {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Flower flower = new Flower("rose");
        
        System.out.println(flower.getPlantName());
        System.out.println(flower.getGrowthStage());
        System.out.println(flower.getGrowthPoints());
        System.out.println(flower.getHealth());
        System.out.println("------------------");
        System.out.println(flower);
        
        flower.grow();
        
        System.out.println(flower.getGrowthStage());
        System.out.println(flower.getGrowthPoints());
        System.out.println("------------------");
       
        
        flower.grow();
        flower.grow();
        flower.grow();
        flower.grow();
        flower.grow();
        flower.grow();
        flower.grow();
        flower.grow();
        
        System.out.println(flower.getGrowthStage());
        System.out.println(flower.getGrowthPoints());
        System.out.println("------------------");
        
        flower.grow();
        flower.grow();
        flower.grow();
        flower.grow();
        flower.grow();
        flower.grow();
        
        System.out.println(flower.getGrowthStage());
        System.out.println(flower.getGrowthPoints());
        
        flower.grow();
        flower.grow();
        
        System.out.println(flower);
        System.out.println(flower.getGrowthStage());
        System.out.println(flower.getGrowthPoints());
        
    }
    
}
