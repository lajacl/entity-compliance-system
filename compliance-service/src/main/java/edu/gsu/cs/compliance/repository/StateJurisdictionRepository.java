package edu.gsu.cs.compliance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.gsu.cs.compliance.model.StateJurisdiction;

public interface StateJurisdictionRepository extends JpaRepository<StateJurisdiction, Long> {
    
}
