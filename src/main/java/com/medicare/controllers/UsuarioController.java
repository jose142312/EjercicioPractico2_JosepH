package com.medicare.controllers;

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
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;
    private final RolService rolService;

    public UsuarioController(UsuarioService usuarioService, RolService rolService) {
        this.usuarioService = usuarioService;
        this.rolService = rolService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listar());
        return "usuarios/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        Usuario usuario = new Usuario();
        usuario.setActivo(true);
        usuario.setRol(new com.medicare.domain.Rol());
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolService.listar());
        model.addAttribute("esEdicion", false);
        return "usuarios/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Usuario usuario,
                          BindingResult result,
                          Model model,
                          RedirectAttributes flash) {
        boolean edicion = usuario.getId() != null;
        if (!edicion && (usuario.getPassword() == null || usuario.getPassword().length() < 5)) {
            result.rejectValue("password", "password.corta", "La contrasena debe tener al menos 5 caracteres");
        }
        if (usuario.getRol() == null || usuario.getRol().getId() == null) {
            result.rejectValue("rol", "rol.requerido", "Seleccione un rol");
        }
        if (usuarioService.emailEnUso(usuario.getEmail(), usuario.getId())) {
            result.rejectValue("email", "email.duplicado", "Este correo ya esta registrado");
        }
        if (result.hasErrors()) {
            model.addAttribute("roles", rolService.listar());
            model.addAttribute("esEdicion", edicion);
            return "usuarios/formulario";
        }
        usuario.setRol(rolService.buscarPorId(usuario.getRol().getId()).orElseThrow());
        if (edicion) {
            usuarioService.actualizar(usuario.getId(), usuario);
            flash.addFlashAttribute("mensaje", "Usuario actualizado correctamente.");
        } else {
            usuarioService.crear(usuario, true);
            flash.addFlashAttribute("mensaje", "Usuario creado correctamente. Se intento enviar el correo de bienvenida.");
        }
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        return usuarioService.buscarPorId(id).map(usuario -> {
            usuario.setPassword("");
            model.addAttribute("usuario", usuario);
            model.addAttribute("roles", rolService.listar());
            model.addAttribute("esEdicion", true);
            return "usuarios/formulario";
        }).orElseGet(() -> {
            flash.addFlashAttribute("error", "Usuario no encontrado.");
            return "redirect:/usuarios";
        });
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model, RedirectAttributes flash) {
        return usuarioService.buscarPorId(id).map(usuario -> {
            model.addAttribute("usuario", usuario);
            return "usuarios/detalle";
        }).orElseGet(() -> {
            flash.addFlashAttribute("error", "Usuario no encontrado.");
            return "redirect:/usuarios";
        });
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        usuarioService.eliminar(id);
        flash.addFlashAttribute("mensaje", "Usuario eliminado.");
        return "redirect:/usuarios";
    }
}
