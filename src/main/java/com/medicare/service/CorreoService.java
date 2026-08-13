package com.medicare.service;

import com.medicare.domain.Usuario;

public interface CorreoService {
    boolean enviarBienvenida(Usuario usuario);
}
