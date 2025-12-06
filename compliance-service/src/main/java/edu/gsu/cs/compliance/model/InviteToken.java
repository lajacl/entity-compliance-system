package edu.gsu.cs.compliance.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.Instant;

@Entity
@Table(name="invite_token")
@Data
public class InviteToken {
    @Id
    private String token; // UUID

    private String email;
    private String firstName;
    private String lastName;

    @Enumerated(EnumType.STRING)
    private Role role;

    private Instant createdAt = Instant.now();
    private Instant expiresAt;
    private boolean used = false;
}
