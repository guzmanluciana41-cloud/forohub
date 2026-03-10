package com.alura.forohub.repository;

import com.alura.forohub.model.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    // Solo tópicos activos (no eliminados)
    Page<Topico> findAllByActivoTrue(Pageable pageable);

    // Buscar por nombre de curso
    @Query("SELECT t FROM Topico t JOIN t.curso c WHERE c.nombre = :curso AND t.activo = true")
    Page<Topico> findByCursoAndActivoTrue(@Param("curso") String curso, Pageable pageable);

    // Buscar por nombre de curso y año
    @Query("SELECT t FROM Topico t JOIN t.curso c WHERE c.nombre = :curso AND YEAR(t.fechaCreacion) = :anio AND t.activo = true")
    Page<Topico> findByCursoAndAnioAndActivoTrue(@Param("curso") String curso, @Param("anio") int anio, Pageable pageable);

    // Verificar duplicados (mismo título y mensaje activos)
    boolean existsByTituloAndMensajeAndActivoTrue(String titulo, String mensaje);

    // Obtener tópico activo por id
    Optional<Topico> findByIdAndActivoTrue(Long id);
}
