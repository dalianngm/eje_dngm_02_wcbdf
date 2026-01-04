package com.upiiz.EJE02.Controllers;

import com.upiiz.EJE02.Models.Paciente;
import org.springframework.ui.Model;
import com.upiiz.EJE02.Services.PacientesService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PacientesController {
    //Mostrar el listado de pacientes
    PacientesService pacientesService = new PacientesService();
    @GetMapping("/pacientes")
    public String pacientes(Model model) {
        model.addAttribute("pacientes", pacientesService.findAll());
        return "pacientes-listado";
    }

    //Guardar una mascota
    @GetMapping("/pacientes/agregar")
    //1. Mostrar el formulario de agregar
    public String nuevoPacienteFormulario(Model model)
    {
        Paciente paciente = new Paciente();
        model.addAttribute("paciente", paciente);
        return "pacientes-agregar";
    }

    //2. Guardar la mascota y redireccionar al listado
    @PostMapping("/pacientes/agregar")
    public String nuevoPacienteAgregar(@ModelAttribute("paciente") Paciente paciente)
    {
        pacientesService.savePaciente(paciente);
        return "redirect:/pacientes";
    }

    //Eliminar mascota
    //1. Mostrar paciente en el formulario
    @GetMapping("/pacientes/eliminar/{id}")
    public String eliminarMascotaFormulario(@PathVariable int id, Model model)
    {
        Paciente paciente = pacientesService.getPaciente(id);
        if (paciente != null) {
            model.addAttribute("paciente", paciente);
            return "pacientes-eliminar";
        }
        else return "pacientes-eliminar";
    }

    //2. Eliminar el paciente y redireccionar al listado
    @PostMapping("/pacientes/eliminar")
    public String eliminarPaciente(@ModelAttribute("paciente") Paciente paciente)
    {
        System.out.println("eliminando paciente: " + paciente.getId());
        pacientesService.deletePaciente(paciente.getId());
        return "redirect:/pacientes";
    }

    //Actualizar un paciente
    //1. Mostrar el formulario para actualizar
    @GetMapping("/pacientes/actualizar/{id}")
    public String actualizarPacienteFormulario(@PathVariable int id, Model model)
    {
        Paciente paciente = pacientesService.getPaciente(id);
        if (paciente != null)
        {
            model.addAttribute("paciente", paciente);
            return "pacientes-actualizar";
        }
        else return "redirect:/pacientes";

    }
    //2. Actualizar y redireccionar al listado
    @PostMapping("/pacientes/actualizar")
    public String actualizarPaciente(@ModelAttribute("paciente") Paciente paciente)
    {
        pacientesService.updatePaciente(paciente);
        return "redirect:/pacientes";
    }
}
