package com.veterinaria;

import com.veterinaria.database.DatabaseManager;

import java.util.UUID;

/** Apunta la aplicacion a una base H2 en memoria para que los tests no toquen la base real. */
public final class BaseDatosDePrueba {
    private BaseDatosDePrueba() {
    }

    public static void configurar() {
        System.setProperty("veterinaria.db.url", "jdbc:h2:mem:veterinaria_test;DB_CLOSE_DELAY=-1");
        DatabaseManager.getInstance();
    }

    /** DNI unico para que cada test trabaje con un adoptante propio. */
    public static String dniUnico() {
        return "T" + UUID.randomUUID().toString().substring(0, 8);
    }
}
