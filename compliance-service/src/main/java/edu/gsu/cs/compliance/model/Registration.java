package edu.gsu.cs.compliance.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "registration")
@Data
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "entity_id")
    @JsonBackReference
    private RegisteredEntity entity;

    @ManyToOne(optional = false)
    @JoinColumn(name = "state_id")
    private StateJurisdiction state;

    private String stateControlNumber;
    // private String principalOfficeAddress;
    // private String registeredAgent;
    // private String agentAddress;
    // @Column(columnDefinition="TEXT")
    // private String businessPurpose;
    // private String filerName;
    // private String filerEmail;
    private LocalDate filingDate;
    private String status;
    private LocalDate expiryDate;

    @OneToMany(mappedBy = "registration", cascade = CascadeType.ALL, orphanRemoval = true)    
    @JsonIgnoreProperties({"registration"})
    private List<ComplianceDocument> documents;
}