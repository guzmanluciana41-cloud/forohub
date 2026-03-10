package com.alura.forohub.service;

import com.alura.forohub.dto.*;
import com.alura.forohub.model.Topico;
import com.alura.forohub.repository.CursoRepository;
import com.alura.forohub.repository.TopicoRepository;
import com.alura.forohub.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Transactional
    public DatosRespuestaTopico registrar(DatosRegistroTopico datos) {
        // Validar duplicados
        if (topicoRepository.existsByTituloAndMensajeAndActivoTrue(datos.titulo(), datos.mensaje())) {
            throw new IllegalArgumentException("Ya existe un tópico activo con el mismo título y mensaje.");
        }

        var autor = usuarioRepository.findById(datos.autorId())
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + datos.autorId()));

        var curso = cursoRepository.findById(datos.cursoId())
                .orElseThrow(() -> new EntityNotFoundException("Curso no encontrado con id: " + datos.cursoId()));

        var topico = new Topico();
        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(autor);
        topico.setCurso(curso);

        topicoRepository.save(topico);
        return new DatosRespuestaTopico(topico);
    }

    public Page<DatosRespuestaTopico> listar(String curso, Integer anio, Pageable pageable) {
        Page<Topico> topicos;

        if (curso != null && anio != null) {
            topicos = topicoRepository.findByCursoAndAnioAndActivoTrue(curso, anio, pageable);
        } else if (curso != null) {
            topicos = topicoRepository.findByCursoAndActivoTrue(curso, pageable);
        } else {
            topicos = topicoRepository.findAllByActivoTrue(pageable);
        }

        return topicos.map(DatosRespuestaTopico::new);
    }

    public DatosRespuestaTopico obtener(Long id) {
        var topico = topicoRepository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con id: " + id));
        return new DatosRespuestaTopico(topico);
    }

    @Transactional
    public DatosRespuestaTopico actualizar(Long id, DatosActualizacionTopico datos) {
        var topico = topicoRepository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con id: " + id));

        // Validar que no genere duplicado
        if (datos.titulo() != null && datos.mensaje() != null) {
            boolean duplicado = topicoRepository.existsByTituloAndMensajeAndActivoTrue(datos.titulo(), datos.mensaje());
            if (duplicado && (!datos.titulo().equals(topico.getTitulo()) || !datos.mensaje().equals(topico.getMensaje()))) {
                throw new IllegalArgumentException("Ya existe un tópico activo con el mismo título y mensaje.");
            }
        }

        topico.actualizar(datos.titulo(), datos.mensaje(), datos.status());
        return new DatosRespuestaTopico(topico);
    }

    @Transactional
    public void eliminar(Long id) {
        var topico = topicoRepository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con id: " + id));
        topico.eliminar(); // Soft delete
    }
}
