package ni.edu.uam.asignacion1;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ContextMenu;
import javafx.scene.input.ContextMenuEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuController {

    public ContextMenu contextMenu;

    public void abrirEstudiantes(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("registro-estudiantes.fxml")
            );

            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Registro de Estudiantes");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void abrirPeliculas(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("registro-peliculas.fxml")
            );

            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Registro de Películas");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void mostrarDesarrollador(ActionEvent event) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Desarrollador");
        alerta.setHeaderText("Información del desarrollador");

        alerta.setContentText(
                "Desarrollador: Patricia Oquist Talavera\n" +
                        "Asignación Evaluada #1\n" +
                        "Construcción de interfaz gráfica funcional en JavaFX"
        );

        alerta.showAndWait();
    }

    public void mostrarAcercaDe(ActionEvent event) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Acerca de");
        alerta.setHeaderText("Sistema de Registros");

        alerta.setContentText(
                "Aplicación desarrollada en JavaFX.\n\n" +
                        "Permite registrar estudiantes y películas."
        );

        alerta.showAndWait();
    }

    public void mostrarContextMenu(ContextMenuEvent event) {

        contextMenu.show(
                ((javafx.scene.Node) event.getSource()),
                event.getScreenX(),
                event.getScreenY()
        );
    }
}