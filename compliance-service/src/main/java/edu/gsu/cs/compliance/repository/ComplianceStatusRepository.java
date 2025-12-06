package edu.gsu.cs.compliance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.gsu.cs.compliance.model.ComplianceStatus;

public interface ComplianceStatusRepository extends JpaRepository<ComplianceStatus, Long> {

}
