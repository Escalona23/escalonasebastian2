package com.prueba.escalonasebastian.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.escalonasebastian.model.Recurso;
import com.prueba.escalonasebastian.service.RecursoService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("api/v1/recursos")
public class RecursoController {
    @Autowired
    private RecursoService recursoService;

    @PostMapping
    public ResponseEntity<String> postRecurso(@Valid @RequestBody Recurso recurso) {
        recursoService.create(recurso);
        return ResponseEntity.ok("Recurso creado exitosamente");
    }

    @GetMapping
    public List<Recurso> getRecursos() {
        return recursoService.getAllRecursos();
    }

    @PutMapping("{nombre}")
    public Recurso updateRecurso(@PathVariable String nombre, @Valid @RequestBody Recurso recurso) {
        return recursoService.update(nombre, recurso);
    }

    @GetMapping("{nombre}")
    public Recurso getRecursoByNombre(@PathVariable String nombre) {
        return recursoService.getRecursoByNombre(nombre);
    }

    @DeleteMapping("eliminar/{nombre}")
    public String deleteRecurso(@PathVariable String nombre){
        if(recursoService.delete(nombre)) {
            return "Recurso eliminado exitosamente";
        }
        return "No fue posible eliminar el recurrso";
    }
}
