package com.upiiz.EJE02.Services;

import com.upiiz.EJE02.Models.Paciente;
import com.upiiz.EJE02.Repositories.PacientesRepository;

import java.util.ArrayList;
import java.util.List;

public class PacientesService implements PacientesRepository {
    //Se requiere
    //1. Acceso a una base de datos - Aun no se maneja
    //2. Acceso a un listado en memoria

    private List<Paciente> pacientes;
    private int lastId = 0;

    public PacientesService() {
        pacientes = new ArrayList<>();
        pacientes.add(new Paciente(1, "Juan Pérez", "Hipertensión Arterial"));
        pacientes.add(new Paciente(2, "María López", "Diabetes tipo 2"));
        pacientes.add(new Paciente(3, "Carlos Hernández", "Asma"));
        pacientes.add(new Paciente(4, "Ana Martínez", "Gripe común"));
        pacientes.add(new Paciente(5, "Luis Rodríguez", "Gastritis"));
        pacientes.add(new Paciente(6, "Sofía Ramírez", "Migraña"));
        pacientes.add(new Paciente(7, "Pedro González", "Fractura de tibia"));
        pacientes.add(new Paciente(8, "Laura Fernández", "Alergia estacional"));
    }

    @Override
    public List<Paciente> findAll() {
        return pacientes;
    }

    @Override
    public Paciente getPaciente(int id) {

        return pacientes.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    @Override
    public void savePaciente(Paciente paciente) {
        lastId++;
        paciente.setId(pacientes.size()+1);
        pacientes.add(paciente);
    }

    @Override
    public void deletePaciente(int id) {
        pacientes.removeIf(m -> m.getId() == id);
    }

    @Override
    public void updatePaciente(Paciente paciente) {
        //Es por referencia
        Paciente p = getPaciente(paciente.getId());
        p.setName(paciente.getName());
        p.setDiagnostic(paciente.getDiagnostic());

    }

}
