public class InfoEstudiante{
    public static void main(String[] args) {
        InfoEstudiante info = new InfoEstudiante();
        Estudiante estudiante = new Estudiante("Bartolome0", 34, 4);
        estudiante.mostrarInfo();

        estudiante.setNombre("Pepe");
        estudiante.setEdad(2);
        estudiante.setNota(10);

        System.out.println("Informacion del estudiante");
        System.out.println("=============================");
        estudiante.mostrarInfo();
    }
}