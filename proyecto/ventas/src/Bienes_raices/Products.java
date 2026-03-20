package Bienes_raices;

public class Products {

    public String nombre;
    public double precio;

    public Products(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarProducto() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: " + precio);
    }
}