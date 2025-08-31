package com.dinesh.pet_registry.service.impl;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.dinesh.pet_registry.dto.PetDTO;
import com.dinesh.pet_registry.exception.PetNotFoundException;
import com.dinesh.pet_registry.repository.PetRepository;
import com.dinesh.pet_registry.service.PetService;
import com.dinesh.pet_registry.util.PetMapper;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class PetServiceImpl implements PetService {
	private final PetRepository petRepository;
	private final PetMapper petmapper;
	@Value("${pet.not.found}")
	private String petNotFound;
	
	@Override
	public PetDTO findPet(int petId) throws PetNotFoundException {
		return petRepository.findById(petId)
				.map(petmapper::petToPetDTO)
				.orElseThrow(() -> new PetNotFoundException(String.format(petNotFound,petId)));
	}

	@Override
	public Double findAverageAgeOfPet() {
		return petRepository.findAverageAgeOfPet()
				.orElse(0.0);
	}

}
