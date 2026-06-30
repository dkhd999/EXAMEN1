package ejercicio1;
public class Desarrollador extends Empleado {
    private String lenguajePrincipal;

    // Constructor
    public Desarrollador(String nombre, int id, double salarioBase, String lenguajePrincipal) {
        super(nombre, id, salarioBase);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }

    public void setLenguajePrincipal(String lenguajePrincipal) {
        this.lenguajePrincipal = lenguajePrincipal;
    }

    @Override
    public double calcularSalario() {
        double salario = super.getSalarioBase();
        if (lenguajePrincipal.equalsIgnoreCase("Python")) {
            salario += salario * 0.10;
        } else if (lenguajePrincipal.equalsIgnoreCase("Java")) {
            salario += salario * 0.15;
        }
        return salario;
    }
}
