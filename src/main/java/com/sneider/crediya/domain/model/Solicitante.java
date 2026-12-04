
package com.sneider.crediya.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Solicitante {

    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String direccion;
    private String telefono;
    private String correoElectronico;
    private BigDecimal salarioBase;

    public Solicitante() {
    }

    public Solicitante(
            String nombres,
            String apellidos,
            LocalDate fechaNacimiento,
            String direccion,
            String telefono,
            String correoElectronico,
            BigDecimal salarioBase) {

        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correoElectronico = correoElectronico;
        this.salarioBase = salarioBase;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public BigDecimal getSalarioBase() {
        return salarioBase;
    }
}
