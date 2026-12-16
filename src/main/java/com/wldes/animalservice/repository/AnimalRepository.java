package com.wldes.animalservice.repository;

import com.wldes.animalservice.model.AnimalRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimalRepository extends JpaRepository<AnimalRecord, Integer> {
}