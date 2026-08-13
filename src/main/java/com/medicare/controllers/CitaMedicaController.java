package com.medicare.controllers;

import com.medicare.domain.CitaMedica;
import com.medicare.service.CitaMedicaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/citas")
public class CitaMedicaController {
    private final CitaMedicaService citaService;

    public CitaMedicaController(CitaMedicaService citaService) { this.citaService = citaService; }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("citas", citaService.listar());
        return "citas/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        CitaMedica cita = new CitaMedica();
        cita.setActiva(true);
        model.addAttribute("cita", cita);
        return "citas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("cita") CitaMedica cita,
                          BindingResult result,
                          RedirectAttributes flash) {
        if (result.hasErrors()) return "citas/formulario";
        citaService.guardar(cita);
        flash.addFlashAttribute("mensaje", "Cita guardada correctamente.");
        return "redirect:/citas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        return citaService.buscarPorId(id).map(cita -> {
            model.addAttribute("cita", cita);
            return "citas/formulario";
        }).orElseGet(() -> {
            flash.addFlashAttribute("error", "Cita no encontrada.");
            return "redirect:/citas";
        });
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model, RedirectAttributes flash) {
        return citaService.buscarPorId(id).map(cita -> {
            model.addAttribute("cita", cita);
            return "citas/detalle";
        }).orElseGet(() -> {
            flash.addFlashAttribute("error", "Cita no encontrada.");
            return "redirect:/citas";
        });
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        citaService.eliminar(id);
        flash.addFlashAttribute("mensaje", "Cita eliminada.");
        return "redirect:/citas";
    }
}
