package com.uao.parcialpoo;

import java.util.ArrayList;
import java.util.List;

public class Colegio {
    private List<Profesor> profesores;
    private List<Estudiante> estudiantes;

    public Colegio() {
        this.profesores = new ArrayList<>();
        this.estudiantes = new ArrayList<>();
    }

    public void agregarProfesor(Profesor profesor) {
        profesores.add(profesor);
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public void reporteEstudiantes() {
        System.out.println("\n=== REPORTE DE ESTUDIANTES ===");
        for (Estudiante e : estudiantes) {
            System.out.println(e);
        }
    }

    public void reporteProfesoresPorSalario() {
        System.out.println("\n=== REPORTE DE PROFESORES POR SALARIO ===");
        profesores.sort((p1, p2) -> Double.compare(p1.calcularSalarioTotal(), p2.calcularSalarioTotal()));
        double totalPrestaciones = 0;
        for (Profesor p : profesores) {
            System.out.println(p);
            totalPrestaciones += p.calcularPrestaciones();
        }
        System.out.println("\nTotal Prestaciones Sociales: $" + String.format("%.2f", totalPrestaciones));
    }
}