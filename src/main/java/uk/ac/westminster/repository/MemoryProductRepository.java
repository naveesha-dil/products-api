package uk.ac.westminster.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.Product;


import java.util.*;

@Repository
public class MemoryProductRepository implements ProductRepository {
    @Override
    public List<Product> findAll() {
       return new ArrayList<>(store.values());

    }

    @Override
    public Optional<Product> findById(Long id) {
        Optional <Product> product = Optional.empty();
        return Optional .empty();
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId);
            nextId++;
            store.put(product.getId(),  product);
        }

        return product;
    }

    @Override
    public void delete(Long id) {

    }
    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;
}
