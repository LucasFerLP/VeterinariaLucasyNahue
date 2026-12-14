package com.veterinaria.service;

import com.veterinaria.dao.EmpleadoDAO;
import com.veterinaria.dao.impl.EmpleadoDAOImpl;
import com.veterinaria.dto.EmpleadoDTO;
import com.veterinaria.exception.AutenticacionException;
import com.veterinaria.exception.DAOException;
import com.veterinaria.mapper.EntidadMapper;
import com.veterinaria.model.Empleado;
import com.veterinaria.session.SesionEmpleado;

import java.util.Optional;

/** Login, registro y cierre de sesion de empleados. */
public class EmpleadoService {
    private final EmpleadoDAO empleadoDAO;

    public EmpleadoService() {
        this(new EmpleadoDAOImpl());
    }

    public EmpleadoService(EmpleadoDAO empleadoDAO) {
        this.empleadoDAO = empleadoDAO;
    }

    // valida las credenciales y abre la sesion del empleado. //
    public Empleado iniciarSesion(String usuario, String password) throws AutenticacionException, DAOException {
        Optional<EmpleadoDTO> dto = empleadoDAO.buscarPorUsuario(usuario);
        if (dto.isEmpty()) {
            throw new AutenticacionException("Usuario o contraseña incorrectos");
        }
        Empleado empleado = EntidadMapper.toEntidad(dto.get());
        if (!empleado.verificarPassword(password)) {
            throw new AutenticacionException("Usuario o contraseña incorrectos");
        }
        SesionEmpleado.getInstance().iniciar(empleado);
        return empleado;
    }

    public Empleado registrar(String nombre, String usuario, String password)
            throws AutenticacionException, DAOException {
        if (estaVacio(nombre) || estaVacio(usuario) || estaVacio(password)) {
            throw new AutenticacionException("Nombre, usuario y contraseña son obligatorios");
        }
        if (empleadoDAO.buscarPorUsuario(usuario.trim()).isPresent()) {
            throw new AutenticacionException("El usuario '" + usuario + "' ya existe");
        }
        Empleado empleado = new Empleado(nombre.trim(), usuario.trim(), password);
        empleado.setId(empleadoDAO.insertar(EntidadMapper.toDTO(empleado)));
        return empleado;
    }

    public void cerrarSesion() {
        SesionEmpleado.getInstance().cerrar();
    }

    private boolean estaVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
