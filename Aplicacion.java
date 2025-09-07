import clases.ProductoElectrodomestico;
import clases.Televisor;
import clases.ComputadoraPortatil;
import clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args) {
        TiendaElectronica tienda = new TiendaElectronica();

        tienda.agregarProducto(new ProductoElectrodomestico("Microondas", 55000, 5));
        tienda.agregarProducto(new Televisor("TV Samsung", 350000, 2, 55, "4K"));
        tienda.agregarProducto(new ComputadoraPortatil("Laptop Gamer", 900000, 1, 15, "Full HD", "Asus", 16, 12345));

        tienda.mostrarProductos();

        tienda.venta("microondas");
        tienda.venta("tv samsung");
        tienda.venta("laptop gamer");
        tienda.venta("laptop gamer");
    }
}
