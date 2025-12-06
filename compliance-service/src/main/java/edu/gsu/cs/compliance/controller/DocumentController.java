package edu.gsu.cs.compliance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.gsu.cs.compliance.dto.DocumentDTO;
import edu.gsu.cs.compliance.model.ComplianceDocument;
import edu.gsu.cs.compliance.model.Registration;
import edu.gsu.cs.compliance.repository.DocumentRepository;
import edu.gsu.cs.compliance.repository.EntityRepository;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "*")
public class DocumentController {

    @Autowired
    private DocumentRepository docRepo;
    @Autowired
    private EntityRepository entityRepo;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody DocumentDTO dto, Registration registration) {
        // var ent = entityRepo.findById(dto.getEntityId()).orElseThrow();
        ComplianceDocument doc = new ComplianceDocument();
        doc.setType(dto.getDocumentType());
        doc.setFilePath(dto.getFileUrl());
        doc.setRegistration(registration);
        docRepo.save(doc);
        dto.setId(doc.getId());
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComplianceDocument> get(@PathVariable Long id) {
        return ResponseEntity.ok(docRepo.findById(id).orElseThrow());
    }
}
