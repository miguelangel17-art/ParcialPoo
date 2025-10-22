package com.uao.parcialpoo;

public class ParcialPoo {
    public static void main(String[] args) {
        Colegio colegio = new Colegio();

        // Agregar estudiantes
        colegio.agregarEstudiante(new Estudiante("Juan Pérez", "Calle 1", "111", "2010-05-15", "E001", "9°"));
        colegio.agregarEstudiante(new Estudiante("María López", "Calle 2", "222", "2009-08-20", "E002", "10°"));
        colegio.agregarEstudiante(new Estudiante("Carlos Ruiz", "Calle 3", "333", "2011-03-10", "E003", "8°"));

        // Agregar profesores
        colegio.agregarProfesor(new Profesor("Ana García", "Av 1", "444", "1985-02-12", "1001", "Matemáticas", 25000, 80));
        colegio.agregarProfesor(new Profesor("Luis Torres", "Av 2", "555", "1980-07-25", "1002", "Física", 30000, 60));
        colegio.agregarProfesor(new Profesor("Sofia Mendez", "Av 3", "666", "1990-11-30", "1003", "Química", 28000, 70));

        // Mostrar reportes
        colegio.reporteEstudiantes();
        colegio.reporteProfesoresPorSalario();
    }
}
