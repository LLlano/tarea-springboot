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
@Table(name="TBL_ESTADOS")
public class Estado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDESTADO", nullable = false, updatable = false)
    private Long idestado;

    @NotNull(message = "La descripción del estado no puede ser nulo")
    @NotBlank(message = "La descripción del estado no puede estar en blanco")
    @Column(name = "DESCRIPCION", nullable = false, length = 100)
    private String descripcion;
}