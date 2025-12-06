package edu.gsu.cs.compliance.service;

import java.util.List;
import java.util.Map;

import edu.gsu.cs.compliance.dto.EntityCreateDTO;
import edu.gsu.cs.compliance.dto.EntityDTO;
import edu.gsu.cs.compliance.model.Registration;

public interface EntityService {
    EntityCreateDTO createEntity(EntityCreateDTO dto);

    EntityDTO getEntity(Long id);

    List<EntityDTO> getAllEntities();

    void deleteEntity(Long id);
/* 
    List<Registration> getRegistrations(Long id);

    void createRegistrations(Long id); */

    Map<String, Object> getSummary();
}
