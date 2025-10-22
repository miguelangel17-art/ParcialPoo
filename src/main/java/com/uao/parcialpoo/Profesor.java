package com.uao.parcialpoo;

public class Profesor extends Persona {
    private final String cedula;
    private final String area;
    private final double salarioPorHora;
    private final int horasDictadas;

    public Profesor(String nombre, String direccion, String telefono, String fechaNacimiento,
                   String cedula, String area, double salarioPorHora, int horasDictadas) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.cedula = cedula;
        this.area = area;
        this.salarioPorHora = salarioPorHora;
        this.horasDictadas = horasDictadas;
    }

    public double calcularSalarioTotal() {
        double salarioBase = salarioPorHora * horasDictadas;
        double preparacion = salarioBase * 0.20;
        return salarioBase + preparacion;
    }

    public double calcularPrestaciones() {
        return calcularSalarioTotal() * 0.17;
    }

    @Override
    public String toString() {
        return super.toString() + ", Cédula: " + cedula + ", Área: " + area +
               ", Salario Total: $" + String.format("%.2f", calcularSalarioTotal()) +
               ", Prestaciones: $" + String.format("%.2f", calcularPrestaciones());
    }
}