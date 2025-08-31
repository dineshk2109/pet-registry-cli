package com.dinesh.pet_registry.service;

import com.dinesh.pet_registry.dto.PetDTO;
import com.dinesh.pet_registry.exception.PetNotFoundException;

public interface PetService {
	
	PetDTO findPet(int petId) throws PetNotFoundException;
	
	Double findAverageAgeOfPet();
}	
