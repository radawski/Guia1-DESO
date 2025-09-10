package Clases;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import Clases.PosicionFrenteAlIVA;

public class Pasajero2 {

    // Atributos de la clase
    private int idPersona;
    private String cuit;
    private String telefono;
    private String info;
    private String nombre;
    private String apellido;
    private TipoDocumento tipoDocumento;
    private String documento;
    private Date fechaNacimiento;
    private String email;
    private String ocupacion;
    private PosicionFrenteAlIVA posicionFrenteAlIVA;
    private String nacionalidad; // Nueva variable de instancia
    
    
    // Constructor
    public Pasajero2(int idPersona, String cuit, String telefono, String info, String nombre, String apellido, TipoDocumento tipoDocumento, String documento, Date fechaNacimiento, String email, String ocupacion, Clases.PosicionFrenteAlIVA posicionFrenteAlIVA, String nacionalidad) {
        this.idPersona = idPersona;
        this.cuit = cuit;
        this.telefono = telefono;
        this.info = info;
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipoDocumento = tipoDocumento;
        this.documento = documento;
        this.fechaNacimiento = fechaNacimiento;
        this.email = email;
        this.ocupacion = ocupacion;
        this.posicionFrenteAlIVA = posicionFrenteAlIVA;
        this.nacionalidad = nacionalidad;
    }

    // Constructor por defecto
    public Pasajero2() {
        this.idPersona = 0;
        this.cuit = "";
        this.telefono = "";
        this.info = "";
        this.nombre = "";
        this.apellido = "";
        this.tipoDocumento = TipoDocumento.DNI;
        this.documento = "";
        this.fechaNacimiento = new Date(0);
        this.email = "";
        this.ocupacion = "";
        this.posicionFrenteAlIVA = PosicionFrenteAlIVA.CONSUMIDOR_FINAL;
        this.nacionalidad = "";
    }
    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }
    // Getters y Setters
    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public String getCuit() {
        return cuit;
    }

    public void setCuit(String cuit) {
        this.cuit = cuit;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOcupacion() {
        return ocupacion;
    }

    public void setOcupacion(String ocupacion) {
        this.ocupacion = ocupacion;
    }

    public PosicionFrenteAlIVA getPosicionFrenteAlIVA() {
        return posicionFrenteAlIVA;
    }

    public void setPosicionFrenteAlIVA(PosicionFrenteAlIVA posicionFrenteAlIVA) {
        this.posicionFrenteAlIVA = posicionFrenteAlIVA;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    // Override del Método toString
    @Override
    public String toString() {
        return "Pasajero [Apellido=" + apellido + ", Nombre=" + nombre + "]";
    }
    
   public static ArrayList<Pasajero2> getUsuariosFrom(ArrayList<Pasajero2> pasajeros, String nacionalidad) {
        ArrayList<Pasajero2> resultados = new ArrayList<>();
        for (Pasajero2 p : pasajeros) {
            if (p.getNacionalidad().equalsIgnoreCase(nacionalidad)) {
                resultados.add(p);
            }
        }
        return resultados;
    }
    
    public static boolean isDocumentoRepetido(List<Pasajero2> listaPasajeros, TipoDocumento tipoDoc, String documento){
        for(Pasajero2 p : listaPasajeros){
            if(p.tipoDocumento.equals(tipoDoc) && p.documento.equals(documento)){
                return true;
            }
        }
        return false;
    }
}
