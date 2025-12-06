package edu.gsu.cs.compliance.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.gsu.cs.compliance.dto.EntityCreateDTO;
import edu.gsu.cs.compliance.dto.EntityDTO;
import edu.gsu.cs.compliance.model.RegisteredEntity;
import edu.gsu.cs.compliance.model.Registration;
import edu.gsu.cs.compliance.repository.EntityRepository;
import edu.gsu.cs.compliance.repository.RegistrationRepository;
import edu.gsu.cs.compliance.service.EntityService;

@Service
public class EntityServiceImpl implements EntityService {

    @Autowired
    private EntityRepository entityRepository;

    @Autowired
    private RegistrationRepository regRepository;

    @Override
    public EntityCreateDTO createEntity(EntityCreateDTO dto) {
        RegisteredEntity entity = new RegisteredEntity();
        entity.setName(dto.getName());
        entity.setType(dto.getType());
        entityRepository.save(entity);
        return dto;
    }

    @Override
    public EntityDTO getEntity(Long id) {
        RegisteredEntity e = entityRepository.findById(id).orElseThrow();
        EntityDTO dto = new EntityDTO();
        dto.setId(e.getId());
        dto.setName(e.getName());
        dto.setType(e.getType());
        dto.setCreatedAt(e.getCreatedAt());
        dto.setLastViewed(e.getLastViewed());
        dto.setRegistrations(e.getRegistrations());
        return dto;
    }

    @Override
    public List<EntityDTO> getAllEntities() {
        return entityRepository.findAll().stream().map(e -> {
            EntityDTO d = new EntityDTO();
            d.setId(e.getId());
            d.setName(e.getName());
            d.setType(e.getType());
            d.setCreatedAt(e.getCreatedAt());
            d.setLastViewed(e.getLastViewed());
            d.setRegistrations(e.getRegistrations());
            return d;
        }).collect(Collectors.toList());
    }

    @Override
    public void deleteEntity(Long id) {
        entityRepository.deleteById(id);
    }

    @Override
    public Map<String, Object> getSummary() {
        Map<String, Object> response = new HashMap<>();
        long count = entityRepository.count();
        List<RegisteredEntity> recent = entityRepository.findTop5ByOrderByLastViewedDesc();
        
        response.put("totalEntities", count);
        response.put("recent", recent);

        return response;
    }

/*     @Override
    public List<Registration> getRegistrations(Long id) {
        return regRepository.findByEntityId(id);
    }

    @Override
    public void createRegistrations(Long id, List<Registration>) {
        regRepository.saveAll(null)
    } */
}
