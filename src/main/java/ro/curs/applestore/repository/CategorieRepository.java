package ro.curs.applestore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.curs.applestore.entity.Categorie;

import java.util.Optional;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {

    Optional<Categorie> findByName(String name);

    boolean existsByName(String name);
}
