package org.example.web;

import org.example.model.Nomina;
import org.example.service.NominaService;
import org.example.service.ServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/nominas")
public class NominaController {

    private final NominaService nominaService;

    @Autowired
    public NominaController(NominaService nominaService) {
        this.nominaService = nominaService;
    }

    @GetMapping("/listar")
    public String listar(Model model) {
        try {
            model.addAttribute("nominas", nominaService.listar());
        } catch (ServiceException e) {
            model.addAttribute("error", e.getMessage());
        }
        return "nominas";
    }

    @PostMapping("/insertar")
    public String insertar(@RequestParam String dni,
                           @RequestParam BigDecimal sueldo,
                           RedirectAttributes redirectAttributes) {
        try {
            nominaService.insertar(new Nomina(dni, sueldo));
        } catch (ServiceException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/nominas/listar";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam String dni,
                             @RequestParam BigDecimal sueldo,
                             RedirectAttributes redirectAttributes) {
        try {
            nominaService.actualizar(new Nomina(dni, sueldo));
        } catch (ServiceException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/nominas/listar";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam String dni,
                           RedirectAttributes redirectAttributes) {
        try {
            nominaService.eliminar(dni);
        } catch (ServiceException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/nominas/listar";
    }
}