package ejercicio1;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Empleado> listaEmpleados = new ArrayList<>();

        JOptionPane.showMessageDialog(null, 
                "Bienvenido al Sistema de Gestión de Nómina", 
                "Inicio del Sistema", 
                JOptionPane.INFORMATION_MESSAGE);

        String cantidadStr = JOptionPane.showInputDialog(null, "¿Cuántos desarrolladores deseas registrar?:");
        if (cantidadStr == null || cantidadStr.trim().isEmpty()) return;
        int cantidad = Integer.parseInt(cantidadStr.trim());

        // 2. BUCLE DE REGISTRO
        for (int i = 1; i <= cantidad; i++) {
            String titulo = "Desarrollador " + i + " de " + cantidad;

            String nombre = JOptionPane.showInputDialog(null, "Nombre:", titulo, JOptionPane.QUESTION_MESSAGE);
            if (nombre == null) return;
            
            String idStr = JOptionPane.showInputDialog(null, "Ingrese el ID (Número entero):", titulo, JOptionPane.QUESTION_MESSAGE);
            if (idStr == null) return;
            int id = Integer.parseInt(idStr.trim()); 
            
            String salarioStr = JOptionPane.showInputDialog(null, "Salario Base:", titulo, JOptionPane.QUESTION_MESSAGE);
            if (salarioStr == null) return;
            double salarioBase = Double.parseDouble(salarioStr.trim());
            
            String[] opcionesLenguaje = {"Python", "Java"};
            
           
            String lenguaje = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione el lenguaje principal del desarrollador:",
                    titulo,
                    JOptionPane.QUESTION_MESSAGE,
                    null,              
                    opcionesLenguaje,  
                    opcionesLenguaje[0]
            );

            if (lenguaje == null) return; 

            listaEmpleados.add(new Desarrollador(nombre, id, salarioBase, lenguaje));
        }

        
        listaEmpleados.add(new Gerente("Pedro Páramo (Gerente)", 999, 5000.0, 1200.0));

        
        StringBuilder reporte = new StringBuilder();
        reporte.append("=========================================\n");
        reporte.append("         REPORTE DE NÓMINA MENSUAL       \n");
        reporte.append("=========================================\n\n");
        
        for (Empleado emp : listaEmpleados) {
            reporte.append(String.format("ID: %-5d | Nombre: %-22s | Salario Total: $%.2f\n", 
                    emp.getId(), emp.getNombre(), emp.calcularSalario()));
        }

        JOptionPane.showMessageDialog(null, reporte.toString(), "Resultados de Nómina", JOptionPane.INFORMATION_MESSAGE);
    }
}