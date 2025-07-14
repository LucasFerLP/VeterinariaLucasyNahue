package com.veterinaria.model;

public interface EmailSenderI {
    void enviar(String origen, String destino, String asunto, String cuerpo);
} 