/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.controller;

import com.tristan.habitgarden.model.Flower;
import com.tristan.habitgarden.model.Habit;
import com.tristan.habitgarden.model.Plant;
import com.tristan.habitgarden.model.Session;
import com.tristan.habitgarden.model.Tree;
import com.tristan.habitgarden.model.User;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

/**
 *
 * @author Bones
 */
public class GardenController 
{
    private User user;
    
    @FXML
    private ScrollPane scrollGarden;
    
    @FXML
    private VBox vboxPlants;

    @FXML
    private Label lblStatus;
    
    @FXML
    private Button btnDashboard;
    
    @FXML
    private Button btnManageHabits;
    
    @FXML
    public void initialize()
    {
        user = Session.currentUser;
        
        loadPlants();

        lblStatus.setText("Status: Garden loaded.");
    }
    
    @FXML
    private void loadPlants()
    {
        vboxPlants.getChildren().clear();

        for (Plant plant : user.getGarden().getPlants())
        {
            VBox plantCard = new VBox();

            plantCard.setSpacing(5);

            plantCard.setStyle(
                    "-fx-border-color: lightgray;"
                    + "-fx-border-width: 1;"
                    + "-fx-padding: 15;"
                    + "-fx-background-color: white;"
                    + "-fx-border-radius: 8;"
                    + "-fx-background-radius: 8;");

            String imagePath;

            if (plant instanceof Flower)
            {
                imagePath =
                        "/images/flower_stage"
                        + plant.getGrowthStage()
                        + ".png";
            }
            else if (plant instanceof Tree)
            {
                imagePath =
                        "/images/tree_stage"
                        + plant.getGrowthStage()
                        + ".png";
            }
            else
            {
                imagePath =
                        "/images/cactus_stage"
                        + plant.getGrowthStage()
                        + ".png";
            }

            ImageView imageView = new ImageView();

            Image image = new Image(
                    getClass().getResourceAsStream(
                            imagePath));

            imageView.setImage(image);

            imageView.setFitWidth(120);
            imageView.setFitHeight(120);
            imageView.setPreserveRatio(true);

            Label nameLabel = new Label(plant.getPlantName());

            nameLabel.setStyle(
                    "-fx-font-size: 16;"
                    + "-fx-font-weight: bold;");
            String habitDescription = "No description available";

            for (Habit habit : user.getGarden().getHabits())
            {
                if (habit.getLinkedPlant() == plant)
                {
                    habitDescription =
                            habit.getDescription();

                    break;
                }
            }
            
            Label descriptionLabel = new Label(habitDescription);
            
            descriptionLabel.setWrapText(true);
            
            descriptionLabel.setStyle("-fx-text-fill: #555555;"
                                    + "-fx-font-style: italic;");

            Label stageLabel = new Label("Stage: "
                            + plant.getGrowthStage());

            Label healthLabel = new Label("Health: "
                            + plant.getHealth());

            Label growthLabel = new Label(
                            "Growth Points: "
                            + plant.getGrowthPoints());

            plantCard.getChildren().addAll(
                                        imageView,
                                        nameLabel,
                                        descriptionLabel,
                                        stageLabel,
                                        healthLabel,
                                        growthLabel);

            vboxPlants.getChildren().add(plantCard);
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
    
}
