package umu.tds.apps;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import umu.tds.vista.GestorDeEscenas;


import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        
    	GestorDeEscenas gestor = GestorDeEscenas.INSTANCE;
    	gestor.inicializar(stage);
    	gestor.abrirVentanaPrincipal();
    	
    }

    public static void main(String[] args) {
        launch();
    }

}