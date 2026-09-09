package ro.curs.applestore.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.curs.applestore.dao.UserRepository;
import ro.curs.applestore.dao.entity.Role;
import ro.curs.applestore.dao.entity.User;
import ro.curs.applestore.dto.RegisterForm;
import ro.curs.applestore.exception.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
    @Transactional
    public User register(RegisterForm form) {
        User user = new User(
                form.getEmail(),
                passwordEncoder.encode(form.getPassword()),
                form.getFullName(),
                Role.USER);
        return userRepository.save(user);
    }
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User with email " + email + "was not found"));
    }
}
