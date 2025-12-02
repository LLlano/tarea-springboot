package com.example.tarealp2s1.tarea_springbootS1LP2.Service;

import com.example.tarealp2s1.tarea_springbootS1LP2.Entity.Producto;
import com.example.tarealp2s1.tarea_springbootS1LP2.Repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements com.example.tarealp2s1.tarea_springbootS1LP2.Service.ProductoService {
    private final ProductoRepository repository;

    public ProductoServiceImpl(ProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Producto create(Producto producto) {
        return repository.save(producto);
    }

    @Override
    public Producto update(Long id, Producto producto) {
        return repository.findById(id)
                .map(productoExistente -> {
                    productoExistente.setNombre(producto.getNombre());
                    productoExistente.setPrecio(producto.getPrecio());
                    productoExistente.setStock(producto.getStock());
                    productoExistente.setCategoria(producto.getCategoria());
                    productoExistente.setEstado(producto.getEstado());
                    return repository.save(productoExistente);
                }).orElseThrow(() -> new RuntimeException("No existe el producto con el id: " + id));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<Producto> getProducto(Long id){

        return repository.findByIdWithCategoriaAndEstado(id);
    }

    @Override
    public List<Producto> getProductos() {
        return repository.findAllWithCategoriaAndEstado();
    }
}