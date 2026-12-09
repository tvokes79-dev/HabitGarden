/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.model;
import java.util.ArrayList;

/**
 *
 * @author Bones
 * 
 * The Garden class stores and manages all of the plants and habits owned by a user.
 * It is a container that allows plants and habits to be added, removed, and retrieved. 
 */
public class Garden {
    
    private ArrayList<Plant> plants;        // An array variable to store plants 
    private ArrayList<Habit> habits;        // an array variable to store habits 
    
    /**
     * Constructor that contains an empty array for plants and habits. 
     */
    public Garden()
    {
        this.plants = new ArrayList<>();
        this.habits = new ArrayList<>();
    }
    // Adds a Plant object to the garden
    public void addPlant(Plant plant)
    {
        plants.add(plant);
    }
    // Adds a Habit object to the garden
    public void addHabit(Habit habit)
    {
        habits.add(habit);
    }
    // Accessor method to retrieve plants stored in garden
    public ArrayList<Plant> getPlants()
    {
        return this.plants;
    }
    // Accessor method to retrieve habits stored in garden
    public ArrayList<Habit> getHabits()
    {
        return this.habits;
    }
    // Removes a Plant object from the garden
    public void removePlant(Plant plant)
    {
        plants.remove(plant);
    }
    // Removes a Habit object from the garden 
    public void removeHabit(Habit habit)
    {
        habits.remove(habit);
    }
}
