package com.uao.parcialpoo;

public class Estudiante extends Persona {
    private final String numeroEstudiante;
    private final String grado;

    public Estudiante(String nombre, String direccion, String telefono, String fechaNacimiento,
                     String numeroEstudiante, String grado) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.numeroEstudiante = numeroEstudiante;
        this.grado = grado;
    }

    @Override
    public String toString() {
        return super.toString() + ", Número: " + numeroEstudiante + ", Grado: " + grado;
    }
}