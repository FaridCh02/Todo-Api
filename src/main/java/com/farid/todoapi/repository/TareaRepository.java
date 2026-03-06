package com.farid.todoapi.repository;

import com.farid.todoapi.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {

    // Buscar tareas por estado (completada o pendiente)
    List<Tarea> findByCompletada(Boolean completada);

    // Buscar tareas por prioridad
    List<Tarea> findByPrioridad(Tarea.Prioridad prioridad);

    // Buscar tareas cuyo título contenga cierto texto (sin importar mayúsculas)
    List<Tarea> findByTituloContainingIgnoreCase(String titulo);
}
