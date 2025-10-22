package com.uao.parcialpoo;

public class Persona {
    protected String nombre;
    protected String direccion;
    protected String telefono;
    protected String fechaNacimiento;

    public Persona(String nombre, String direccion, String telefono, String fechaNacimiento) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Dirección: " + direccion + 
               ", Teléfono: " + telefono + ", Fecha Nacimiento: " + fechaNacimiento;
    }
}