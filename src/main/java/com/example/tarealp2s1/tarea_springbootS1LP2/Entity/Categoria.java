package com.example.tarealp2s1.tarea_springbootS1LP2.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@EqualsAndHashCode(callSuper=false)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="TBL_CATEGORIAS")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false, updatable = false)
    private Long id;
    @NotNull(message = "La descripción no puede ser nulo")
    @NotBlank(message = "La descripción no puede estar en blanco")
    @Column(name = "DESCRIPCION", nullable = false, length = 200)
    private String descripcion;

}
