package clases;

import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos = new ArrayList<>();

    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
    }

    public void mostrarProductos() {
        System.out.println("Productos en la tienda:");
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
            System.out.println("============");
        }
    }

    public void buscarProducto(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                producto.mostrarInformacion();
                return;
            }
        }
        System.out.println("Producto no encontrado");
    }

    public void venta(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                if (producto.getCantidadDisponible() > 0) {
                    producto.setCantidadDisponible(producto.getCantidadDisponible() - 1);
                    System.out.println("Venta realizada: " + producto.getNombre());
                    System.out.println("Nuevo stock: " + producto.getCantidadDisponible());
                } else {
                    System.out.println("Producto agotado");
                }
                return;
            }
        }
        System.out.println("Producto no encontrado");
    }
}
