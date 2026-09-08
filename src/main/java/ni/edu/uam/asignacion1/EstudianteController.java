package ni.edu.uam.asignacion1;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class EstudianteController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtApellido;

    @FXML
    private TextField txtCarnet;

    @FXML
    private TextField txtCarrera;

    @FXML
    private TextField txtEdad;

    @FXML
    private TextArea txtAreaRegistros;


    @FXML
    public void guardarEstudiante() {

        // Validar que ningún campo esté vacío
        if (txtNombre.getText().trim().isEmpty() ||
                txtApellido.getText().trim().isEmpty() ||
                txtCarnet.getText().trim().isEmpty() ||
                txtCarrera.getText().trim().isEmpty() ||
                txtEdad.getText().trim().isEmpty()) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Campos vacíos");
            alerta.setHeaderText("No se puede guardar el estudiante");
            alerta.setContentText("Por favor, complete todos los campos.");

            alerta.showAndWait();

            return;
        }


        // Obtener los datos
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String carnet = txtCarnet.getText();
        String carrera = txtCarrera.getText();
        String edad = txtEdad.getText();


        // Crear el registro
        String registro =
                "Nombre: " + nombre +
                        "\nApellido: " + apellido +
                        "\nCarnet: " + carnet +
                        "\nCarrera: " + carrera +
                        "\nEdad: " + edad +
                        "\n-----------------------------\n";


        // Agregarlo al TextArea
        txtAreaRegistros.appendText(registro);


        // Limpiar los campos después de guardar
        limpiarCampos();
    }


    @FXML
    public void limpiarCampos() {

        txtNombre.clear();
        txtApellido.clear();
        txtCarnet.clear();
        txtCarrera.clear();
        txtEdad.clear();
    }
}