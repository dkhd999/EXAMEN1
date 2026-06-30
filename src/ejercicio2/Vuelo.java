package ejercicio2;
import java.util.ArrayList;

public class Vuelo {
    private String numeroVuelo;
    private String destino;
    private ArrayList<Asiento> listaAsientos;

    public Vuelo(String numeroVuelo, String destino) {
        this.numeroVuelo = numeroVuelo;
        this.destino = destino;
        this.listaAsientos = new ArrayList<>();
    }

    public void agregarAsiento(Asiento asiento) {
        listaAsientos.add(asiento);
    }

    public void mostrarAsientosDisponibles() {
        System.out.println("=== Asientos disponibles en vuelo " + numeroVuelo + " ===");
        boolean hayDisponibles = false;

        for (Asiento a : listaAsientos) {
            if (!a.isEstaOcupado()) {
                System.out.println(a.getNumeroAsiento() + " - " + a.getClase());
                hayDisponibles = true;
            }
        }

        if (!hayDisponibles) {
            System.out.println("No hay asientos disponibles.");
        }
    }

    public void reservarAsiento(String numeroAsiento, Pasajero pasajero) {
        Asiento asientoEncontrado = null;

        // Buscar el asiento por su número
        for (Asiento a : listaAsientos) {
            if (a.getNumeroAsiento().equalsIgnoreCase(numeroAsiento)) {
                asientoEncontrado = a;
                break;
            }
        }

        if (asientoEncontrado == null) {
            System.out.println("ERROR: El asiento " + numeroAsiento + " no existe en este vuelo.");
            return;
        }

        if (asientoEncontrado.isEstaOcupado()) {
            System.out.println("ERROR: El asiento " + numeroAsiento + " ya está ocupado.");
            return;
        }

        asientoEncontrado.ocuparAsiento();
        System.out.println("Reserva confirmada. Asiento " + numeroAsiento +
                " asignado a " + pasajero.getNombre() +
                " (Pasaporte: " + pasajero.getPasaporte() + ")");
    }
}