/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresa;

/**
 *
 * @author Usuario
 */
public class Trabajador {
    private String tipoDocumento;
    private String numeroDocumento;
    private String nombre;
    private String regimen;
    private String tipoPension;
    private boolean tieneHijos;
    private boolean bonoNocturno;

    public Trabajador(){}

    public void setTipoDocumento(String tipoDocumento) {
        if(tipoDocumento.equalsIgnoreCase("DNI") || tipoDocumento.equalsIgnoreCase("RT")){
            this.tipoDocumento = tipoDocumento.toUpperCase();
        } else {
            throw new IllegalArgumentException("Solo DNI o RT");
        }
    }

    public void setNumeroDocumento(String numeroDocumento) {
        if(tipoDocumento.equalsIgnoreCase("DNI") && numeroDocumento.length() == 8){
            this.numeroDocumento = numeroDocumento;
        } else if(tipoDocumento.equalsIgnoreCase("RT") && numeroDocumento.length() == 11){
            this.numeroDocumento = numeroDocumento;
        } else {
            throw new IllegalArgumentException("Numero de documento invalido");
        }
    }

    public void setNombre(String nombre) {
        if(nombre.length() >= 2){
            this.nombre = nombre;
        } else {
            throw new IllegalArgumentException("Nombre invalido");
        }
    }

    public void setRegimen(String regimen) {
        if(regimen.equalsIgnoreCase("728") || regimen.equalsIgnoreCase("LOCACION")){
            this.regimen = regimen;
        } else {
            throw new IllegalArgumentException("Regimen invalido");
        }
    }

    public void setTipoPension(String tipoPension) {
        if(tipoPension.equalsIgnoreCase("ONP") ||
           tipoPension.equalsIgnoreCase("INTEGRA") ||
           tipoPension.equalsIgnoreCase("PRIMA") ||
           tipoPension.equalsIgnoreCase("HABITAT")){
            this.tipoPension = tipoPension;
        } else {
            throw new IllegalArgumentException("Tipo de pension invalido");
        }
    }

    public void setTieneHijos(boolean tieneHijos) {
        this.tieneHijos = tieneHijos;
    }

    public void setBonoNocturno(boolean bonoNocturno) {
        this.bonoNocturno = bonoNocturno;
    }

    public String verDatos() {
        return "Trabajador\n" +
               "Nombre: " + nombre + "\n" +
               "Tipo Documento: " + tipoDocumento + "\n" +
               "Numero Documento: " + numeroDocumento + "\n" +
               "Regimen: " + regimen + "\n" +
               "Tipo Pension: " + tipoPension + "\n" +
               "Tiene hijos: " + (tieneHijos ? "Si" : "No") + "\n" +
               "Bono nocturno: " + (bonoNocturno ? "Si" : "No") + "\n";
    }
}
