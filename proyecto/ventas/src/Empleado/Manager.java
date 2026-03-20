package Empleado;

import Bienes_raices.Products;

public class Manager extends Employee {

    Products producto;
    int cantidadVendida;
    double comision;

    public Manager(String nombre, String cargo, double salarioBase, double ventas, Products producto, int cantidadVendida) {
        super(nombre, cargo, salarioBase, ventas);
        this.producto = producto;
        this.cantidadVendida = cantidadVendida;
    }

    public void calcularComision() {
        comision = (producto.precio * cantidadVendida) * 0.05;
    }

    public void mostrarDatos() {
        calcularComision();
        super.mostrarDatos();

        System.out.println("Producto vendido: " + producto.nombre);
        System.out.println("Cantidad vendida: " + cantidadVendida);
        System.out.println("Comision extra: " + comision);
    }
}