## Trabajo Práctico 0 - Programación Orientada a Objetos en JAVA

En este TP se implementa un sistema simple usando Java para gestionar "Estudiantes, Materias y Carreras", donde se aplicó los principios de "Encapsulamiento" y "Relación entre clases".

## Encapsulamiento
- En todas las class apliqué encapsulamiento:
    ~ Los atributos fueron declarados como 'private'.
    ~ Implementé métodos 'getter y setters' para acceder y modificar lo atributos.
    ~ Además, en los setters incluí validaciones para mantener la consistencia de la información. Por ejemplo:
        · Estudiantes:
            - Nombre y Apellido: no pueden estar vacíos. 
            - Edad: debe ser mayor de 17 años.
            - Promedio: debe estar entr 0 y 10.
        · Materia:
            - Nombre y Código: no pueden estar vacíos.
            - Créditos: debe ser mayor a 0.
            - Califiación: debe estar entre 0 y 100.

## Relación entre Clases
- Estudiante <=> Materia
    ~ Un Estudiante puede tener varias Materias.
    ~ Métodos aplicados:
        · agregarMateria(Materia materia);
        · calcularPromedio() -> calcula el promedio de calificaciones de todas las materia.

- Carrera <=> Estudiante
    ~ Una Carrera puede contener varios Estudiantes.
    ~ Métodos aplicados:
        · agregarEstudiante(Estudiante estudiante);
        · mostrarEstudiantes();
        · buscarEstudiante(String nombre);

- Universidad <=> Estudiante
    ~ La Universidad gestiona un listado de Estudiantes.
    ~ Atributos 'nombre', 'direccion', 'estudiantes'