package com.alura.forohub.controller;

import com.alura.forohub.dto.*;
import com.alura.forohub.service.TopicoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Tópicos", description = "CRUD completo de tópicos del foro")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    // CREATE - POST /topicos
    @PostMapping
    @Operation(summary = "Registrar tópico", description = "Crea un nuevo tópico en el foro. Requiere autenticación.")
    public ResponseEntity<DatosRespuestaTopico> registrar(
            @RequestBody @Valid DatosRegistroTopico datos,
            UriComponentsBuilder uriBuilder) {

        var respuesta = topicoService.registrar(datos);
        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(respuesta.id()).toUri();
        return ResponseEntity.created(uri).body(respuesta);
    }

    // READ ALL - GET /topicos
    @GetMapping
    @Operation(summary = "Listar tópicos",
               description = "Lista todos los tópicos activos con paginación. Filtros opcionales: curso y año.")
    public ResponseEntity<Page<DatosRespuestaTopico>> listar(
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer anio,
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable pageable) {

        return ResponseEntity.ok(topicoService.listar(curso, anio, pageable));
    }

    // READ ONE - GET /topicos/{id}
    @GetMapping("/{id}")
    @Operation(summary = "Detalle de tópico", description = "Obtiene los detalles de un tópico por su ID.")
    public ResponseEntity<DatosRespuestaTopico> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(topicoService.obtener(id));
    }

    // UPDATE - PUT /topicos/{id}
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar tópico", description = "Actualiza los datos de un tópico existente.")
    public ResponseEntity<DatosRespuestaTopico> actualizar(
            @PathVariable Long id,
            @RequestBody DatosActualizacionTopico datos) {

        return ResponseEntity.ok(topicoService.actualizar(id, datos));
    }

    // DELETE - DELETE /topicos/{id}
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar tópico", description = "Elimina (lógicamente) un tópico. Requiere autenticación.")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        topicoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
