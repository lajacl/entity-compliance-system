package edu.gsu.cs.compliance.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import edu.gsu.cs.compliance.model.ComplianceDocument;
import edu.gsu.cs.compliance.repository.StateJurisdictionRepository;
import edu.gsu.cs.compliance.service.EmailService;
import edu.gsu.cs.compliance.service.EntityService;
import edu.gsu.cs.compliance.service.impl.DocumentServiceImpl;

import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api")
@CrossOrigin(origins="*")
public class ComplianceController {
    @Autowired
    DocumentServiceImpl documentService;

    @Autowired
    EntityService entityService;

    @Autowired
    DocumentServiceImpl docService;

    @Autowired
    StateJurisdictionRepository stateRepo;

    @Autowired
    EmailService emailService;

    @GetMapping("dashboard/summary")
    public Map<String, Object> dashboard() {
        return entityService.getSummary();
    }


    @PostMapping("/{id}/documents")
    public ResponseEntity<ComplianceDocument> upload(
            @PathVariable Long id,
            @RequestParam("type") String type,
            @RequestParam("file") MultipartFile file) {
        try {
            ComplianceDocument doc = documentService.uploadDocument(id, type, file);
            return ResponseEntity.ok(doc);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().build();
        }
    }
    

    @DeleteMapping("documents/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        docService.deleteDoc(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/states")
    public ResponseEntity<?> getStates() {
        return ResponseEntity.ok(stateRepo.findAll());
    }
}

