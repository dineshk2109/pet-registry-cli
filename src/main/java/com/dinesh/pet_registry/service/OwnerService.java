package com.dinesh.pet_registry.service;

import java.util.List;
import com.dinesh.pet_registry.dto.OwnerDTO;
import com.dinesh.pet_registry.exception.OwnerNotFoundException;

public interface OwnerService {
	
	void saveOwner(OwnerDTO ownerDTO);
	
	OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException;
	
	void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException;
	
	void deleteOwner(int ownerId) throws OwnerNotFoundException;
	
	List<OwnerDTO> findAllOwners(); 
	
	List<Object[]> findIdAndFirstNameAndLastNameAndPetNameOfPaginatedOwners(int pageNumber, int numberOfRecordsPerPage);

}
