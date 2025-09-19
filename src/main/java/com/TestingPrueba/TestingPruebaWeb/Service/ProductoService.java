package com.TestingPrueba.TestingPruebaWeb.Service;

import com.TestingPrueba.TestingPruebaWeb.model.Producto;
import com.TestingPrueba.TestingPruebaWeb.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class ProductoService {
    private final ProductoRepository repo;
    public ProductoService(ProductoRepository repo) { this.repo = repo; }

    public List<Producto> listarProductos() { return repo.findAll(); }
    public Optional<Producto> obtenerProductoPorId(Long id) { return repo.findById(id); }
    public Producto guardarProducto(Producto p) { return repo.save(p); }
    public void eliminarProducto(Long id) { repo.deleteById(id); }
}