package com.edutech.cl.edutech.repository;

import com.edutech.cl.edutech.model.Tutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TutorRepository extends JpaRepository<Tutor, Long> {

    // JPQL personalizada correctamente mapeada con @Param
    @Query("SELECT t FROM Tutor t WHERE t.nombre = :nombre")
    Optional<Tutor> findTutorByNombreWithJPQL(@Param("nombre") String nombre);

    // Consulta por convención Spring Data JPA (Inversión de Control)
    Optional<Tutor> findTutorByNombre(String nombre);

    // Consulta por convención Spring Data JPA (sin importar mayúsculas/minúsculas)
    Optional<Tutor> findTutorByNombreIgnoreCase(String nombre);
}
