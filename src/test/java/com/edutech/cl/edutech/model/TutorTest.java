package com.edutech.cl.edutech.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para la entidad Tutor")
class TutorTest {

    private Tutor tutor;

    @BeforeEach
    void setUp() {
        tutor = Tutor.builder()
                .id(1L)
                .nombre("Francisco")
                .apellido("Alejandro")
                .especialidad("Matemáticas")
                .email("francisco@edutech.com")
                .build();
    }

    @Test
    @DisplayName("Debería crear un tutor usando el builder")
    void deberiaCrearTutorUsandoBuilder() {
        // When - Cuando
        Tutor nuevoTutor = Tutor.builder()
                .nombre("Ana")
                .apellido("García")
                .especialidad("Ciencias")
                .email("ana@edutech.com")
                .build();

        // Then - Entonces
        assertAll("Verificar todos los campos del tutor",
                () -> assertEquals("Ana", nuevoTutor.getNombre()),
                () -> assertEquals("García", nuevoTutor.getApellido()),
                () -> assertEquals("Ciencias", nuevoTutor.getEspecialidad()),
                () -> assertEquals("ana@edutech.com", nuevoTutor.getEmail())
        );
    }

    @Test
    @DisplayName("Debería crear tutor con constructor con parámetros id y nombre")
    void deberiaCrearTutorConConstructorIdNombre() {
        // When - Cuando
        Tutor tutorSimple = new Tutor(2L, "Pedro");

        // Then - Entonces
        assertEquals(2L, tutorSimple.getId());
        assertEquals("Pedro", tutorSimple.getNombre());
        assertNull(tutorSimple.getApellido());
        assertNull(tutorSimple.getEspecialidad());
        assertNull(tutorSimple.getEmail());
    }

    @Test
    @DisplayName("Debería permitir modificar la especialidad del tutor")
    void deberiaPermitirModificarEspecialidad() {
        // Given - Dado
        String nuevaEspecialidad = "Física";

        // When - Cuando
        tutor.setEspecialidad(nuevaEspecialidad);

        // Then - Entonces
        assertEquals(nuevaEspecialidad, tutor.getEspecialidad());
    }

    @Test
    @DisplayName("Debería permitir modificar el email del tutor")
    void deberiaPermitirModificarEmail() {
        // Given - Dado
        String nuevoEmail = "nuevo.email@edutech.com";

        // When - Cuando
        tutor.setEmail(nuevoEmail);

        // Then - Entonces
        assertEquals(nuevoEmail, tutor.getEmail());
    }

    @Test
    @DisplayName("Debería crear tutor con constructor vacío")
    void deberiaCrearTutorConConstructorVacio() {
        // When - Cuando
        Tutor tutorVacio = new Tutor();

        // Then - Entonces
        assertNotNull(tutorVacio);
        assertNull(tutorVacio.getId());
        assertNull(tutorVacio.getNombre());
        assertNull(tutorVacio.getApellido());
        assertNull(tutorVacio.getEspecialidad());
        assertNull(tutorVacio.getEmail());
    }

    @Test
    @DisplayName("Debería crear tutor con todos los argumentos")
    void deberiaCrearTutorConTodosLosArgumentos() {
        // When - Cuando
        Tutor tutorCompleto = new Tutor(3L, "Luis", "Martínez", "Historia", "luis@edutech.com");

        // Then - Entonces
        assertAll("Verificar todos los campos del tutor completo",
                () -> assertEquals(3L, tutorCompleto.getId()),
                () -> assertEquals("Luis", tutorCompleto.getNombre()),
                () -> assertEquals("Martínez", tutorCompleto.getApellido()),
                () -> assertEquals("Historia", tutorCompleto.getEspecialidad()),
                () -> assertEquals("luis@edutech.com", tutorCompleto.getEmail())
        );
    }

    @Test
    @DisplayName("Debería validar getters y setters")
    void deberiaValidarGettersYSetters() {
        // Given - Dado
        Tutor nuevoTutor = new Tutor();
        Long id = 10L;
        String nombre = "Carmen";
        String apellido = "López";
        String especialidad = "Química";
        String email = "carmen@edutech.com";

        // When - Cuando
        nuevoTutor.setId(id);
        nuevoTutor.setNombre(nombre);
        nuevoTutor.setApellido(apellido);
        nuevoTutor.setEspecialidad(especialidad);
        nuevoTutor.setEmail(email);

        // Then - Entonces
        assertEquals(id, nuevoTutor.getId());
        assertEquals(nombre, nuevoTutor.getNombre());
        assertEquals(apellido, nuevoTutor.getApellido());
        assertEquals(especialidad, nuevoTutor.getEspecialidad());
        assertEquals(email, nuevoTutor.getEmail());
    }

    @Test
    @DisplayName("Debería validar que el builder funciona correctamente")
    void deberiaValidarBuilderCompleto() {
        // When - Cuando
        Tutor tutorBuilder = Tutor.builder()
                .id(5L)
                .nombre("Roberto")
                .apellido("Silva")
                .especialidad("Inglés")
                .email("roberto@edutech.com")
                .build();

        // Then - Entonces
        assertNotNull(tutorBuilder);
        assertEquals(5L, tutorBuilder.getId());
        assertEquals("Roberto", tutorBuilder.getNombre());
        assertEquals("Silva", tutorBuilder.getApellido());
        assertEquals("Inglés", tutorBuilder.getEspecialidad());
        assertEquals("roberto@edutech.com", tutorBuilder.getEmail());
    }
}
