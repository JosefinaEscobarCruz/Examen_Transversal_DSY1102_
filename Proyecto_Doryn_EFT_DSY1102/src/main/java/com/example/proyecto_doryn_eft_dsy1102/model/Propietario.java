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
        if (rut == null) {
            throw new IllegalArgumentException("El RUT debe tener el formato 12345678-9.");
        }
        String rutValidado = rut.trim().toUpperCase();
        int posicionGuion = rutValidado.indexOf('-');
        if (posicionGuion < 7 || posicionGuion > 8
                || posicionGuion != rutValidado.lastIndexOf('-')
                || posicionGuion != rutValidado.length() - 2) {
            throw new IllegalArgumentException("El RUT debe tener el formato 12345678-9.");
        }
        for (int i = 0; i < posicionGuion; i++) {
            if (rutValidado.charAt(i) < '0' || rutValidado.charAt(i) > '9') {
                throw new IllegalArgumentException("El RUT debe tener el formato 12345678-9.");
            }
        }
        char digitoVerificador = rutValidado.charAt(rutValidado.length() - 1);
        if ((digitoVerificador < '0' || digitoVerificador > '9') && digitoVerificador != 'K') {
            throw new IllegalArgumentException("El RUT debe tener el formato 12345678-9.");
        }
        this.rut = rutValidado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().length() < 3 || nombre.trim().length() > 100) {
            throw new IllegalArgumentException("El nombre debe tener entre 3 y 100 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null) {
            throw new IllegalArgumentException("Ingrese un correo electrónico válido.");
        }
        String correoValidado = correo.trim();
        int posicionArroba = correoValidado.indexOf('@');
        int posicionPunto = correoValidado.lastIndexOf('.');
        if (correoValidado.length() > 150 || posicionArroba <= 0
                || correoValidado.indexOf('@', posicionArroba + 1) >= 0
                || posicionPunto < posicionArroba + 2
                || posicionPunto == correoValidado.length() - 1
                || correoValidado.contains(" ")) {
            throw new IllegalArgumentException("Ingrese un correo electrónico válido.");
        }
        this.correo = correoValidado;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().length() != 9) {
            throw new IllegalArgumentException("El teléfono debe contener 9 dígitos numéricos.");
        }
        String telefonoValidado = telefono.trim();
        for (int i = 0; i < telefonoValidado.length(); i++) {
            if (telefonoValidado.charAt(i) < '0' || telefonoValidado.charAt(i) > '9') {
                throw new IllegalArgumentException("El teléfono debe contener 9 dígitos numéricos.");
            }
        }
        this.telefono = telefonoValidado;
    }

    @Override
    public String toString() {
        return nombre + " - " + rut;
    }
}
