package edu.gsu.cs.compliance.dto;

import java.time.Instant;
import java.util.List;

import edu.gsu.cs.compliance.model.EntityType;
import edu.gsu.cs.compliance.model.Registration;
import lombok.Data;

@Data
public class EntityDTO {
    private Long id;
    private String name;
    private EntityType type;
    private Instant createdAt;
    private Instant lastViewed;
    private List<Registration> registrations;
}
