package com.veterinaria.model;

public class Adoptante {
    private int id;
    private String nombre;
    private String dni;
    private int edad;
    private String direccion;

    public Adoptante(String nombre, String dni, int edad, String direccion) {
        this.nombre = nombre;
        this.dni = dni;
        this.edad = edad;
        this.direccion = direccion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public int getEdad() {
        return edad;
    }

    public String getDireccion() {
        return direccion;
    }
} 