package com.farid.todoapi.controller;

import com.farid.todoapi.model.Tarea;
import com.farid.todoapi.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
@CrossOrigin(origins = "*") // Permite conexión desde el frontend
public class TareaController {

    @Autowired
    private TareaService tareaService;

    // GET /api/tareas → Obtener todas las tareas
    @GetMapping
    public ResponseEntity<List<Tarea>> obtenerTodas() {
        return ResponseEntity.ok(tareaService.obtenerTodas());
    }

    // GET /api/tareas/{id} → Obtener tarea por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerPorId(@PathVariable Long id) {
        return tareaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/tareas → Crear nueva tarea
    @PostMapping
    public ResponseEntity<Tarea> crearTarea(@Valid @RequestBody Tarea tarea) {
        Tarea nueva = tareaService.crearTarea(tarea);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    // PUT /api/tareas/{id} → Actualizar tarea completa
    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizarTarea(@PathVariable Long id,
                                                  @Valid @RequestBody Tarea tarea) {
        try {
            return ResponseEntity.ok(tareaService.actualizarTarea(id, tarea));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // PATCH /api/tareas/{id}/completar → Marcar como completada
    @PatchMapping("/{id}/completar")
    public ResponseEntity<Tarea> completarTarea(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(tareaService.completarTarea(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/tareas/{id} → Eliminar tarea
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id) {
        try {
            tareaService.eliminarTarea(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/tareas/estado?completada=false → Filtrar por estado
    @GetMapping("/estado")
    public ResponseEntity<List<Tarea>> obtenerPorEstado(
            @RequestParam Boolean completada) {
        return ResponseEntity.ok(tareaService.obtenerPorEstado(completada));
    }

    // GET /api/tareas/prioridad?nivel=ALTA → Filtrar por prioridad
    @GetMapping("/prioridad")
    public ResponseEntity<List<Tarea>> obtenerPorPrioridad(
            @RequestParam Tarea.Prioridad nivel) {
        return ResponseEntity.ok(tareaService.obtenerPorPrioridad(nivel));
    }

    // GET /api/tareas/buscar?titulo=comprar → Buscar por título
    @GetMapping("/buscar")
    public ResponseEntity<List<Tarea>> buscarPorTitulo(
            @RequestParam String titulo) {
        return ResponseEntity.ok(tareaService.buscarPorTitulo(titulo));
    }
}
