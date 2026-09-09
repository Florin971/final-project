package ro.curs.applestore.controller.api;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.curs.applestore.dto.ProductDto;
import ro.curs.applestore.dto.ProductForm;
import ro.curs.applestore.service.ProductService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductRestController {

    private final ProductService productService;

    public ProductRestController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductDto> list(@RequestParam(required = false) String q,
                                 @RequestParam(required = false) Long categoryId,
                                 @RequestParam(required = false) String sort) {
        return productService.find(q, categoryId, sort)
                .stream()
                .map(ProductDto::from)
                .toList();
    }
    @GetMapping("/{id}")
    public ProductDto one(@PathVariable Long id) {
        return ProductDto.from(productService.findById(id));
    }
    @PostMapping
    public ResponseEntity<ProductDto> create(@Valid @RequestBody ProductForm form) {
        ProductDto created = ProductDto.from(productService.create(form));
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    @PutMapping("/{id}")
    public ProductDto update(@PathVariable Long id, @Valid @RequestBody ProductForm form) {
        return ProductDto.from(productService.update(id, form));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
