package com.risnomuffler.backend.catalog.web;

import com.risnomuffler.backend.catalog.application.ProductService;
import com.risnomuffler.backend.catalog.domain.Product;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
class ProductController {
    private final ProductService service;

    ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    List<Product> search(@RequestParam(name = "q", required = false) String keyword,
                         @RequestParam(name = "type", required = false) String type) {
        return service.search(keyword, type);
    }

    @GetMapping("/{id}")
    Product get(@PathVariable("id") int id) {
        return service.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    Product create(@Valid @RequestBody ProductRequest request) {
        return service.create(request.toProduct(0));
    }

    @PutMapping("/{id}")
    Product update(@PathVariable("id") int id, @Valid @RequestBody ProductRequest request) {
        return service.update(request.toProduct(id));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable("id") int id) {
        service.delete(id);
    }
}
