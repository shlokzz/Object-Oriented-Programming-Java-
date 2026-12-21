package uk.ac.westminster.products_api;
import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

import java.util.List;

@Service
public class ProductService {
    // The interface, never the implementation.
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }
    public List<Product> findAll() {
        return repository.findAll();
    }
    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
    public Product addProduct(Product product) {
        return repository.save(product);
    }
    public void deleteProduct(Long id) {
        findById(id); // throws 404 if it is not there
        repository.delete(id);
    }
}