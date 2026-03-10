package com.alura.forohub.repository;

import com.alura.forohub.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    Optional<Curso> findByNombreIgnoreCase(String nombre);
}
