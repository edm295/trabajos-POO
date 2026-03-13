public class Avion {

    String modelo;
    int capacidad;

    // constructor
    public Avion(String modelo, int capacidad) {
        this.modelo = modelo;
        this.capacidad = capacidad;
    }

    // metodo para mostrar informacion
    public void mostrarInfo() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Capacidad: " + capacidad);
    }
}