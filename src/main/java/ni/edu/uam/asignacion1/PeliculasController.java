package ni.edu.uam.asignacion1;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class PeliculasController {

    @FXML
    private TextField txtTitulo;

    @FXML
    private TextField txtDirector;

    @FXML
    private TextField txtGenero;

    @FXML
    private TextField txtAnio;

    @FXML
    private TextField txtDuracion;

    @FXML
    private TableView<Pelicula> tablaPeliculas;

    @FXML
    private TableColumn<Pelicula, String> colTitulo;

    @FXML
    private TableColumn<Pelicula, String> colDirector;

    @FXML
    private TableColumn<Pelicula, String> colGenero;

    @FXML
    private TableColumn<Pelicula, String> colAnio;

    @FXML
    private TableColumn<Pelicula, String> colDuracion;


    @FXML
    public void initialize() {

        // Configurar las columnas de la tabla
        colTitulo.setCellValueFactory(
                datos -> datos.getValue().tituloProperty()
        );

        colDirector.setCellValueFactory(
                datos -> datos.getValue().directorProperty()
        );

        colGenero.setCellValueFactory(
                datos -> datos.getValue().generoProperty()
        );

        colAnio.setCellValueFactory(
                datos -> datos.getValue().anioProperty()
        );

        colDuracion.setCellValueFactory(
                datos -> datos.getValue().duracionProperty()
        );


        // Datos por defecto
        ObservableList<Pelicula> peliculas = FXCollections.observableArrayList(

                new Pelicula(
                        "Interestelar",
                        "Christopher Nolan",
                        "Ciencia ficción",
                        "2014",
                        "169"
                ),

                new Pelicula(
                        "Avatar",
                        "James Cameron",
                        "Ciencia ficción",
                        "2009",
                        "162"
                ),

                new Pelicula(
                        "Titanic",
                        "James Cameron",
                        "Romance",
                        "1997",
                        "195"
                ),

                new Pelicula(
                        "Inception",
                        "Christopher Nolan",
                        "Ciencia ficción",
                        "2010",
                        "148"
                )
        );

        tablaPeliculas.setItems(peliculas);


        // Detectar cuando se selecciona una película
        tablaPeliculas.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, anterior, peliculaSeleccionada) -> {

                    if (peliculaSeleccionada != null) {

                        txtTitulo.setText(peliculaSeleccionada.getTitulo());
                        txtDirector.setText(peliculaSeleccionada.getDirector());
                        txtGenero.setText(peliculaSeleccionada.getGenero());
                        txtAnio.setText(peliculaSeleccionada.getAnio());
                        txtDuracion.setText(peliculaSeleccionada.getDuracion());
                    }
                });
    }


    @FXML
    public void limpiarCampos() {

        txtTitulo.clear();
        txtDirector.clear();
        txtGenero.clear();
        txtAnio.clear();
        txtDuracion.clear();

        tablaPeliculas.getSelectionModel().clearSelection();
    }


    @FXML
    public void procesarInformacion() {

        // Validar campos vacíos
        if (txtTitulo.getText().trim().isEmpty() ||
                txtDirector.getText().trim().isEmpty() ||
                txtGenero.getText().trim().isEmpty() ||
                txtAnio.getText().trim().isEmpty() ||
                txtDuracion.getText().trim().isEmpty()) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);

            alerta.setTitle("Campos vacíos");
            alerta.setHeaderText("No se puede procesar la información");
            alerta.setContentText(
                    "Por favor, complete todos los campos de la película."
            );

            alerta.showAndWait();

            return;
        }


        // Mostrar información
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Información de película");
        alerta.setHeaderText("Película procesada correctamente");

        alerta.setContentText(
                "Título: " + txtTitulo.getText() +
                        "\nDirector: " + txtDirector.getText() +
                        "\nGénero: " + txtGenero.getText() +
                        "\nAño: " + txtAnio.getText() +
                        "\nDuración: " + txtDuracion.getText() + " minutos"
        );

        alerta.showAndWait();
    }


    // Clase interna para representar una película
    public static class Pelicula {

        private final javafx.beans.property.SimpleStringProperty titulo;
        private final javafx.beans.property.SimpleStringProperty director;
        private final javafx.beans.property.SimpleStringProperty genero;
        private final javafx.beans.property.SimpleStringProperty anio;
        private final javafx.beans.property.SimpleStringProperty duracion;


        public Pelicula(
                String titulo,
                String director,
                String genero,
                String anio,
                String duracion) {

            this.titulo = new javafx.beans.property.SimpleStringProperty(titulo);
            this.director = new javafx.beans.property.SimpleStringProperty(director);
            this.genero = new javafx.beans.property.SimpleStringProperty(genero);
            this.anio = new javafx.beans.property.SimpleStringProperty(anio);
            this.duracion = new javafx.beans.property.SimpleStringProperty(duracion);
        }


        public String getTitulo() {
            return titulo.get();
        }

        public javafx.beans.property.StringProperty tituloProperty() {
            return titulo;
        }


        public String getDirector() {
            return director.get();
        }

        public javafx.beans.property.StringProperty directorProperty() {
            return director;
        }


        public String getGenero() {
            return genero.get();
        }

        public javafx.beans.property.StringProperty generoProperty() {
            return genero;
        }


        public String getAnio() {
            return anio.get();
        }

        public javafx.beans.property.StringProperty anioProperty() {
            return anio;
        }


        public String getDuracion() {
            return duracion.get();
        }

        public javafx.beans.property.StringProperty duracionProperty() {
            return duracion;
        }
    }
}