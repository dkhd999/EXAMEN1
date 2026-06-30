
package ejercicio2;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        // Crear el vuelo
        Vuelo vuelo = new Vuelo("AV205", "Bogotá");

        // Crear algunos asientos de ejemplo
        vuelo.agregarAsiento(new Asiento("1A", "Ejecutiva"));
        vuelo.agregarAsiento(new Asiento("1B", "Ejecutiva"));
        vuelo.agregarAsiento(new Asiento("12A", "Económica"));
        vuelo.agregarAsiento(new Asiento("12B", "Económica"));
        vuelo.agregarAsiento(new Asiento("12C", "Económica"));

        // Mostrar asientos disponibles en consola
        vuelo.mostrarAsientosDisponibles();

        // Pedir datos del pasajero mediante ventanas emergentes
        String nombre = JOptionPane.showInputDialog(null,
                "Ingrese el nombre del pasajero:");

        String pasaporte = JOptionPane.showInputDialog(null,
                "Ingrese el número de pasaporte:");

        Pasajero pasajero = new Pasajero(nombre, pasaporte);

        // Pedir el asiento que desea reservar
        String numeroAsiento = JOptionPane.showInputDialog(null,
                "Ingrese el número de asiento a reservar (ej: 12A):");

        // Intentar reservar el asiento
        vuelo.reservarAsiento(numeroAsiento, pasajero);

        // Mostrar mensaje final en una ventana emergente
        JOptionPane.showMessageDialog(null,
                "Proceso de reserva finalizado.\nRevise la consola para más detalles.");

        // Volver a mostrar los asientos disponibles después de la reserva
        vuelo.mostrarAsientosDisponibles();
    }
}