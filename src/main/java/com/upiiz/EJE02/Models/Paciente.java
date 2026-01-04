package com.upiiz.EJE02.Models;

public class Paciente {
    // id, nombre, diagnostico, acciones
    private int id;
    private String name;
    private String diagnostic;

    public Paciente(int id, String name, String diagnostic) {
        this.id = id;
        this.name = name;
        this.diagnostic = diagnostic;
    }

    public Paciente() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }
}
