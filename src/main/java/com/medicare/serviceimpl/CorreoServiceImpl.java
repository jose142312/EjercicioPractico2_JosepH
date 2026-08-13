package com.medicare.serviceimpl;

import com.medicare.domain.Usuario;
import com.medicare.service.CorreoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class CorreoServiceImpl implements CorreoService {
    private static final Logger log = LoggerFactory.getLogger(CorreoServiceImpl.class);
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username:}")
    private String remitente;

    public CorreoServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public boolean enviarBienvenida(Usuario usuario) {
        if (remitente == null || remitente.isBlank()) {
            log.warn("Correo de bienvenida no enviado: configure MAIL_USERNAME y MAIL_PASSWORD.");
            return false;
        }
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setFrom(remitente);
            mensaje.setTo(usuario.getEmail());
            mensaje.setSubject("Bienvenido(a) a MediCare");
            mensaje.setText("Hola " + usuario.getNombre() + ",\n\n"
                    + "Tu registro en MediCare fue realizado correctamente.\n"
                    + "Rol asignado: " + usuario.getRol().getNombre() + ".\n\n"
                    + "Gracias por utilizar nuestros servicios de salud.");
            mailSender.send(mensaje);
            return true;
        } catch (Exception ex) {
            log.error("No fue posible enviar el correo de bienvenida a {}: {}", usuario.getEmail(), ex.getMessage());
            return false;
        }
    }
}
