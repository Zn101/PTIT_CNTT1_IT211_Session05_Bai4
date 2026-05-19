package re.cntt1.ptit_cntt1_it211_session05_bai3.service;

import re.cntt1.ptit_cntt1_it211_session05_bai3.model.entity.Product;
import re.cntt1.ptit_cntt1_it211_session05_bai3.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
}