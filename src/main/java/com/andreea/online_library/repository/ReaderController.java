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

public class ReaderController extends HelloController {
    @Override
    public void changeStage(MouseEvent event, String name) {
        super.changeStage(event, name);
    }
    @FXML
    private void readerSignInMouseClick(MouseEvent event) {
        changeStage(event,"/logIn-View.fxml");
    }
    @FXML
    private void readerRegisterMouseClick(MouseEvent event) {
        //changeStage(event,"register-View.fxml");
    }
}
