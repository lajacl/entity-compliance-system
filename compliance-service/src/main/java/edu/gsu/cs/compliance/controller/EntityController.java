package edu.gsu.cs.compliance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.gsu.cs.compliance.dto.EntityCreateDTO;
import edu.gsu.cs.compliance.dto.EntityDTO;
import edu.gsu.cs.compliance.model.EntityType;
import edu.gsu.cs.compliance.model.Registration;
import edu.gsu.cs.compliance.service.EntityService;

@RestController
@RequestMapping("/api/entities")
@CrossOrigin(origins="*")
public class EntityController {

    @Autowired
    private EntityService entityService;

    @GetMapping
    public ResponseEntity<List<EntityDTO>> list() {
        return ResponseEntity.ok(entityService.getAllEntities());
    }

    @PostMapping
    public ResponseEntity<EntityCreateDTO> create(@RequestBody EntityCreateDTO entityDto) {
        return ResponseEntity.ok(entityService.createEntity(entityDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(entityService.getEntity(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        entityService.deleteEntity(id);
        return ResponseEntity.noContent().build();
    }

/*     @GetMapping("/{id}/registrations")
    public ResponseEntity<?> getReg(@PathVariable Long id) {        
        return ResponseEntity.ok(entityService.getRegistrations(id));
    }

    @PostMapping("/{id}/registrations")
    public ResponseEntity<?> createReg(@PathVariable Long id, @RequestBody List<Registration> registrations) {
        entityService.createRegistrations(id, registrations);
        return ResponseEntity.noContent().build();
    } */
}

