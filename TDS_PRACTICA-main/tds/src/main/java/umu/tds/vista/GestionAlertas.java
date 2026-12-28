package umu.tds.vista;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;

public class GestionAlertas {

    @FXML
    private ComboBox<?> TipoAComboBox;

    @FXML
    private TableColumn<?, ?> cantidadAColumn;

    @FXML
    private TextField cantidadATextField;

    @FXML
    private TableColumn<?, ?> categoriaAColumn;

    @FXML
    private Button crearAlertaButton;

    @FXML
    private Button eliminarAlertaButton;

    @FXML
    private TableColumn<?, ?> estadoAColumn;

    @FXML
    private TableColumn<?, ?> tipoAColumn;

    @FXML
    void crearAlerta(ActionEvent event) {

    }

    @FXML
    void eliminarAlerta(ActionEvent event) {

    }

}
