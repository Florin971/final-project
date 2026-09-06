package ro.curs.applestore.dao;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.curs.applestore.dao.entity.Product;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCase(String fragment, Sort sort);

    List<Product> findByCategoryId(Long categoryId, Sort sort);

    List<Product> findByCategoryIdAndNameContainingIgnoreCase(Long categoryId,
                                                              String fragment,
                                                              Sort sort);

    List<Product> findByQuantityGreaterThan(Integer minQuantity);

    @Query("""
           select p from Product p
           where p.category.name = :category
             and p.price <= :priceMax
           order by p.price desc
           """)
    List<Product> searchInCategoryUnderPrice(@Param("category") String category,
                                             @Param("priceMax") BigDecimal priceMax);
}
