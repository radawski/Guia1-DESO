package Clases;

import java.util.ArrayList;
import java.sql.Date;

public class Habitacion {
    private int idHabitacion;
    private String nombre;
    private float precio;
    private TipoHabitacion tipoHabitacion;
    private EstadoHabitacion estadoHabitacion;
    
    public Habitacion(int idHabitacion, String nombre, float precio, TipoHabitacion tipoHabitacion, EstadoHabitacion estadoHabitacion) {
        this.idHabitacion = idHabitacion;
        this.nombre = nombre;
        this.precio = precio;
        this.tipoHabitacion = tipoHabitacion;
        this.estadoHabitacion = estadoHabitacion;
    }

    @Override
    public String toString() {
        return "Habitacion [id=" + idHabitacion + ", nombre=" + nombre + ", precio=" + precio + ", tipo=" + tipoHabitacion + ", estado=" + estadoHabitacion + "]";
    }

    public static ArrayList<Habitacion> sortHabitacionesByPrice(ArrayList<Habitacion> habitaciones){
        ArrayList<Habitacion> resultado = new ArrayList<>(habitaciones);
        resultado.sort((p1, p2) -> Float.compare(p2.precio, p1.precio));

        return resultado;
    }

    public boolean isDisponible(Date fecha){
        ArrayList<Reserva> reservas = new ArrayList<>(Reserva.getTodasLasReservas());
        for (Reserva p : reservas) {
            if (p.getHabitacion().equals(this) && (!fecha.before(p.getFechaIngreso()) && !fecha.after(p.getFechaEgreso()))) {
                // La fecha está dentro del rango de la reserva
                return false;
            }
        }
        return true;
    }
}