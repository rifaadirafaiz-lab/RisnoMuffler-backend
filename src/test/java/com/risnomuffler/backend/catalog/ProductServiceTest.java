package com.risnomuffler.backend.catalog;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.risnomuffler.backend.catalog.application.ProductService;
import com.risnomuffler.backend.catalog.domain.Product;
import com.risnomuffler.backend.catalog.domain.ProductRepository;
import com.risnomuffler.backend.shared.NotFoundException;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class ProductServiceTest {
    private final ProductRepository repository = mock(ProductRepository.class);
    private final ProductService service = new ProductService(repository);

    @Test
    void updateProdukYangTidakAdaDitolak() {
        when(repository.findById(9)).thenReturn(Optional.empty());
        Product product = new Product(9, "Racing", "Matic", BigDecimal.TEN, 1);

        assertThrows(NotFoundException.class, () -> service.update(product));
        verify(repository, never()).update(any());
    }

    @Test
    void hapusProdukYangTidakAdaDitolak() {
        when(repository.delete(9)).thenReturn(false);

        assertThrows(NotFoundException.class, () -> service.delete(9));
    }
}
