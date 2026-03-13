public class Veterinario {

    String nombre;
    String especialidad;

    public Veterinario(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public void mostrarVeterinario() {
        System.out.println("Veterinario: " + nombre);
        System.out.println("Especialidad: " + especialidad);
    }
}