package com.TestingPrueba.TestingPruebaWeb;


import com.TestingPrueba.TestingPruebaWeb.Service.ProductoService;
import com.TestingPrueba.TestingPruebaWeb.model.Producto;
import com.TestingPrueba.TestingPruebaWeb.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServicioTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private Producto producto1;

    @BeforeEach
    void setUp() {
        producto1 = new Producto(1L, "Camisa", 25.0);
    }

    @Test
    void listarProductos_debeDevolverLista() {
        when(productoRepository.findAll()).thenReturn(List.of(producto1));

        List<Producto> productos = productoService.listarProductos();

        assertNotNull(productos);
        assertEquals(1, productos.size());
        assertEquals("Camisa", productos.get(0).getNombre());
        verify(productoRepository, times(1)).findAll();
    }

    @Test
    void obtenerProductoPorId_encontrado() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto1));

        Optional<Producto> opt = productoService.obtenerProductoPorId(1L);
        assertTrue(opt.isPresent());
        assertEquals("Camisa", opt.get().getNombre());
        verify(productoRepository).findById(1L);
    }

    @Test
    void obtenerProductoPorId_noEncontrado() {
        when(productoRepository.findById(2L)).thenReturn(Optional.empty());

        Optional<Producto> opt = productoService.obtenerProductoPorId(2L);
        assertFalse(opt.isPresent());
        verify(productoRepository).findById(2L);
    }

    @Test
    void guardarProducto_debeLlamarSave_y_retornarProducto() {
        when(productoRepository.save(any())).thenReturn(producto1);
        Producto p = new Producto(null,"Camisa",25.0);

        Producto saved = productoService.guardarProducto(p);

        assertNotNull(saved);
        assertEquals("Camisa", saved.getNombre());
        ArgumentCaptor<Producto> captor = ArgumentCaptor.forClass(Producto.class);
        verify(productoRepository).save(captor.capture());
        assertEquals("Camisa", captor.getValue().getNombre());
    }
}
