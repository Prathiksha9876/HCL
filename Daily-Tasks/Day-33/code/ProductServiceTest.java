import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldReturnProductWhenProductExists() {
        Product product = new Product(1L, "Laptop", 55000.0);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        Product result = productService.getProductById(1L);

        assertEquals("Laptop", result.getName());
        assertEquals(55000.0, result.getPrice());
        verify(productRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenProductDoesNotExist() {
        when(productRepository.findById(2L))
                .thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> productService.getProductById(2L)
        );

        assertEquals("Product not found with id: 2", exception.getMessage());
        verify(productRepository).findById(2L);
    }

    @Test
    void shouldSaveProductUsingRepository() {
        Product product = new Product(null, "Phone", 25000.0);
        Product savedProduct = new Product(3L, "Phone", 25000.0);

        when(productRepository.save(product)).thenReturn(savedProduct);

        Product result = productService.addProduct(product);

        assertEquals(3L, result.getId());
        assertEquals("Phone", result.getName());
        verify(productRepository).save(product);
    }
}
