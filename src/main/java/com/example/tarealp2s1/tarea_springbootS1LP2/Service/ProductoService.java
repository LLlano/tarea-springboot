package com.example.tarealp2s1.tarea_springbootS1LP2.Service;

import com.example.tarealp2s1.tarea_springbootS1LP2.Entity.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    Producto create(Producto producto);
    Producto update(Long id, Producto producto);
    void delete(Long id);
    Optional<Producto> getProducto(Long id);
    List<Producto> getProductos();
}