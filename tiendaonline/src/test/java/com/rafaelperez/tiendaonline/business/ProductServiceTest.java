package com.rafaelperez.tiendaonline.business;

import com.rafaelperez.tiendaonline.persistenceLayer.dao.ProductDAO;
import com.rafaelperez.tiendaonline.persistenceLayer.repository.ProductRepository;
import com.rafaelperez.tiendaonline.persistenceLayer.entity.ProductEntity;
import com.rafaelperez.tiendaonline.business.service.impl.ProductServiceImpl;
import com.rafaelperez.tiendaonline.business.dto.ProductDTO;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("ProductService - Unit Tests")
class ProductServiceTest {

    // 1️⃣ Creamos el mock
    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductDAO productDAO;


    // 2️⃣ Inyectamos el mock en la clase que queremos probar
    @InjectMocks
    private ProductServiceImpl productService;

    @BeforeEach
    void setUp() {
        // Inicializa los mocks antes de cada prueba
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetProductById_Found() {
        // Arrange → definimos qué debe devolver el mock
        ProductEntity product = new ProductEntity();
        product.setId(2L);
        product.setName("Laptop");
        product.setDescription("Es un Laptop");
        product.setStock(300);
        BigDecimal price = new BigDecimal("3000");
        product.setPrice(price);

        when(productRepository.findById(2L)).thenReturn(Optional.of(product));

        // Act → llamamos al método real
        ProductDTO result = productService.getProductById(2L);

        // Assert → verificamos el resultado
        assertNotNull(result);
        assertEquals("Laptop", result.getName());

        // Verificamos que el mock fue llamado una vez
        verify(productRepository, times(1)).findById(2L);
    }

    @Test
    void testGetProductById_NotFound() {
        // Arrange → simulamos que no existe el producto
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert → debe lanzar excepción
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> productService.getProductById(99L));

        assertEquals("Producto no encontrado con ID: ", ex.getMessage());
    }
}
