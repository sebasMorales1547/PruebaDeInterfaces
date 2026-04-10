package org.example;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class controller {

    @FXML
    public void irPrincipal(ActionEvent event) throws IOException {
        Parent principalRoot = FXMLLoader.load(getClass().getResource("src/main/resources/login.fxml"));
        Scene principalScene = new Scene(principalRoot);

        // Obtener el Stage actual
        Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();

        // Cambiar la escena
        window.setScene(principalScene);
        window.show();
    }

}
