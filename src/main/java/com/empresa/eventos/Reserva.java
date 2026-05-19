package com.empresa.eventos;

/**
 * Modelo que representa una reserva de evento.
 * Contiene los datos del asistente que reserva la plaza.
 */
public class Reserva {

    private String nombre;
    private String apellido1;
    private String apellido2;
    private String empresa;
    private String correo;
    private int numAcompanantes;
    private String observaciones;

    public Reserva(String nombre, String apellido1, String apellido2,
                   String empresa, String correo, int numAcompanantes,
                   String observaciones) {
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.empresa = empresa;
        this.correo = correo;
        this.numAcompanantes = numAcompanantes;
        this.observaciones = observaciones;
    }

    public String getNombre()         { return nombre; }
    public String getApellido1()      { return apellido1; }
    public String getApellido2()      { return apellido2; }
    public String getEmpresa()        { return empresa; }
    public String getCorreo()         { return correo; }
    public int getNumAcompanantes()   { return numAcompanantes; }
    public String getObservaciones()  { return observaciones; }

    @Override
    public String toString() {
        return "Reserva: " + nombre + " " + apellido1 + " " + apellido2 +
               " (" + empresa + ") - " + correo +
               " - Acompañantes: " + numAcompanantes;
    }
}