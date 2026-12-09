/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.achievement;
import com.tristan.habitgarden.model.*;
/**
 *
 * @author Bones
 */
public abstract class Achievement {
    
    private String title;
    private String description;
    private boolean unlocked; 
    
    public Achievement(String title, String description)
    {
        this.title = title;
        this.description = description;
        this.unlocked = false;
    }
    public String getTitle()
    {
        return this.title;
    }
    public String getDescription()
    {
        return this.description;
    }
    public boolean isUnlocked()
    {
        return this.unlocked;
    }
    public void unlock()
    {
        this.unlocked = true;
    }
    public abstract boolean checkRequirement(User user);
    
    @Override
    public String toString()
    {
        return "Title: " + this.title 
                + ", Description: " + this.description 
                + ", Unlocked: " + this.unlocked;
    }
}
