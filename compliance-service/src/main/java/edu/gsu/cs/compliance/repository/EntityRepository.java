package edu.gsu.cs.compliance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.gsu.cs.compliance.model.RegisteredEntity;

public interface EntityRepository extends JpaRepository<RegisteredEntity, Long> {

    List<RegisteredEntity> findTop5ByOrderByLastViewedDesc();

}