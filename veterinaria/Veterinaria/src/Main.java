public class Main {

    public static void main(String[] args) {

        // creando mascota
        Mascota mascota1 = new Mascota("Luna", "Perro", 3);

        // creando veterinario
        Veterinario vet1 = new Veterinario("Dr. Ramirez", "Cirugia");

        // creando consulta
        Consulta consulta1 = new Consulta(mascota1, vet1, "Revision general");

        // mostrar informacion
        consulta1.mostrarConsulta();

    }
}