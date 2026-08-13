package com.medicare.controllers;

import com.medicare.domain.Rol;
import com.medicare.service.RolService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/roles")
public class RolController {
    private final RolService rolService;

    public RolController(RolService rolService) { this.rolService = rolService; }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("roles", rolService.listar());
        return "roles/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("rol", new Rol());
        return "roles/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Rol rol, BindingResult result, RedirectAttributes flash) {
        if (result.hasErrors()) return "roles/formulario";
        rolService.guardar(rol);
        flash.addFlashAttribute("mensaje", "Rol guardado correctamente.");
        return "redirect:/roles";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        return rolService.buscarPorId(id).map(rol -> {
            model.addAttribute("rol", rol);
            return "roles/formulario";
        }).orElseGet(() -> {
            flash.addFlashAttribute("error", "Rol no encontrado.");
            return "redirect:/roles";
        });
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model, RedirectAttributes flash) {
        return rolService.buscarPorId(id).map(rol -> {
            model.addAttribute("rol", rol);
            model.addAttribute("cantidadUsuarios", rolService.contarUsuarios(id));
            return "roles/detalle";
        }).orElseGet(() -> {
            flash.addFlashAttribute("error", "Rol no encontrado.");
            return "redirect:/roles";
        });
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        if (rolService.contarUsuarios(id) > 0) {
            flash.addFlashAttribute("error", "No se puede eliminar el rol porque tiene usuarios asociados.");
        } else {
            rolService.eliminar(id);
            flash.addFlashAttribute("mensaje", "Rol eliminado.");
        }
        return "redirect:/roles";
    }
}
