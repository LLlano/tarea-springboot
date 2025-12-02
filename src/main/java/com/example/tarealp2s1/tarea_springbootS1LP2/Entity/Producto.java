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
@Table(name="TBL_PRODUCTOS")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDPRODUCTO", nullable = false, updatable = false)
    private Long idproducto;

    @NotNull(message = "El nombre no puede ser nulo")
    @NotBlank(message = "El nombre no puede estar en blanco")
    @Column(name = "NOMBRE", nullable = false, length = 200)
    private String nombre;

    @NotNull(message = "El precio no puede ser nulo")
    @Column(name = "PRECIO", nullable = false)
    private Double precio;

    @NotNull(message = "El stock no puede ser nulo")
    @Column(name = "STOCK", nullable = false)
    private Integer stock;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDCATEGORIA", nullable = false)
    private com.example.tarealp2s1.tarea_springbootS1LP2.Entity.Categoria categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDESTADO", nullable = false)
    private com.example.tarealp2s1.tarea_springbootS1LP2.Entity.Estado estado;
}