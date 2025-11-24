
package com.example.Vehiculos.Domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;


@Entity
public class Publicaciones {
    
      @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String titulo;
    private String descripcion;
    @ManyToOne
    private Usuario usuario;
    @ManyToOne
    private Vehiculo vehiculo;
    

}
