package com.example.proyecto_doryn_eft_dsy1102;

import com.example.proyecto_doryn_eft_dsy1102.controller.MainController;
import com.example.proyecto_doryn_eft_dsy1102.repository.RepositoryImpl;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("main-view.fxml"));
        Parent root = fxmlLoader.load();
        MainController controller = fxmlLoader.getController();
        controller.setRepository(new RepositoryImpl());
        Scene scene = new Scene(root, 1100, 620);
        scene.getStylesheets().add(HelloApplication.class.getResource("doryn.css").toExternalForm());
        stage.setTitle("Doryn | Administración de gimnasios");
        stage.setScene(scene);
        stage.show();
    }
}
