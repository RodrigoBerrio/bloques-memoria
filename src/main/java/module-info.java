module co.edu.univalle.memoria {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.univalle.memoria to javafx.fxml;
    exports co.edu.univalle.memoria;
}