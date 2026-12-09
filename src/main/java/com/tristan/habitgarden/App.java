package com.tristan.habitgarden;

import javafx.application.Application;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;


/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException 
    {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/tristan/habitgarden/view/Dashboard.fxml"));
        
        Scene scene = new Scene(loader.load());
        stage.setTitle("Habit Garden");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}