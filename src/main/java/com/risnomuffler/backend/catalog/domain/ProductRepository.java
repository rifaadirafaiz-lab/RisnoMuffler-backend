package com.risnomuffler.backend.catalog.domain;

import java.util.List;
import java.util.Optional;

/** Kontrak penyimpanan. Lapisan service bergantung pada interface ini (DIP). */
public interface ProductRepository {
    List<Product> search(String keyword, String type);
    Optional<Product> findById(int id);
    Product insert(Product product);
    void update(Product product);
    boolean delete(int id);
}
