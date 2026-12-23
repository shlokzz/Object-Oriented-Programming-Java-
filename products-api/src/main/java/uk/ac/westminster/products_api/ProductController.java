package uk.ac.westminster.products_api;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;
import uk.ac.westminster.products_api.service.ProductService;

import java.util.List;

@RestController
public class ProductController {
    // Spring creates the ProductService and hands it over.
    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    // No @Autowired needed: one constructor,
    // so Spring uses it automatically

    @Operation(summary = "Get all products", description = "Returns every product in the catalogue")
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @Operation(summary = "Get a product by ID", description = "Returns one product. Responds 404 Not Found "
            + "if no product has this id.")
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @Operation(
            summary = "Add a new product",
            description = "Adds a new product to the system. Responds with 400 Bad Request if the product contains invalid data.")
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product) {
        // Temporary fix for Activity-3: Jackson cannot instantiate abstract Product class
        return productService.addProduct(product);
    }

    @Operation(summary = "Deletes a product by ID", description = "Deletes one product. Responds 404 Not Found "
            + "if no product has this id.")
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @Operation(summary = "Search products by name",
            description = "Retrieves a list of products whose names contain the specified search text.")
    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    @Operation(summary = "Get all product summaries",
            description = "Retrieves a list of summary descriptions for all available products.")
    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }
}
