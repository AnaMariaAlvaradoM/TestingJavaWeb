package com.TestingPrueba.TestingPruebaWeb.repository;

import com.TestingPrueba.TestingPruebaWeb.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> { }
