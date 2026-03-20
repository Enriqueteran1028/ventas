package Empleado;

public class Employee {

    public String nombre;
    public String cargo;
    public double salarioBase;
    public double ventas;
    public double comision;

    public Employee(String nombre, String cargo, double salarioBase, double ventas) {
        this.nombre = nombre;
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.ventas = ventas;
    }

    public void calcularComision() {

        if (cargo.equals("gerente")) {
            comision = ventas * 0.10;
        } else if (cargo.equals("advisor")) {
            comision = ventas * 0.07;
        } else if (cargo.equals("vendor")) {
            comision = ventas * 0.05;
        }
    }

    public void mostrarDatos() {
        calcularComision();

        System.out.println("Nombre: " + nombre);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salario base: " + salarioBase);
        System.out.println("Ventas: " + ventas);
        System.out.println("Comision: " + comision);
        System.out.println("Salario total: " + (salarioBase + comision));
        System.out.println("----------------------");
    }
}