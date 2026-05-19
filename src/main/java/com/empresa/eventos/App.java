package com.empresa.eventos;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Clase principal de la aplicacion JavaFX.
 * Carga la vista FXML y lanza la ventana de reserva de eventos.
 */
public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("reserva.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root);
        stage.setTitle("Reserva de evento");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}