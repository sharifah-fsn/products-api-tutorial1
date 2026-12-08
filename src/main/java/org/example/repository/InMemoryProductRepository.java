package org.example.repository;

import org.example.DigitalProduct;
import org.example.PhysicalProduct;
import org.example.Product;
import org.springframework.stereotype.Repository;


import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        save(new DigitalProduct(null, "E-Book", 1500.00, "https://example.com/ebook", 345.7));
        save(new PhysicalProduct(null, "Keyboard", 8500.00, 10, "45 x 3 x 15"));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId++);   // assign BEFORE putting in the map
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }


}
