package com.example.proyecto_doryn_eft_dsy1102.model;
import com.example.proyecto_doryn_eft_dsy1102.exception.DatoInvalidoException;
public class Propietario {
    private int id;
    private String rut, nombre, correo, telefono;
    public Propietario(int id, String rut, String nombre, String correo, String telefono) {
        setId(id); setRut(rut); setNombre(nombre); setCorreo(correo); setTelefono(telefono);
    }
    public Propietario(String rut, String nombre, String correo, String telefono) { this(0,rut,nombre,correo,telefono); }
    public int getId() { return id; }
    public void setId(int id) { if(id<0) throw new DatoInvalidoException("ID inválido"); this.id=id; }
    public String getRut() { return rut; }
    public void setRut(String v) { if(v==null || !v.trim().matches("[0-9]{7,8}-[0-9Kk]")) throw new DatoInvalidoException("Formato de RUT inválido"); rut=v.trim().toUpperCase(); }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { if(v==null || v.isBlank() || v.trim().length()>100) throw new DatoInvalidoException("Nombre inválido"); nombre=v.trim(); }
    public String getCorreo() { return correo; }
    public void setCorreo(String v) { if(v==null || !v.trim().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+") || v.trim().length()>150) throw new DatoInvalidoException("Correo inválido"); correo=v.trim(); }
    public String getTelefono() { return telefono; }
    public void setTelefono(String v) { if(v==null || !v.trim().matches("[0-9]{9}")) throw new DatoInvalidoException("Teléfono debe tener 9 dígitos"); telefono=v.trim(); }
    @Override public String toString() { return nombre + " - " + rut; }
}
