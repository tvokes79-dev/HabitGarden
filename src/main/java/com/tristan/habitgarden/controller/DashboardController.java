/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.controller;
import com.tristan.habitgarden.model.Session;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import com.tristan.habitgarden.model.User;
import com.tristan.habitgarden.achievement.Achievement;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


/**
 *
 * @author Bones
 */
public class DashboardController 
{
     private User user;
     
    @FXML
    private Label lblWelcome;
    
    @FXML
    private Label lblLongestStreakValue;
    
    @FXML 
    private Label lblCompletedHabitsValue;
    
    @FXML 
    private Label lblAchievementsValue;
    
    @FXML
    private Label lblPlantCountValue;
    
    @FXML
    private Label lblStatus;

    @FXML
    private Button btnManageHabits;

    @FXML
    private Button btnGarden;

    @FXML
    private Button btnAchievements;

    @FXML
    private Button btnExit;
    
    @FXML
    public void initialize()
    {
        user = Session.currentUser;
        
        lblStatus.setText("Status: Ready");
        lblWelcome.setText("Welcome, " + user.getUsername());
        lblLongestStreakValue.setText(String.valueOf(user.getLongestStreak()));
        lblCompletedHabitsValue.setText(String.valueOf(user.getTotalHabitsCompleted()));
        lblAchievementsValue.setText(String.valueOf(user.getUnlockedAchievementCount()));
        lblPlantCountValue.setText(String.valueOf(user.getGarden().getPlants().size()));
    }   
    
    @FXML
    private void handleManageHabits()
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/tristan/habitgarden/view/HabitManager.fxml"));
            Parent root = loader.load();
            Stage stage =(Stage) btnManageHabits.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }  
    
    @FXML
    private void handleGarden()
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/tristan/habitgarden/view/Garden.fxml"));
            Parent root = loader.load();
            Stage stage =(Stage) btnGarden.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    } 
    
    @FXML
    private void handleAchievement()
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/tristan/habitgarden/view/Achievements.fxml"));
            Parent root = loader.load();
            Stage stage =(Stage) btnAchievements.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleExit()
    {
        Stage stage = (Stage) btnExit.getScene().getWindow();
        stage.close();
    }
}
    

