package edu.gsu.cs.compliance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.gsu.cs.compliance.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
