package edu.gsu.cs.compliance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.gsu.cs.compliance.model.ComplianceDocument;

public interface DocumentRepository extends JpaRepository<ComplianceDocument, Long> {

}