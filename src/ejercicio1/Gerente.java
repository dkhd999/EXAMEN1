
package ejercicio1;

class Gerente extends Empleado {
    private double bonoGerencial;

    // Constructor 
    public Gerente(String nombre, int id, double salarioBase, double bonoGerencial) {
        super(nombre, id, salarioBase);
        this.bonoGerencial = bonoGerencial;
    }

    public double getBonoGerencial() {
        return bonoGerencial;
    }

    public void setBonoGerencial(double bonoGerencial) {
        this.bonoGerencial = bonoGerencial;
    }

    @Override
    public double calcularSalario() {
        return super.getSalarioBase() + bonoGerencial;
    }
}