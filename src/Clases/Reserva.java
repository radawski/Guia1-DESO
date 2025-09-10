package Clases;

import java.sql.Date;
import java.util.ArrayList;

public class Reserva {
    private int idReserva;
    private Date fechaIngreso;
    private Date fechaEgreso;
    private String nombreHuesped;
    private String apellidoHuesped;
    private String telefonoHuested;
    private Habitacion habitacion; 
    
    private static ArrayList<Reserva> todasLasReservas = new ArrayList<>();

    public Reserva(int idReserva, Date fechaIngreso, Date fechaEgreso, String nombreHuesped, String apellidoHuesped, String telefonoHuested, Habitacion habitacion) {
        this.idReserva = idReserva;
        this.fechaIngreso = fechaIngreso;
        this.fechaEgreso = fechaEgreso;
        this.nombreHuesped = nombreHuesped;
        this.apellidoHuesped = apellidoHuesped;
        this.telefonoHuested = telefonoHuested;
        this.habitacion = habitacion;
        todasLasReservas.add(this);
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Date getFechaEgreso() {
        return fechaEgreso;
    }

    public void setFechaEgreso(Date fechaEgreso) {
        this.fechaEgreso = fechaEgreso;
    }

    public String getNombreHuesped() {
        return nombreHuesped;
    }

    public void setNombreHuesped(String nombreHuesped) {
        this.nombreHuesped = nombreHuesped;
    }

    public String getApellidoHuesped() {
        return apellidoHuesped;
    }

    public void setApellidoHuesped(String apellidoHuesped) {
        this.apellidoHuesped = apellidoHuesped;
    }

    public String getTelefonoHuested() {
        return telefonoHuested;
    }

    public void setTelefonoHuested(String telefonoHuested) {
        this.telefonoHuested = telefonoHuested;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }

    public static ArrayList<Reserva> getTodasLasReservas() {
        return todasLasReservas;
    }
    
}
