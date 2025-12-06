package edu.gsu.cs.compliance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.gsu.cs.compliance.model.InviteToken;

import java.util.Optional;

public interface InviteTokenRepository extends JpaRepository<InviteToken, String> {
    Optional<InviteToken> findByTokenAndUsedFalse(String token);
}
