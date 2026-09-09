package ro.curs.applestore.controller.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.curs.applestore.dao.entity.Category;
import ro.curs.applestore.dto.CategoryDto;
import ro.curs.applestore.service.CategoryService;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryRestController {

    private final CategoryService categoryService;

    public CategoryRestController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<CategoryDto> list() {
        return categoryService.findAll()
                .stream()
                .map(CategoryDto::from)
                .toList();
    }

    @GetMapping("/{id}")
    public CategoryDto one(@PathVariable Long id) {
        return CategoryDto.from(categoryService.findById(id));
    }

    @PostMapping
    public ResponseEntity<CategoryDto> create(@RequestBody CategoryDto dto) {
        Category created = categoryService.create(
                new Category(dto.name(), dto.description()));
        return ResponseEntity.status(HttpStatus.CREATED).body(CategoryDto.from(created));
    }

    @PutMapping("/{id}")
    public CategoryDto update(@PathVariable Long id, @RequestBody CategoryDto dto) {
        Category updated = categoryService.update(id,
                new Category(dto.name(), dto.description()));
        return CategoryDto.from(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
