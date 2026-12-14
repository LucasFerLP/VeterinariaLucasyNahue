package com.veterinaria.model;

public class Adoptante extends PersonaBase {
    public static final int EDAD_MINIMA = 18;

    private final String dni;
    private int edad;
    private String direccion;

    public Adoptante(String nombre, String dni, int edad, String direccion) {
        super(nombre);
        this.dni = dni;
        this.edad = edad;
        this.direccion = direccion;
    }

    public String getDni() {
        return dni;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean esMayorDeEdad() {
        return edad >= EDAD_MINIMA;
    }

    @Override
    public String getIdentificacion() {
        return dni;
    }

    @Override
    public String getRol() {
        return "Adoptante";
    }
}
