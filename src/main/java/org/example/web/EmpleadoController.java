package org.example.web;

import org.example.model.Empleado;
import org.example.service.EmpleadoService;
import org.example.service.ServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    @Autowired
    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping("/listar")
    public String listar(Model model) {
        try {
            model.addAttribute("empleados", empleadoService.listar());
        } catch (ServiceException e) {
            model.addAttribute("error", e.getMessage());
        }
        return "empleados";
    }

    @PostMapping("/insertar")
    public String insertar(@RequestParam String dni,
                           @RequestParam String nombre,
                           @RequestParam String sexo,
                           @RequestParam int categoria,
                           @RequestParam int anyos,
                           RedirectAttributes redirectAttributes) {
        try {
            empleadoService.insertar(new Empleado(dni, nombre, sexo, categoria, anyos));
        } catch (ServiceException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/empleados/listar";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam String dni,
                             @RequestParam String nombre,
                             @RequestParam String sexo,
                             @RequestParam int categoria,
                             @RequestParam int anyos,
                             RedirectAttributes redirectAttributes) {
        try {
            empleadoService.actualizar(new Empleado(dni, nombre, sexo, categoria, anyos));
        } catch (ServiceException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/empleados/listar";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam String dni,
                           RedirectAttributes redirectAttributes) {
        try {
            empleadoService.eliminar(dni);
        } catch (ServiceException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/empleados/listar";
    }
}