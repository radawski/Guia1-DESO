import Clases.*;
import java.sql.Date;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        Pasajero2 pasajero1 = new Pasajero2(
            1,
            "20-12345678-9",
            "1122334455",
            "Info 1",
            "Egon",
            "Ramseyer",
            TipoDocumento.DNI,
            "12345678",
            Date.valueOf("1990-01-15"),
            "juan.perez@email.com",
            "Ingeniero",
            null,
            "Argentina"
        );

        Pasajero2 pasajero2 = new Pasajero2(
            2,
            "27-87654321-0",
            "2233445566",
            "Info 2",
            "Agu",
            "Radawiskey",
            TipoDocumento.DNI,
            "87654321",
            Date.valueOf("1985-06-20"),
            "ana.garcia@email.com",
            "Doctor",
            null,
            "Uruguay"
        );

        Pasajero2 pasajero3 = new Pasajero2(
            3,
            "23-11223344-5",
            "3344556677",
            "Info 3",
            "Negro",
            "Martínez",
            TipoDocumento.DNI,
            "11223344",
            Date.valueOf("1978-12-05"),
            "luis.martinez@email.com",
            "Profesor",
            null,
            "Chile"
        );
        
        //Creacion de una lista de pasajeros
        ArrayList<Pasajero2> pasajeros = new ArrayList<>();
        pasajeros.add(pasajero1);
        pasajeros.add(pasajero2);
        pasajeros.add(pasajero3);
        

        //recorrer la lista de pasajeros e imprimir el nombre y apellido de c/u
        for (Pasajero2 p : pasajeros) {
            System.out.println(p);
        }

        //imprime el mapeo de los pasajeros por nacionalidad
        System.out.println(Pasajero2.getUsuariosFrom(pasajeros,"Argentina"));

        // Instanciación de 3 habitaciones
        Habitacion habitacion1 = new Habitacion(1, "101", 1000.0f, TipoHabitacion.INDIVIDUAL_ESTANDAR, EstadoHabitacion.LIBRE);
        Habitacion habitacion2 = new Habitacion(2, "102", 1000.0f, TipoHabitacion.INDIVIDUAL_ESTANDAR, EstadoHabitacion.LIBRE);
        Habitacion habitacion3 = new Habitacion(3, "201", 2000.0f, TipoHabitacion.DOBLE_SUPERIOR, EstadoHabitacion.LIBRE);
        
        ArrayList<Habitacion> listaDeHabitaciones = new ArrayList<>();
        listaDeHabitaciones.add(habitacion1);
        listaDeHabitaciones.add(habitacion2);
        listaDeHabitaciones.add(habitacion3);

        //prueba de funcion sortHabitacionesByPrice
        System.out.println(Habitacion.sortHabitacionesByPrice(listaDeHabitaciones));
        
        //creamos 2 reservas
        Reserva reserva1 = new Reserva(
            1,
            Date.valueOf("2025-09-10"),
            Date.valueOf("2025-09-15"),
            "Egon",
            "Ramseyer",
            "1122334455",
            habitacion1
        );
    
        Reserva reserva2 = new Reserva(
            2,
            Date.valueOf("2025-09-12"),
            Date.valueOf("2025-09-18"),
            "Agu",
            "Radawiskey",
            "2233445566",
            habitacion2
        );
        
        //probamos el metodo isDisponible
        System.out.println(habitacion1.isDisponible( Date.valueOf("2025-09-13")));
        System.out.println(habitacion1.isDisponible( Date.valueOf("2025-09-20")));


        //Instanciar objetos de cada clase concreta, crear una lista con los objetos, recorrerla con forEach y llamar al método registrarPago para ver qué ocurre.
        Pago p1 = new Cheque(1500);
        Pago p2 = new Efectivo(800);
        
        ArrayList<Pago> pagos = new ArrayList<>();
        pagos.add(p1);
        pagos.add(p2);
        pagos.forEach(p -> p.registrarPago(p.importe));

        //Crear un objeto Cheque que modifique el comportamiento del método registrar pago, sin modificar la clase Cheque original. Esto se ahce con una clase anonima.
        Pago chequeEspecial = new Cheque(2500) {
            @Override
            public void registrarPago(double importe) {
                System.out.println("Cheque especial procesado por $" + importe);
            }
        };

    }

}
