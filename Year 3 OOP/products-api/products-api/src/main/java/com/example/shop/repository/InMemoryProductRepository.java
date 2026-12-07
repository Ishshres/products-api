package com.example.shop.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.Product;

import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository{
    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository(){}

    @Override
    public Product save(Product product) {
        if (product.getId() == null){
            product.setId(nextId++);
        }
        store.put(product.getId(), product);
        return product;

    }
    @Override
    public List<Product> findAll(){
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id){
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id){
        store.remove(id);
    }
}
