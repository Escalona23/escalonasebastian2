package com.prueba.escalonasebastian.model;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Recurso {
    
    
    @NotBlank (message = "El nombre del recurso no puede estar vacío")
    @Size (message = "El nombre del recurso debe tener entre 3 y 50 caracteres", min = 3, max = 50 )
    private String nombre;



    @NotBlank (message = "La disponibilidad del recurso no puede estar vacía")
    @Size (message = "La disponibilidad del recurso debe tener entre 3 y 20 caracteres", min = 3, max = 20 )
    private String disponibilidad;



    @NotBlank (message = "El responsable del recurso no puede estar vacío")
    @Size (message = "El responsable del recurso debe tener entre 3 y 100 caracteres", min = 3, max = 100 )
    private String responsable;


    @NotNull(message = "La fecha de creación del recurso es obligatoria")
    private LocalDate fechaCreacion;


    @NotBlank (message = "El tipo del recurso no puede estar vacío")
    @Size (message = "El tipo del recurso debe tener entre 3 y 30 caracteres", min = 3, max = 30 )
    private String tipoRecurso;

    @Min (message = "La cantidad del recurso debe ser un número positivo", value = 1)
    @Max (message = "La cantidad del recurso no puede exceder 1000", value = 1000)
    private int cantidadRecurso;


}
