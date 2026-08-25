package ro.curs.applestore.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.curs.applestore.dao.ProductRepository;
import ro.curs.applestore.dao.entity.Product;
import ro.curs.applestore.exception.InsufficientStockException;
import ro.curs.applestore.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductService {
    private final ProductRepository repository;
    private final CategoryService categoryService;

    public ProductService(ProductRepository repository, CategoryService categoryService) {
        this.repository = repository;
        this.categoryService = categoryService;
    }
    public List<Product> findAll() {
        return repository.findAll();
    }

    public List<Product> findById(Long id) {
        return Collections.singletonList(repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product ", id)));
    }
    public List<Product> search(String fragment){
        if(fragment == null || fragment.isBlank()){
            return findAll();
        }
        return repository.findByNameContainingIgnoreCase(fragment.trim());
    }
    public List<Product> findQuantity(){
        return repository.findByQuantityGreaterThan(0);
    }
    public List<Product> searchInCategoryUnderPrice(String category, BigDecimal maxPrice){
        return searchInCategoryUnderPrice(category, maxPrice);
    }

    @Transactional
    public Product save(Product product) {
        return repository.save(product);
    }
    @Transactional
    public Product update(Long id, Product date) {
        Product existent = (Product) findById(id);
        existent.setName(date.getName());
        existent.setCategory(date.getCategory());
        existent.setDescription(date.getDescription());
        existent.setPrice(date.getPrice());
        existent.setQuantity(date.getQuantity());
        return repository.save(existent);
    }
    @Transactional
    public void delete(Long id) {
        repository.delete((Product) findById(id));
    }
    public void loweringStock(long productId, int quantity) {
            Product product = (Product) findById(productId);
            if(quantity <= 0){
                throw new IllegalArgumentException("Quantity must be greater than 0");
            }
        if(product.getQuantity() < quantity){
            throw new InsufficientStockException(product.getName(), quantity, product.getQuantity());
        }
        product.setQuantity(product.getQuantity() - quantity);
            repository.save(product);
    }
}
