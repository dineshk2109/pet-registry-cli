package com.dinesh.pet_registry.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.dinesh.pet_registry.dto.DomesticPetDTO;
import com.dinesh.pet_registry.dto.PetDTO;
import com.dinesh.pet_registry.dto.WildPetDTO;
import com.dinesh.pet_registry.entity.DomesticPet;
import com.dinesh.pet_registry.entity.Pet;
import com.dinesh.pet_registry.entity.WildPet;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PetMapper {
	
	String UNSUPPORTED_PET_INSTANCE = "Unsupported pet instance: %s";

	default PetDTO petToPetDTO(Pet pet) {
		return switch (pet) {
		case DomesticPet domesticPet -> domesticPetToDomesticPetDTO(domesticPet);
		case WildPet wildPet -> wildPetToWildPetDTO(wildPet);
		default -> throw new IllegalArgumentException(String.format(UNSUPPORTED_PET_INSTANCE, pet.getClass()));
		};
	}

	@Mapping(source = "domesticPet.owner", target = "ownerDTO")
	@Mapping(target = "ownerDTO.petDTO", ignore = true)
	DomesticPetDTO domesticPetToDomesticPetDTO(DomesticPet domesticPet);

	@Mapping(source = "wildPet.owner", target = "ownerDTO")
	@Mapping(target = "ownerDTO.petDTO", ignore = true)
	WildPetDTO wildPetToWildPetDTO(WildPet wildPet);
	
}
