package org.example.it211_ss11_hw02;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ProductServiceTest {

    private ProductService.ProductRepository productRepository;

    private ProductService productService;

    @BeforeEach
    void setUp() {

        productRepository =
                mock(ProductService.ProductRepository.class);

        productService =
                new ProductService(productRepository);
    }

    // Happy Path - thêm tồn kho
    @Test
    void shouldAddStockSuccessfully() {

        ProductService.Product product =
                new ProductService.Product("P01", 100);

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        int result =
                productService.updateStock("P01", 20);

        assertThat(result).isEqualTo(120);

        assertThat(product.getStockQuantity())
                .isEqualTo(120);

        verify(productRepository).save(product);
    }

    // Happy Path - trừ tồn kho
    @Test
    void shouldSubtractStockSuccessfully() {

        ProductService.Product product =
                new ProductService.Product("P01", 100);

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        int result =
                productService.updateStock("P01", -30);

        assertThat(result).isEqualTo(70);

        assertThat(product.getStockQuantity())
                .isEqualTo(70);

        verify(productRepository).save(product);
    }

    // Unhappy Path - tồn kho âm
    @Test
    void shouldThrowExceptionWhenStockBecomesNegative() {

        ProductService.Product product =
                new ProductService.Product("P01", 10);

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        assertThatThrownBy(() ->
                productService.updateStock("P01", -20))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Resulting stock would be negative");

        verify(productRepository, never())
                .save(any());
    }

    // Unhappy Path - product không tồn tại
    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        when(productRepository.findById("P99"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                productService.updateStock("P99", 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Product not found with ID: P99");

        verify(productRepository, never())
                .save(any());
    }

    // Verify save được gọi
    @Test
    void shouldCallSaveAfterUpdatingStock() {

        ProductService.Product product =
                new ProductService.Product("P01", 50);

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        productService.updateStock("P01", 10);

        verify(productRepository, times(1))
                .save(product);
    }
}
