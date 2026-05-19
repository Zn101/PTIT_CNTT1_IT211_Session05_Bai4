package re.cntt1.ptit_cntt1_it211_session05_bai3.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.cntt1.ptit_cntt1_it211_session05_bai3.model.entity.Product;
import re.cntt1.ptit_cntt1_it211_session05_bai3.repository.ProductRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    // GET all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(repository.findAll());
    }

    // GET product by id
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Optional<Product> product = repository.findById(id);

        return product
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST create product
    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
        product.setId(null);

        Product savedProduct = repository.save(product);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    // PUT update full product
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateFull(
            @PathVariable Long id,
            @Valid @RequestBody Product product
    ) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        product.setId(id);

        Product updatedProduct = repository.save(product);

        return ResponseEntity.ok(updatedProduct);
    }

    // PATCH update partial product
    @PatchMapping("/{id}")
    public ResponseEntity<Product> updatePartial(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {

        Optional<Product> optionalProduct = repository.findById(id);

        if (optionalProduct.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Product product = optionalProduct.get();

        if (updates.containsKey("name")) {
            String name = updates.get("name").toString();

            if (name.isBlank()) {
                return ResponseEntity.badRequest().build();
            }

            product.setName(name);
        }

        if (updates.containsKey("price")) {
            double price = Double.parseDouble(updates.get("price").toString());

            if (price <= 0) {
                return ResponseEntity.badRequest().build();
            }

            product.setPrice(price);
        }

        Product updatedProduct = repository.save(product);

        return ResponseEntity.ok(updatedProduct);
    }

    // DELETE product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}