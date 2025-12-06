package edu.gsu.cs.compliance.service;

import edu.gsu.cs.compliance.model.ComplianceDocument;
import org.springframework.web.multipart.MultipartFile;

public interface DocumentService {
    public ComplianceDocument uploadDocument(Long registrationId, String type, MultipartFile file) throws Exception;

    public void deleteDoc(Long id);
}