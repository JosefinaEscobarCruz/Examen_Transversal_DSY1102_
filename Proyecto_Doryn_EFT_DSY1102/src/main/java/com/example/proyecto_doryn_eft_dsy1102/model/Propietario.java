package com.example.proyecto_doryn_eft_dsy1102.model;

public class Propietario {

    private int id;
    private String rut;
    private String nombre;
    private String correo;
    private String telefono;

    public Propietario(int id, String rut, String nombre, String correo, String telefono) {
        setId(id);
        setRut(rut);
        setNombre(nombre);
        setCorreo(correo);
        setTelefono(telefono);
    }

    public Propietario(String rut, String nombre, String correo, String telefono) {
        this(0, rut, nombre, correo, telefono);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("ID invalido");
        }
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isEmpty() || !rut.contains("-")) {
            throw new IllegalArgumentException("RUT invalido");
        }
        this.rut = rut.toUpperCase();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank() || nombre.length() > 100) {
            throw new IllegalArgumentException("Nombre invalido");
        }
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || !correo.contains("@") || !correo.contains(".") || correo.length() > 150) {
            throw new IllegalArgumentException("Correo invalido");
        }
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.length() != 9) {
            throw new IllegalArgumentException("Telefono debe tener 9 digitos");
        }

        try {
            Long.parseLong(telefono);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Telefono invalido");
        }

        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre + " - " + rut;
    }
}