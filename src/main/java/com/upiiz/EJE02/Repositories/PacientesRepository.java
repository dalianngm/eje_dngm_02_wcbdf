package com.upiiz.EJE02.Repositories;

import com.upiiz.EJE02.Models.Paciente;
import java.util.List;

public interface PacientesRepository {
    //Regresar todas las mascotas
    public List<Paciente> findAll();
    //Regresar una mascota por id
    public Paciente getPaciente(int id);
    //Agregar una mascota
    public void savePaciente(Paciente paciente);
    //Eliminar una mascota
    public void deletePaciente(int id);
    //Actualizar una mascota
    public void updatePaciente(Paciente paciente);
}
