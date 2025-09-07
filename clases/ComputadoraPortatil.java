package clases;

public class ComputadoraPortatil extends Televisor {
    private String marca;
    private double memoriaRAM;
    private int numeroSerie;

    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, int tamanioPantalla,
            String resolucion, String marca, double memoriaRAM, int numeroSerie) {
        super(nombre, precio, cantidadDisponible, tamanioPantalla, resolucion);
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getMemoriaRAM() {
        return memoriaRAM;
    }

    public void setMemoriaRAM(double memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }

    public int getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(int numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Marca: " + this.marca);
        System.out.println("RAM: " + this.memoriaRAM + " GHz");
        System.out.println("Num de serie: " + this.numeroSerie);
    }
}
