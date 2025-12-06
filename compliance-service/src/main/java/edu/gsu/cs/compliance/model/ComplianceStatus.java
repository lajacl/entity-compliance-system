package edu.gsu.cs.compliance.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "compliance_status")
@Data
public class ComplianceStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean compliant;
    private LocalDate lastChecked;

    @OneToOne
    @JoinColumn(name = "entity_id")
    private RegisteredEntity entity;
}
