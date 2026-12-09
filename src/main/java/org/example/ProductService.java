package org.example;

import org.example.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
       this.repository = repository;
    }

    public List<Product> getAllProducts (){
        return repository.findAll();
    }

    public Product addProduct(Product product){
        return repository.save(product);
    }

    public  Product getProductById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProduct(Long id){
        getProductById(id);          // throws 404 if it is not there
        repository.delete(id);
    }

    public List<Product> findByName(String name){
        return repository.findAll().stream()
                .filter(p-> p.getName().contains(name))
                .toList();
    }

    public List<String> getAllSummaries(){
        List<String> summaries = new ArrayList<>();
        for (Product p : repository.findAll()){
            summaries.add(p.getSummary());
        }
        return summaries;
    }
}