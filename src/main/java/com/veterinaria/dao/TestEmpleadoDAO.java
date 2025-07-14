package com.veterinaria.dao;

import com.veterinaria.model.Empleado;

public class TestEmpleadoDAO {
    public static void main(String[] args) {
        EmpleadoDAO empleadoDAO = new EmpleadoDAO();

        // Registrar un nuevo empleado
        Empleado nuevo = new Empleado("Juan Perez", "juanp", "1234");
        boolean registrado = empleadoDAO.registrarEmpleado(nuevo);
        System.out.println("Empleado registrado: " + registrado);

        // Intentar login con los datos correctos
        Empleado logueado = empleadoDAO.buscarPorUsuarioYPassword("juanp", "1234");
        if (logueado != null) {
            System.out.println("Login exitoso: " + logueado.getNombre());
        } else {
            System.out.println("Login fallido");
        }

        // Intentar login con datos incorrectos
        Empleado logueadoFail = empleadoDAO.buscarPorUsuarioYPassword("juanp", "malpass");
        if (logueadoFail != null) {
            System.out.println("Login exitoso (no debería): " + logueadoFail.getNombre());
        } else {
            System.out.println("Login fallido (correcto)");
        }
    }
} 