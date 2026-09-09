package ro.curs.applestore.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.curs.applestore.dao.CategoryRepository;
import ro.curs.applestore.dao.entity.Category;
import ro.curs.applestore.exception.ResourceNotFoundException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CategoryService {
    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public List<Category> findAll() {
        return repository.findAll();
    }

    public Category findById(long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category id " + id + " was not found."));
    }

    @Transactional
    public Category create(Category category) {
        if(repository.existsByName(category.getName())) {
            throw new IllegalArgumentException("There is already a category with this name " + category.getName());
        }
        return repository.save(category);
    }
    @Transactional
    public Category update(long id , Category date){
        Category existing = findById(id);
        existing.setName(date.getName());
        existing.setDescription(date.getDescription());
        return repository.save(existing);
    }
    @Transactional
    public void deleteById(long id) {
        Category category = findById(id);
        repository.delete(category);
    }
}
