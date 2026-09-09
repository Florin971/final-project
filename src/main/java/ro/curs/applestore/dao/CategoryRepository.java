package ro.curs.applestore.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.curs.applestore.dao.entity.Category;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByName(String name);

    boolean existsByName(String name);
}
