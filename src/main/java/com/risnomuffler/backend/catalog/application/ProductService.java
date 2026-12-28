package com.risnomuffler.backend.catalog.application;

import com.risnomuffler.backend.catalog.domain.Product;
import com.risnomuffler.backend.catalog.domain.ProductRepository;
import com.risnomuffler.backend.shared.NotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Logika bisnis modul katalog. */
@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> search(String keyword, String type) {
        return repository.search(keyword, type);
    }

    public Product get(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produk " + id + " tidak ditemukan"));
    }

    @Transactional
    public Product create(Product product) {
        return repository.insert(product);
    }

    @Transactional
    public Product update(Product product) {
        get(product.id());
        repository.update(product);
        return product;
    }

    @Transactional
    public void delete(int id) {
        if (!repository.delete(id)) {
            throw new NotFoundException("Produk " + id + " tidak ditemukan");
        }
    }
}
