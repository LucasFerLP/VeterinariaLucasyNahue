package com.veterinaria.dao.impl;

import java.sql.Connection;
import java.sql.SQLException;

/** Bloque de codigo JDBC que recibe una conexion y devuelve un resultado de tipo R. */
@FunctionalInterface
interface OperacionJdbc<R> {
    R ejecutar(Connection conn) throws SQLException;
}
