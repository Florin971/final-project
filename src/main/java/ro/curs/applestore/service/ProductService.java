package ro.curs.applestore.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.curs.applestore.dao.ProductRepository;
import ro.curs.applestore.dao.entity.Product;
import ro.curs.applestore.dto.ProductForm;
import ro.curs.applestore.exception.InsufficientStockException;
import ro.curs.applestore.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.security.Key;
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

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product ", id));
    }

    public List <Product> find(String q, Long categoryId, String sortKey) {
        Sort sort = toSort(sortKey);
        boolean hasText = q != null && !q.isEmpty();
        boolean hasCategory = categoryId != null;

        if (hasText && hasCategory) {
            return repository.findByCategoryIdAndNameContainingIgnoreCase(categoryId, q, sort);
        }
        if (hasCategory) {
            return repository.findByCategoryId(categoryId, sort);
        }
        if (hasText) {
            return repository.findByNameContainingIgnoreCase(q.trim(), sort);
        }
        return repository.findAll(sort);
    }
    private Sort toSort(String key) {
        if("price_asc".equals(key)) {
            return Sort.by("price").ascending();
        }
        if("price_desc".equals(key)) {
            return Sort.by("price").descending();
        }
        if("newest".equals(key)) {
            return Sort.by("id").ascending();
        }
        return Sort.by("name").ascending();
    }

    public List<Product> findQuantity() {
        return repository.findByQuantityGreaterThan(0);
    }

    public List<Product> searchInCategoryUnderPrice(String category, BigDecimal maxPrice) {
        return repository.searchInCategoryUnderPrice(category, maxPrice);
    }

    @Transactional
    public Product save(Product product) {
        return repository.save(product);
    }

    @Transactional
    public Product update(Long id, ProductForm form) {
        Product product = findById(id);
        applyForm(product, form);
        return repository.save(product);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findById(id));
    }

    @Transactional
    public void loweringStock(Long productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        Product product = findById(productId);
        if (product.getQuantity() < quantity) {
            throw new InsufficientStockException(product.getName(), quantity, product.getQuantity());
        }
        product.setQuantity(product.getQuantity() - quantity);
        repository.save(product);
    }
    @Transactional
    public void increaseStock(Long productId, int quantity) {
        if(quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        Product product = findById(productId);
        product.setQuantity(product.getQuantity() + quantity);
        repository.save(product);
    }

    @Transactional
    public Product create(ProductForm form) {
        Product product = new Product();
        applyForm(product, form);
        return repository.save(product);
    }

    private void applyForm(Product product, ProductForm form) {
        product.setName(form.getName());
        product.setDescription(form.getDescription());
        product.setPrice(form.getPrice());
        product.setQuantity(form.getQuantity());
        product.setImageUrl(form.getImageUrl());
        product.setCategory(categoryService.findById(form.getCategoryId()));
    }
}
