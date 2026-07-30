package ro.curs.applestore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.curs.applestore.entity.Produs;

import java.math.BigDecimal;
import java.util.List;

public interface ProdusRepository  extends JpaRepository<Produs, Long> {

    List<Produs> findByNameContainingIgnoreCase(String fragment);

    List<Produs> findByCategorieId(Long categorieId);

    List<Produs> findByQuantityGreaterThan(Integer minim);

    @Query("""
           select p from Produs p
           where p.categorie.name = :categorie
             and p.price <= :pretMaxim
           order by p.price desc
           """)
    List<Produs> cautaInCategorieSubPret(@Param("categorie") String categorie,
                                         @Param("priceMax") BigDecimal priceMax);
}
