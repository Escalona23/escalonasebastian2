package com.prueba.escalonasebastian.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prueba.escalonasebastian.model.Recurso;
import com.prueba.escalonasebastian.repository.RecursoRepository;

import jakarta.validation.Valid;
@Service
public class RecursoService {
    @Autowired
    private RecursoRepository recursoRepository;

    public Recurso create(Recurso recurso) {
        return recursoRepository.save(recurso);

    }

    public List<Recurso> getAllRecursos() {
        return recursoRepository.leerTodos();
    }

    public Recurso update(String nombre, Recurso recurso) {
        return recursoRepository.modificarRecurso(nombre, recurso);
    }

    public Recurso getRecursoByNombre(String nombre) {
        return recursoRepository.buscarPorNombre(nombre);
    }

    public boolean delete(String nombre) {
        return recursoRepository.eliminarRecurso(nombre);
    }
}