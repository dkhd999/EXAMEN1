package ejercicio2;
public class Asiento {
    private String numeroAsiento;
    private String clase;
    private boolean estaOcupado;

    public Asiento(String numeroAsiento, String clase) {
        this.numeroAsiento = numeroAsiento;
        this.clase = clase;
        this.estaOcupado = false; // por defecto libre
    }

    public String getNumeroAsiento() {
        return numeroAsiento;
    }

    public String getClase() {
        return clase;
    }

    public boolean isEstaOcupado() {
        return estaOcupado;
    }

    // Ocupa el asiento, solo si está libre
    public void ocuparAsiento() {
        if (!estaOcupado) {
            estaOcupado = true;
        } else {
            System.out.println("Error: el asiento ya está ocupado.");
        }
    }
    public void liberarAsiento() {
        estaOcupado = false;
    }
}