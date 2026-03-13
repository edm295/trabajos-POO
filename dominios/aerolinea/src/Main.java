public class Main {

    public static void main(String[] args) {

        // creando avion
        Avion avion1 = new Avion("Boeing 737", 180);

        // creando vuelo
        Vuelo vuelo1 = new Vuelo("AV123", "Bogota", avion1);

        // creando pasajero
        Pasajero pasajero1 = new Pasajero("Carlos Perez", "12345678");

        // mostrar informacion
        vuelo1.mostrarVuelo();
        pasajero1.mostrarPasajero();

    }
}