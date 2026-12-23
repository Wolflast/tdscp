package umu.tds.vista;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

public class PrincipalControllerView {

    @FXML
    private Button CalendarioButton;

    @FXML
    private MenuItem MenuManual;

    @FXML
    private MenuItem MenuSalir;

    @FXML
    private Button alertasButton;

    @FXML
    private BarChart<?, ?> barChart;

    @FXML
    private TableColumn<?, ?> categoriaColumn;

    @FXML
    private ComboBox<?> categoriaComboBox;

    @FXML
    private TableColumn<?, ?> clienteColumn;

    @FXML
    private ComboBox<?> clienteComboBox;

    @FXML
    private TableColumn<?, ?> conceptoColumn;

    @FXML
    private TextField conceptoTextField;

    @FXML
    private TableColumn<?, ?> cuentaColumn;

    @FXML
    private ComboBox<?> cuentaComboBox;

    @FXML
    private Button eliminarGastoButton;

    @FXML
    private TableColumn<?, ?> fechaColumn;

    @FXML
    private DatePicker fechaGastoDatePicker;

    @FXML
    private Button filtroButton;

    @FXML
    private Button generarGastoButton;

    @FXML
    private Button hAlertasButton;

    @FXML
    private TableColumn<?, ?> importeColumn;

    @FXML
    private TextField importeTextField;

    @FXML
    private Button lComandosButton;

    @FXML
    private Button limpiarFiltroButton;

    @FXML
    private MenuItem menuCategorias;

    @FXML
    private MenuItem menuCuentas;

    @FXML
    private MenuItem menuExportar;

    @FXML
    private MenuItem menuImportar;

    @FXML
    private PieChart pieChart;

    @FXML
    private StackPane stackCentral;

    @FXML
    private TableView<?> tablaGastos;

    @FXML
    private ScrollPane vistaDashboard;

    @FXML
    void abrirAlertas(ActionEvent event) {
    	GestorDeEscenas.INSTANCE.abrirVentanaGestionAlertas();
    }

    @FXML
    void abrirCalendario(ActionEvent event) {

    }

    @FXML
    void abrirCategorias(ActionEvent event) {

    }

    @FXML
    void abrirCuentas(ActionEvent event) {
    	GestorDeEscenas.INSTANCE.abrirVentanaCrearCuenta();
    }

    @FXML
    void abrirFiltro(ActionEvent event) {
    	GestorDeEscenas.INSTANCE.abrirVentanaEditarFiltros();
    }

    @FXML
    void abrirHAlertas(ActionEvent event) {
    	GestorDeEscenas.INSTANCE.abrirVentanaHistorialAlertas();
    }

    @FXML
    void abrirLComandosButton(ActionEvent event) {
    	GestorDeEscenas.INSTANCE.abrirVentanaTerminal();
    }

    @FXML
    void abrirManual(ActionEvent event) {

    }

    @FXML
    void eliminarGasto(ActionEvent event) {

    }

    @FXML
    void exportar(ActionEvent event) {

    }

    @FXML
    void guardarGasto(ActionEvent event) {

    }

    @FXML
    void importar(ActionEvent event) {

    }

    @FXML
    void limpiarFiltro(ActionEvent event) {

    }

    @FXML
    void salir(ActionEvent event) {
    	Platform.exit();
    }

}
