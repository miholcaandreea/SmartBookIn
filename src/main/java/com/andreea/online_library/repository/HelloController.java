package com.andreea.online_library.repository;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloController {
    public enum Role{
        READER,
        LIBRARIAN,
        ADMIN
    }
    private Role role;
    @FXML
    private void readerMouseClick(MouseEvent event){
        role=Role.READER;
        changeStage(event,"/reader-view.fxml");
    }
    @FXML
    private void librarianMouseClick(MouseEvent event){
        role=Role.LIBRARIAN;
        changeStage(event, "/logIn-View.fxml");
    }
    @FXML
    private void administratorMouseClick(MouseEvent event){
        role=Role.ADMIN;
        changeStage(event, "/logIn-View.fxml");
    }
    public void changeStage(MouseEvent event,String name) {
        try{
            Stage currentStage = (Stage) ((Node)event.getSource()).getScene().getWindow();
            currentStage.hide();

            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(name));
            Parent root = loader.load();
            Stage nextStage = new Stage();
            nextStage.setScene(new Scene(root));

            nextStage.initModality(Modality.WINDOW_MODAL);
            nextStage.initOwner(currentStage);

            nextStage.showAndWait();
            currentStage.show();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
