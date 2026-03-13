public class Consulta {

    Mascota mascota;
    Veterinario veterinario;
    String motivo;

    public Consulta(Mascota mascota, Veterinario veterinario, String motivo) {
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.motivo = motivo;
    }

    public void mostrarConsulta() {

        System.out.println("----- Consulta -----");

        mascota.mostrarMascota();
        veterinario.mostrarVeterinario();

        System.out.println("Motivo: " + motivo);
    }
}