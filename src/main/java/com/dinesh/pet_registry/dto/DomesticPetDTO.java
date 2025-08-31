package com.dinesh.pet_registry.dto;

import java.time.LocalDate;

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
public class DomesticPetDTO extends PetDTO {
	
	private LocalDate birthDate;

	@Builder
	public DomesticPetDTO(int id, String name, Gender gender, PetType type, OwnerDTO ownerDTO, LocalDate birthDate) {
		super(id, name, gender, type, ownerDTO);
		this.birthDate = birthDate;
	}
	
}
