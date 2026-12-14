package com.veterinaria.dto;

/** Transfer Object de Adoptante: solo datos, sin logica de negocio. */
public class AdoptanteDTO {
    private int id;
    private String nombre;
    private String dni;
    private int edad;
    private String direccion;

    public AdoptanteDTO() {
    }

    public AdoptanteDTO(int id, String nombre, String dni, int edad, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.dni = dni;
        this.edad = edad;
        this.direccion = direccion;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}
