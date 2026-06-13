package com.citas.modelo;

public class Paciente {
    // Atributos privados (Encapsulamiento)
    private int idPaciente;
    private String documento;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;

    // Constructor vacío (Obligatorio por buena práctica)
    public Paciente() {
    }

    // Constructor con parámetros (Para un paciente nuevo sin ID)
    public Paciente(String documento, String nombre, String apellido, String telefono, String correo) {
        this.documento = documento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Constructor completo
    public Paciente(int idPaciente, String documento, String nombre, String apellido, String telefono, String correo) {
        this.idPaciente = idPaciente;
        this.documento = documento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Métodos Getters y Setters (Estándar de codificación)
    public int getIdPaciente() { return idPaciente; }
    public void setIdPaciente(int idPaciente) { this.idPaciente = idPaciente; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}