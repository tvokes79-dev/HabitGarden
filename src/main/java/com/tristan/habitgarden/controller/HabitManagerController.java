/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tristan.habitgarden.controller;

import com.tristan.habitgarden.model.Cactus;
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
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class HabitManagerController
{
    private User user;

    @FXML
    private TextField txtHabitName;

    @FXML
    private TextArea txtDescription;

    @FXML
    private RadioButton rbFlower;

    @FXML
    private RadioButton rbTree;

    @FXML
    private RadioButton rbCactus;

    @FXML
    private Button btnCreateHabit;

    @FXML
    private ListView<String> lstHabits;

    @FXML
    private Label lblStatus;

    @FXML
    public void initialize()
    {
        user = Session.currentUser;

        lblStatus.setText("Status: Ready");
        
        for (Habit habit : user.getGarden().getHabits())
        {
            lstHabits.getItems().add(habit.getName());
        }
    }

    @FXML
    private void handleCreateHabit()
    {
        // Validate habit name
        if (txtHabitName.getText().isBlank())
        {
            lblStatus.setText("Status: Please enter a habit name.");
            return;
        }

        // Validate description
        if (txtDescription.getText().isBlank())
        {
            lblStatus.setText("Status: Please enter a description.");
            return;
        }

        // Validate plant selection
        if (!rbFlower.isSelected()
                && !rbTree.isSelected()
                && !rbCactus.isSelected())
        {
            lblStatus.setText(
                    "Status: Please select a plant type.");
            return;
        }

        Plant plant;

        if (rbFlower.isSelected())
        {
            plant = new Flower(txtHabitName.getText());
        }
        else if (rbTree.isSelected())
        {
            plant = new Tree(txtHabitName.getText());
        }
        else
        {
            plant = new Cactus(txtHabitName.getText());
        }

        Habit habit = new Habit(txtHabitName.getText(), txtDescription.getText(),plant);

        user.getGarden().addPlant(plant);
        user.getGarden().addHabit(habit);

        lstHabits.getItems().add(habit.getName());

        lblStatus.setText("Status: " + habit.getName() + " created successfully.");

        // Clear form
        txtHabitName.clear();
        txtDescription.clear();

        rbFlower.setSelected(false);
        rbTree.setSelected(false);
        rbCactus.setSelected(false);
    }

    @FXML
    private void handleDeleteHabit()
    {
        String selectedHabit = lstHabits.getSelectionModel().getSelectedItem();

        if (selectedHabit == null)
        {
            lblStatus.setText("Status: Please select a habit.");
            return;
        }

        Habit habitToRemove = null;

        for (Habit habit : user.getGarden().getHabits())
        {
            if (habit.getName().equals(selectedHabit))
            {
                habitToRemove = habit;
                break;
            }
        }

        if (habitToRemove != null)
        {
            Plant plantToRemove = habitToRemove.getLinkedPlant();

            user.getGarden().removeHabit(habitToRemove);

            user.getGarden().removePlant(plantToRemove);
        }

        lstHabits.getItems().remove(selectedHabit);

        lblStatus.setText("Status: Habit deleted.");
    }
    @FXML
    private Button btnDashboard;
    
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
    private void handleCompleteHabit()
    {
       String selectedHabit = lstHabits.getSelectionModel().getSelectedItem();
       if (selectedHabit == null)
        {
            lblStatus.setText("Status: Please select a habit.");
            return;
        }
            Habit habitToComplete = null;

        for (Habit habit : user.getGarden().getHabits())
        {
            if (habit.getName().equals(selectedHabit))
            {
                habitToComplete = habit;
                break;
            }
        }
        if (habitToComplete != null)
        {
            habitToComplete.markCompleted();

            user.incrementTotalHabitsCompleted();

            user.updateLongestStreak(
                    habitToComplete.getStreakCount());

            user.checkAchievement();

            lblStatus.setText(
                "Status: "
                + selectedHabit
                + " completed.");
        }
    }
    @FXML
    private void handleNewDay()
    {
        for(Habit habit : user.getGarden().getHabits())
        {
            habit.resetDaily();
        }
        lblStatus.setText("Status: Advanced to next day.");
    }
    
    
}
