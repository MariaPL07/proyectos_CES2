package org.example.ces21.models;

import java.util.List;

public class Paciente {

    private String nombre;
    private int edad;
    private String diagnostico;
    private double costoTratamiento;
    private List<Doctor> doctores;  // Relación uno a muchos con Doctor

    public Paciente(String nombre, int edad, String diagnostico, double costoTratamiento, List<Doctor> doctores) {
        this.nombre = nombre;
        this.edad = edad;
        this.diagnostico = diagnostico;
        this.costoTratamiento = costoTratamiento;
        this.doctores = doctores;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDiagnostico() {
        return diagnostico;
    }
    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public double getCostoTratamiento() {
        return costoTratamiento;
    }
    public void setCostoTratamiento(double costoTratamiento) {
        this.costoTratamiento = costoTratamiento;
    }

    public List<Doctor> getDoctores() {
        return doctores;
    }
    public void setDoctores(List<Doctor> doctores) {
        this.doctores = doctores;
    }
}




