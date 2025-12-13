package com.andreea.online_library.repository;

import com.andreea.online_library.connection.ConnectionFactory;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LogInController extends HelloController {
    @Override
    public void changeStage(MouseEvent event, String name) {
        super.changeStage(event, name);
    }
    @FXML
    private void SignInMouseClick(MouseEvent event) {
        try(Connection connection= ConnectionFactory.getConnection()){
            String sql="select count(*) from users where email=? and password=?";
            PreparedStatement statement1 = connection.prepareStatement(sql);
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
}
