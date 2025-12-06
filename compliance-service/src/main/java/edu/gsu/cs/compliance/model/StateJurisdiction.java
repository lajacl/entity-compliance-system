package edu.gsu.cs.compliance.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "state_jurisdiction")
@Data
public class StateJurisdiction {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    
    private String state;

    private String abbreviation;
}
