module ni.edu.uam.asignacion1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.asignacion1 to javafx.fxml;
    exports ni.edu.uam.asignacion1;
}