package umu.tds.vista;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.Spinner;
import javafx.scene.layout.HBox;

public class EditarFiltrosControllerView {

    @FXML
    private Spinner<?> annoSpinner;

    @FXML
    private Button aplicarFiltroButton;

    @FXML
    private Button cancelarFiltroButton;

    @FXML
    private ListView<?> categoriasListView;

    @FXML
    private DatePicker desdeDatePicker;

    @FXML
    private CheckBox filtroCategoriaCheckBox;

    @FXML
    private CheckBox filtroIntervaloCheckBox;

    @FXML
    private CheckBox filtroMesCheckBox;

    @FXML
    private HBox filtroMesPanel;

    @FXML
    private DatePicker hastaDatePicker;

    @FXML
    private ComboBox<?> mesComboBox;

    @FXML
    void aplicarFiltro(ActionEvent event) {

    }

    @FXML
    void cancelarFiltro(ActionEvent event) {

    }

}
