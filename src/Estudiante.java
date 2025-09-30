import java.util.ArrayList;
import java.util.List;

public class Estudiante {
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private double promedio;
    private List<Materia> materias;

    public Estudiante() {
        // Builder Default
        this.materias = new ArrayList<>();
    }

    public Estudiante(String nombre, String apellido, int edad, String carrera) {
        setNombre(nombre);
        setApellido(apellido);
        setEdad(edad);
        setCarrera(carrera);
        materias = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if(nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            System.out.println("El nombre no puede estar vacío.");
        }
    }

    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        if(apellido != null && !apellido.trim().isEmpty()) {
            this.apellido = apellido;
        } else {
            System.out.println("El apellido no puede estar vacío.");
        }
    }

    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        if(edad > 17) {
            this.edad = edad;
        } else {
            System.out.println("La edad debe ser mayor de 17.");
        }
    }

    public String getCarrera() {
        return carrera;
    }
    public void setCarrera(String carrera) {
        if(carrera != null && !carrera.trim().isEmpty()) {
            this.carrera = carrera;
        } else {
            System.out.println("La carrera no puede estar vacía.");
        }
    }

    public double getPromedio() {
        return promedio;
    }
    public void setPromedio(double promedio) {
        if(promedio >= 0.0 && promedio <= 10.0) {
            this.promedio = promedio;
        } else {
            System.out.println("El promedio debe estar entre 0.0 y 10.0.");
        }
    }

    // Metodos
    public void agregarMateria(Materia materia) {
        materias.add(materia);
    }

    public void calcularPromedio() {
        if(materias.isEmpty()) {
            promedio = 0;
            return;
        } else {
            double suma = 0.0;
            for(Materia m : materias) {
                suma += m.getCalificacion();
            }
            this.promedio = suma / materias.size();
        }
    }
    public List<Materia> getMaterias() {
        return materias;
    }
}
