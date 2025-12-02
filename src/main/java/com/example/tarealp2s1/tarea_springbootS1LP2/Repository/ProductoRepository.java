package com.example.tarealp2s1.tarea_springbootS1LP2.Repository;

import com.example.tarealp2s1.tarea_springbootS1LP2.Entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    @Query("SELECT p FROM Producto p JOIN FETCH p.categoria JOIN FETCH p.estado")
    List<Producto> findAllWithCategoriaAndEstado();

    // Nueva consulta para buscar un producto por ID y cargar las relaciones
    @Query("SELECT p FROM Producto p JOIN FETCH p.categoria JOIN FETCH p.estado WHERE p.idproducto = :id")
    Optional<Producto> findByIdWithCategoriaAndEstado(@Param("id") Long id);
}