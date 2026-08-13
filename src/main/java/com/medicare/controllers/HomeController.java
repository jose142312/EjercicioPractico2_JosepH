package com.medicare.controllers;

import com.medicare.domain.Rol;
import com.medicare.domain.Usuario;
import com.medicare.service.RolService;
import com.medicare.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {
    private final UsuarioService usuarioService;
    private final RolService rolService;

    public HomeController(UsuarioService usuarioService, RolService rolService) {
        this.usuarioService = usuarioService;
        this.rolService = rolService;
    }

    @GetMapping("/")
    public String inicio() { return "index"; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/admin/inicio")
    public String adminInicio() { return "admin-inicio"; }

    @GetMapping("/registro")
    public String registro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(@Valid @ModelAttribute Usuario usuario,
                            BindingResult result,
                            Model model,
                            RedirectAttributes flash) {
        if (usuario.getPassword() == null || usuario.getPassword().length() < 5) {
            result.rejectValue("password", "password.corta", "La contrasena debe tener al menos 5 caracteres");
        }
        if (usuarioService.emailEnUso(usuario.getEmail(), null)) {
            result.rejectValue("email", "email.duplicado", "Este correo ya esta registrado");
        }
        Rol paciente = rolService.buscarPorNombre("PACIENTE").orElse(null);
        if (paciente == null) {
            model.addAttribute("errorSistema", "No existe el rol PACIENTE. Ejecute primero el script de base de datos.");
            return "registro";
        }
        usuario.setRol(paciente);
        usuario.setActivo(true);
        if (result.hasErrors()) return "registro";
        usuarioService.crear(usuario, true);
        flash.addFlashAttribute("mensaje", "Registro completado. Ya puede iniciar sesion.");
        return "redirect:/login";
    }

    @GetMapping("/acceso-denegado")
    public String accesoDenegado() { return "error/403"; }
}
