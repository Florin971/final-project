package ro.curs.applestore.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.curs.applestore.dao.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
