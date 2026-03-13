public class Pasajero {

    String nombre;
    String documento;

    public Pasajero(String nombre, String documento) {
        this.nombre = nombre;
        this.documento = documento;
    }

    public void mostrarPasajero() {
        System.out.println("Pasajero: " + nombre);
        System.out.println("Documento: " + documento);
    }
}