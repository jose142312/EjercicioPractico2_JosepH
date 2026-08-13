package com.medicare.config;

import java.util.Optional;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAdvice {
    @ModelAttribute("usuarioAutenticado")
    public String usuarioAutenticado(Authentication authentication) {
        return authentication == null ? null : authentication.getName();
    }

    @ModelAttribute("rolActual")
    public String rolActual(Authentication authentication) {
        if (authentication == null) return null;
        Optional<String> rol = authentication.getAuthorities().stream()
                .map(a -> a.getAuthority())
                .filter(a -> a.startsWith("ROLE_"))
                .map(a -> a.substring(5))
                .findFirst();
        return rol.orElse(null);
    }
}
