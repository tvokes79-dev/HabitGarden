/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.controller;

import com.tristan.habitgarden.achievement.Achievement;
import com.tristan.habitgarden.model.Session;
import com.tristan.habitgarden.model.User;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 *
 * @author Bones
 */
public class AchievementController 
{
    private User user;

    @FXML
    private VBox vboxAchievements;
    
    @FXML 
    private Label lblStatus;
    
    @FXML
    private Button btnDashboard;
    
    @FXML
    private Button btnManageHabits;
    
    @FXML
    private Button btnGarden;
    
    @FXML
    private ScrollPane scrollAchievements;
    
     @FXML
    public void initialize()
    {
         
        user = Session.currentUser;
        
        loadAchievements();
        
        lblStatus.setText("Status: Achievements loaded.");
        
        
    }
    
   private void loadAchievements()
    {
        vboxAchievements.getChildren().clear();

        for (Achievement achievement :
                user.getAchievements())
        {
            VBox card = new VBox();
            
            card.setPrefWidth(300);
            card.setMaxWidth(300);
            card.setSpacing(5);

            if (achievement.isUnlocked())
            {
                card.setStyle(
                        "-fx-border-color: gold;"
                        + "-fx-border-width: 2;"
                        + "-fx-padding: 15;"
                        + "-fx-background-color: #FFF8DC;"
                        + "-fx-border-radius: 8;"
                        + "-fx-background-radius: 8;");
            }
            else
            {
                card.setStyle(
                        "-fx-border-color: lightgray;"
                        + "-fx-border-width: 1;"
                        + "-fx-padding: 15;"
                        + "-fx-background-color: white;"
                        + "-fx-border-radius: 8;"
                        + "-fx-background-radius: 8;");
            }

            Label title = new Label(achievement.getTitle());

            title.setStyle(
                    "-fx-font-size: 16;"
                    + "-fx-font-weight: bold;");

            Label description = new Label(achievement.getDescription());

            Label status = new Label(achievement.isUnlocked()
                            ? "🏆 Unlocked"
                            : "🔒 Locked");

            if (achievement.isUnlocked())
            {
                status.setStyle(
                        "-fx-text-fill: green;"
                        + "-fx-font-weight: bold;");
            }
            else
            {
                status.setStyle("-fx-text-fill: gray;");
            }

            card.getChildren().addAll(
                    title,
                    description,
                    status);

            vboxAchievements.getChildren().add(card);
        }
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
    private void handleDashboard()
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/tristan/habitgarden/view/Dashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) btnDashboard.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();
        }
            catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
