package umu.tds.vista;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import umu.tds.apps.App;

public enum GestorDeEscenas {
	
	INSTANCE;
	
	private Scene scenePrincipal;
	private Stage stagePrincipal;
	
	public void inicializar(Stage stage) {
		this.stagePrincipal = stage;
	}
	
	public void abrirVentanaPrincipal() {
        try {
			this.scenePrincipal = new Scene(loadFXML("Principal"));
			this.stagePrincipal.setScene(scenePrincipal);
			this.stagePrincipal.show();
			
		} catch (IOException e) {
			throw new IllegalStateException("No se pudo cargar la ventana principal", e);
		}
    }
	
	public void abrirVentanaCrearCuenta() {
		abrirVentana("CrearCuenta", "Crear Cuenta");
	}

	public void abrirVentanaEditarFiltros() {
		abrirVentana("EditarFiltros", "Edición Filtros");
	}

	public void abrirVentanaGestionAlertas() {
		abrirVentana("GestionAlertas", "Gestión Alertas");
	}

	public void abrirVentanaHistorialAlertas() {
		abrirVentana("HistorialAlertas", "Historial de Alertas");
	}

	public void abrirVentanaTerminal() {
		abrirVentana("Terminal", "Terminar GUI");
	}

	public void abrirVentana(String fxml, String title) {
		
		Scene scene;
		try {
			scene = new Scene(loadFXML(fxml));
			Stage stage = new Stage();
			stage.setScene(scene);
			stage.setTitle(title);
			stage.showAndWait();
			
		} catch (IOException e) {
			throw new IllegalArgumentException("No se pudo cargar la ventana: " + fxml, e);
		}
		
	}
	

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/umu/tds/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }
	
	

}
