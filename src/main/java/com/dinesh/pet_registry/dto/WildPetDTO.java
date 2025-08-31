package com.dinesh.pet_registry.dto;


import com.dinesh.pet_registry.enums.Gender;
import com.dinesh.pet_registry.enums.PetType;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class WildPetDTO extends PetDTO {
	
	private String birthPlace;
	
	@Builder
	public WildPetDTO(int id, String name, Gender gender, PetType type, OwnerDTO ownerDTO, String birthPlace) {
		super(id, name, gender, type, ownerDTO);
		this.birthPlace = birthPlace;
	}
	
}
