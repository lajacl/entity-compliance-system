package edu.gsu.cs.compliance.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name="compliance_document")
@Data
@NoArgsConstructor
public class ComplianceDocument {
    public ComplianceDocument(String type, String savedPath, Registration registration) {
        this.type = type;
        this.filePath = savedPath;
        this.registration = registration;
    }
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    @JoinColumn(name="registration_id")
    private Registration registration;

    private String type;
    private Instant uploadDate = Instant.now();
    private String filePath;
}
