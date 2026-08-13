package com.medicare.controllers;

import com.medicare.service.CitaMedicaService;
import com.medicare.service.UsuarioService;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {
    private final CitaMedicaService citaService;
    private final UsuarioService usuarioService;

    public ConsultaController(CitaMedicaService citaService, UsuarioService usuarioService) {
        this.citaService = citaService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String consultas(Model model,
            @RequestParam(required = false) Boolean activa,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin,
            @RequestParam(required = false) String especialidad,
            @RequestParam(required = false) String rol) {

        if (activa != null) model.addAttribute("resultadoEstado", citaService.buscarPorEstado(activa));
        if (inicio != null && fin != null) model.addAttribute("resultadoRango", citaService.buscarPorRango(inicio, fin));
        if (especialidad != null && !especialidad.isBlank()) model.addAttribute("resultadoEspecialidad", citaService.buscarPorEspecialidad(especialidad.trim()));
        if (rol != null && !rol.isBlank()) model.addAttribute("resultadoUsuarios", usuarioService.buscarPorRol(rol.trim()));

        model.addAttribute("citasActivas", citaService.contarActivas());
        model.addAttribute("activa", activa);
        model.addAttribute("inicio", inicio);
        model.addAttribute("fin", fin);
        model.addAttribute("especialidad", especialidad);
        model.addAttribute("rolBuscado", rol);
        return "consultas/index";
    }
}
