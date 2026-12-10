package com.example.proyecto_doryn_eft_dsy1102;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1100, 620);
        scene.getStylesheets().add(HelloApplication.class.getResource("doryn.css").toExternalForm());
        stage.setTitle("Doryn | Administración de gimnasios");
        stage.setScene(scene);
        stage.show();
    }
}
