package com.farid.todoapi.service;

import com.farid.todoapi.model.Tarea;
import com.farid.todoapi.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TareaService {

    @Autowired
    private TareaRepository tareaRepository;

    // Obtener todas las tareas
    public List<Tarea> obtenerTodas() {
        return tareaRepository.findAll();
    }

    // Obtener tarea por ID
    public Optional<Tarea> obtenerPorId(Long id) {
        return tareaRepository.findById(id);
    }

    // Crear nueva tarea
    public Tarea crearTarea(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    // Actualizar tarea existente
    public Tarea actualizarTarea(Long id, Tarea tareaActualizada) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con ID: " + id));

        tarea.setTitulo(tareaActualizada.getTitulo());
        tarea.setDescripcion(tareaActualizada.getDescripcion());
        tarea.setCompletada(tareaActualizada.getCompletada());
        tarea.setPrioridad(tareaActualizada.getPrioridad());

        return tareaRepository.save(tarea);
    }

    // Marcar tarea como completada
    public Tarea completarTarea(Long id) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con ID: " + id));
        tarea.setCompletada(true);
        return tareaRepository.save(tarea);
    }

    // Eliminar tarea
    public void eliminarTarea(Long id) {
        if (!tareaRepository.existsById(id)) {
            throw new RuntimeException("Tarea no encontrada con ID: " + id);
        }
        tareaRepository.deleteById(id);
    }

    // Filtrar por estado
    public List<Tarea> obtenerPorEstado(Boolean completada) {
        return tareaRepository.findByCompletada(completada);
    }

    // Filtrar por prioridad
    public List<Tarea> obtenerPorPrioridad(Tarea.Prioridad prioridad) {
        return tareaRepository.findByPrioridad(prioridad);
    }

    // Buscar por título
    public List<Tarea> buscarPorTitulo(String titulo) {
        return tareaRepository.findByTituloContainingIgnoreCase(titulo);
    }
}
