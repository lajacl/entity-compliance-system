package edu.gsu.cs.compliance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.gsu.cs.compliance.model.ComplianceDocument;
import edu.gsu.cs.compliance.model.Registration;
import edu.gsu.cs.compliance.model.User;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    
    List<Registration> findByEntityId(Long id);
}