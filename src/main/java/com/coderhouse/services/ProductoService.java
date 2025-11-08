package com.coderhouse.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coderhouse.interfaces.CRUDInterface;
import com.coderhouse.models.Categoria;
import com.coderhouse.models.Producto;
import com.coderhouse.repositories.CategoriaRepository;
import com.coderhouse.repositories.ProductoRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductoService implements CRUDInterface<Producto, Long> {

    private final String message = "Producto no encontrado";
    private final String messageCat = "Categoría no encontrada";

    @Autowired
    private ProductoRepository repo;

    @Autowired
    private CategoriaRepository repoCategoria;

    @Override
    public List<Producto> findAll() {
        return repo.findAll();
    }

    @Override
    public Producto findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(message));
    }

    @Override
    @Transactional
    public Producto save(Producto productoNuevo) {
        if (productoNuevo.getNombre() != null && repo.existsByNombre(productoNuevo.getNombre())) {
            throw new IllegalStateException("El producto con este nombre ya existe");
        }
        return repo.save(productoNuevo);
    }

    @Override
    @Transactional
    public Producto update(Long id, Producto productoActualizado) {
        Producto producto = findById(id);

        if (productoActualizado.getNombre() != null && !productoActualizado.getNombre().isEmpty()) {
            producto.setNombre(productoActualizado.getNombre());
        }
        if (productoActualizado.getPrecio() != null) {
            producto.setPrecio(productoActualizado.getPrecio());
        }
        if (productoActualizado.getStock() != null) {
            producto.setStock(productoActualizado.getStock());
        }

        return repo.save(producto);
    }

    @Override
    public void deleteById(Long id) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException(message);
        }
        repo.deleteById(id);
    }

    @Transactional
    public Producto asignarCategoriaAUnProducto(Long productoId, Long categoriaId) {
        Producto producto = repo.findById(productoId)
                .orElseThrow(() -> new IllegalArgumentException(message));

        Categoria categoria = repoCategoria.findById(categoriaId)
                .orElseThrow(() -> new IllegalArgumentException(messageCat));

        if (producto.getCategoria() != null && producto.getCategoria().getId().equals(categoriaId)) {
            throw new IllegalStateException("El producto ya tiene esta categoría asignada");
        }

        producto.setCategoria(categoria);

        return repo.save(producto);
    }
}
