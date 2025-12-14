package com.andreea.online_library.repository;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/roleSelection-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 647, 475);
        stage.setTitle("Online Library");
        stage.setScene(scene);
        stage.show();
    }
}
