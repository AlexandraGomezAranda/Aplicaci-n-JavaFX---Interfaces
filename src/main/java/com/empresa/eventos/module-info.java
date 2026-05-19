module com.empresa.eventos {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.empresa.eventos to javafx.fxml;
    exports com.empresa.eventos;
}
