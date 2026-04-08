package com.prueba.escalonasebastian.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.prueba.escalonasebastian.model.Recurso;
@Repository
public class RecursoRepository {
    private List<Recurso> listarRecursos = new ArrayList<>();

    public Recurso save(Recurso recurso) {
        listarRecursos.add(recurso);
        return recurso;
    }

    public List<Recurso> leerTodos() {
        return listarRecursos;
    }

    public Recurso modificarRecurso(String nombre, Recurso recurso) {
        Recurso recursoExistente = buscarPorNombre(nombre);
        if(recursoExistente != null) {
            recursoExistente.setNombre(recurso.getNombre());
            recursoExistente.setDisponibilidad(recurso.getDisponibilidad());
            recursoExistente.setResponsable(recurso.getResponsable());
            recursoExistente.setFechaCreacion(recurso.getFechaCreacion());
            recursoExistente.setTipoRecurso(recurso.getTipoRecurso());
            recursoExistente.setCantidadRecurso(recurso.getCantidadRecurso());
            return recursoExistente;
        }return null;
    }

    public Recurso buscarPorNombre(String nombre) {
        for(Recurso recurso : listarRecursos) {
            if(recurso.getNombre().equals(nombre)) {
                return recurso;
            }
        }
        return null;
    }

    public boolean eliminarRecurso(String nombre) {
        return listarRecursos.removeIf(recurso -> recurso.getNombre().equals(nombre));
    }
    
}
