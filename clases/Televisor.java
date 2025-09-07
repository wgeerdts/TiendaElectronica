package clases;

public class Televisor extends ProductoElectrodomestico {
    private int tamanioPantalla;
    private String resolucion;

    public Televisor(String nombre, double precio, int cantidadDisponible, int tamanioPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);
        this.tamanioPantalla = tamanioPantalla;
        this.resolucion = resolucion;
    }

    public int getTamanioPantalla() {
        return tamanioPantalla;
    }

    public void setTamanioPantalla(int tamanioPantalla) {
        this.tamanioPantalla = tamanioPantalla;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tamanio Pantalla: " + this.tamanioPantalla + " pulgadas");
        System.out.println("Resolucion: " + this.resolucion);
    }
}
