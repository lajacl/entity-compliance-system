package edu.gsu.cs.compliance.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.Instant;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "entity")
@Data
public class RegisteredEntity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true, nullable=false)
    private String name;

    @Enumerated(EnumType.STRING)
    @JsonManagedReference
    private EntityType type;

    private Instant createdAt = Instant.now();

    private Instant lastViewed;

    @OneToMany(mappedBy="entity", cascade=CascadeType.ALL, orphanRemoval=true)
    @JsonIgnoreProperties({"entity"})
    private List<Registration> registrations;
}
