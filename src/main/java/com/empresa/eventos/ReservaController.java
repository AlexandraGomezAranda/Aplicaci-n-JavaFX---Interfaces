package com.empresa.eventos;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Controlador de la ventana de reserva.
 * Recoge los datos del formulario y los valida al pulsar el botón.
 */
public class ReservaController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtApellido1;
    @FXML private TextField txtApellido2;
    @FXML private TextField txtEmpresa;
    @FXML private TextField txtCorreo;
    @FXML private TextField txtAcomp;
    @FXML private TextArea  txtObservaciones;
    @FXML private Label     lblEstado;

    /**
     * Se ejecuta al pulsar el botón "Reservar".
     * Valida que ningún campo esté vacío y que el correo tenga el formato XXXX@XXXX.es
     */
    @FXML
    private void onReservar() {

        // 1) Validar que ningún campo esté vacío
        if (!Validador.campoNoVacio(txtNombre.getText())
         || !Validador.campoNoVacio(txtApellido1.getText())
         || !Validador.campoNoVacio(txtApellido2.getText())
         || !Validador.campoNoVacio(txtEmpresa.getText())
         || !Validador.campoNoVacio(txtCorreo.getText())
         || !Validador.campoNoVacio(txtAcomp.getText())
         || !Validador.campoNoVacio(txtObservaciones.getText())) {

            mostrarAlerta(AlertType.WARNING, "Campos vacíos",
                    "Todos los campos son obligatorios. Por favor, complétalos.");
            return;
        }

        // 2) Validar formato del correo electrónico
        if (!Validador.correoValido(txtCorreo.getText())) {
            mostrarAlerta(AlertType.WARNING, "Correo inválido",
                    "El correo electrónico debe tener la estructura usuario@dominio.es");
            return;
        }

        // 3) Validar número de acompañantes (entero >= 0)
        if (!Validador.numAcompanantesValido(txtAcomp.getText())) {
            mostrarAlerta(AlertType.WARNING, "Acompañantes inválidos",
                    "El número de acompañantes debe ser un entero igual o mayor que 0.");
            return;
        }

        // 4) Todo correcto -> crear la reserva
        Reserva reserva = new Reserva(
                txtNombre.getText().trim(),
                txtApellido1.getText().trim(),
                txtApellido2.getText().trim(),
                txtEmpresa.getText().trim(),
                txtCorreo.getText().trim(),
                Integer.parseInt(txtAcomp.getText().trim()),
                txtObservaciones.getText().trim()
        );

        lblEstado.setText("¡Reserva confirmada! " + reserva);

        mostrarAlerta(AlertType.INFORMATION, "Reserva realizada",
                "Se ha confirmado la reserva para " + reserva.getNombre()
                        + " " + reserva.getApellido1());
    }

    private void mostrarAlerta(AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}