package com.dinesh.pet_registry.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.dinesh.pet_registry.entity.Pet;

@Repository
public interface PetRepository extends JpaRepository<Pet,Integer>{
	
	@Query("SELECT AVG(YEAR(CURRENT_DATE()) - YEAR(p.birthDate)) FROM Pet p")
	Optional<Double> findAverageAgeOfPet();
	
}
