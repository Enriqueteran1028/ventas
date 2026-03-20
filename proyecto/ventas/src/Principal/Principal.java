package Principal;

import Empleado.Employee;
import Bienes_raices.Products;

public class Principal {

    public static void main(String[] args) {

        // Productos
        Products producto1 = new Products("Casa", 200000);
        Products producto2 = new Products("Lote", 100000);

        System.out.println("PRODUCTOS ");
        producto1.mostrarProducto();
        producto2.mostrarProducto();

        System.out.println("=---------------------");

        // --Empleados--
        Employee Empleado1 = new Employee("Carlos", "gerente", 2000, 8000);
        Employee Empleado2 = new Employee("Ana", "advisor", 1500, 6000);
        Employee Empleado3 = new Employee("Luis", "vendor", 1200, 9000);

        // --Mostrar datos--
        Empleado1.mostrarDatos();
        Empleado2.mostrarDatos();
        Empleado3.mostrarDatos();

        // --Mayor venta del mes--
        Employee mayor = Empleado1;

        if (Empleado2.ventas > mayor.ventas) {
            mayor = Empleado2;
        }

        if (Empleado3.ventas > mayor.ventas) {
            mayor = Empleado3;
        }

        System.out.println("Empleado con mayor venta del mes:");
        System.out.println("Nombre: " + mayor.nombre);
        System.out.println("Cargo: " + mayor.cargo);
        System.out.println("Ventas: " + mayor.ventas);
    }
}