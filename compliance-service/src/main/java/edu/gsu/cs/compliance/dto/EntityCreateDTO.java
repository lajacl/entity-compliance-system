package edu.gsu.cs.compliance.dto;
import edu.gsu.cs.compliance.model.EntityType;
import lombok.Data;

@Data
public class EntityCreateDTO {
    private String name;
    private EntityType type;
}
