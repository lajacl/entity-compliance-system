package edu.gsu.cs.compliance.service.impl;

import lombok.RequiredArgsConstructor;
import edu.gsu.cs.compliance.model.ComplianceDocument;
import edu.gsu.cs.compliance.model.Registration;
import edu.gsu.cs.compliance.repository.DocumentRepository;
import edu.gsu.cs.compliance.repository.RegistrationRepository;
import edu.gsu.cs.compliance.service.DocumentService;
import edu.gsu.cs.compliance.service.FileStorageService;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;
    private final RegistrationRepository registrationRepository;
    private final FileStorageService fileStorageService;

    public ComplianceDocument uploadDocument(Long registrationId, String type, MultipartFile file) throws Exception {
        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new IllegalArgumentException("Registration not found"));

        String savedPath = fileStorageService.saveFile(file);

        ComplianceDocument doc = new ComplianceDocument(type, savedPath, registration);

        registration.getDocuments().add(doc);
        registrationRepository.save(registration);

        return documentRepository.save(doc);
    }

    @Override
    public void deleteDoc(Long id) {
        documentRepository.deleteById(id);
    }
}