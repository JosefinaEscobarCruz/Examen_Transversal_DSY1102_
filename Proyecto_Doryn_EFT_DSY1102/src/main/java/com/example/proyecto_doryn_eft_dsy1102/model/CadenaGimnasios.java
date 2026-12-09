package com.example.proyecto_doryn_eft_dsy1102.model;
import java.time.LocalDate;
import com.example.proyecto_doryn_eft_dsy1102.exception.DatoInvalidoException;
public class CadenaGimnasios extends Gimnasio {
    public static final String TIPO = "Cadena de gimnasios";
    private int sucursales, cantidadPlanes;
    private boolean administracionCentralizada;
    public CadenaGimnasios(String codigo, String nombreComercial, String direccion, String correoContacto, String telefonoContacto, LocalDate fechaIncorporacion, int sucursales, boolean administracionCentralizada, int cantidadPlanes) {
        super(codigo,nombreComercial,direccion,correoContacto,telefonoContacto,fechaIncorporacion);
        setSucursales(sucursales); setAdministracionCentralizada(administracionCentralizada); setCantidadPlanes(cantidadPlanes);
    }
    public int getSucursales() { return sucursales; }
    public void setSucursales(int v) { if(v<1 || v>10000) throw new DatoInvalidoException("Sucursales fuera de rango"); sucursales=v; }
    public int getCantidadPlanes() { return cantidadPlanes; }
    public void setCantidadPlanes(int v) { if(v<1 || v>10000) throw new DatoInvalidoException("Planes fuera de rango"); cantidadPlanes=v; }
    public boolean isAdministracionCentralizada() { return administracionCentralizada; }
    public void setAdministracionCentralizada(boolean v) { administracionCentralizada=v; }
    @Override public String getTipo() { return TIPO; }
    // R4 se aplica en Repository, no en el cálculo base.
    @Override public int calcularMensualidad() { return 90000 + (sucursales-1)*20000 + (cantidadPlanes-1)*10000; }
}
