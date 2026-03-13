public class Vuelo {

    String codigo;
    String destino;
    Avion avion;

    public Vuelo(String codigo, String destino, Avion avion) {
        this.codigo = codigo;
        this.destino = destino;
        this.avion = avion;
    }

    public void mostrarVuelo() {
        System.out.println("Codigo del vuelo: " + codigo);
        System.out.println("Destino: " + destino);

        avion.mostrarInfo();
    }
}