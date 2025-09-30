public class App {
    public static void main(String[] args) {
        // Carreras
        Carrera carrera = new Carrera("Programacion");
        Carrera carrera2 = new Carrera("Farmacéutico");

        // Estudiantes
        Estudiante est1 = new Estudiante("Ivan", "Aguilar", 27, "Programacion");
        Estudiante est2 = new Estudiante("Yazmin", "Barrera", 24, "Farmacéutica");

        // Agregar Estudiantes a la Carrera
        carrera.agregarEstudiante(est1);
        carrera2.agregarEstudiante(est2);

        // Materias
        Materia materia1 = new Materia("Programación 1", "PRO101", 4, 85);
        Materia materia2 = new Materia("Salud", "SAL101", 3, 90);

        // Agregar Materias
        est1.agregarMateria(materia1);
        est2.agregarMateria(materia2);

        // Calcular Promedio
        est1.calcularPromedio();
        est2.calcularPromedio();

        // Mostrar Promedio
        System.out.println("Promedios:");
        System.out.println(est1.getNombre() + ": " + est1.getPromedio());
        System.out.println(est2.getNombre() + ": " + est2.getPromedio());

        // Mostrar Estudiantes
        System.out.println("\nEstudiantes:");
        carrera.mostrarEstudiantes();
        carrera2.mostrarEstudiantes();

        // Buscar Estudiante
        Estudiante encontrado = carrera.buscarEstudiante("Ivan");
        if (encontrado != null) {
            System.out.println("Estudiante encontrado: " + encontrado.getNombre() + " " + encontrado.getApellido());
        } else {
            System.out.println("Estudiante no encontrado.");
        }
    }
}