package com.veterinaria.model;

public class EmailSender implements EmailSenderI {
    @Override
    public void enviar(String origen, String destino, String asunto, String cuerpo) {
        System.out.println("[EMAIL SIMULADO]");
        System.out.println("De: " + origen);
        System.out.println("Para: " + destino);
        System.out.println("Asunto: " + asunto);
        System.out.println("Cuerpo: " + cuerpo);
    }
} 