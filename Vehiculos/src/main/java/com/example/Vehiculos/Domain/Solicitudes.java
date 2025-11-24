

package com.example.Vehiculos.Domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Solicitudes {
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String mensaje;
    @ManyToOne
    private User solicitante;
    @ManyToOne
    private Publicacion publicacion;

}
