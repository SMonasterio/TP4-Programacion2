/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp4;

/**
 *
 * @author sofim
 */
public class TP4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Empleado emp1 = new Empleado(1, "Maria", "Gerente", 120000);
        Empleado emp2 = new Empleado("Carlos", "Analista");
        Empleado emp3 = new Empleado("Ana", "Desarrolladora");

        emp1.actualizarSalario(10);      // Aumenta 10%
        emp2.actualizarSalario(5000);    // Aumenta $5000 fijos
        emp3.actualizarSalario(8);       // Aumenta 8%

        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);

        System.out.println("\nTotal de empleados creados: " + Empleado.mostrarTotalEmpleados());
    }
}
