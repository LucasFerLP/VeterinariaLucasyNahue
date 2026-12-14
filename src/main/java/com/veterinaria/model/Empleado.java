package com.veterinaria.model;

public class Empleado extends PersonaBase {
    private final String usuario;
    private final String password;

    public Empleado(String nombre, String usuario, String password) {
        super(nombre);
        this.usuario = usuario;
        this.password = password;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getPassword() {
        return password;
    }

    public boolean verificarPassword(String intento) {
        return password != null && password.equals(intento);
    }

    @Override
    public String getIdentificacion() {
        return usuario;
    }

    @Override
    public String getRol() {
        return "Empleado";
    }
}
