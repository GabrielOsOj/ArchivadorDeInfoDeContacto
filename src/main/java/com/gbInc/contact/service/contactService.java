package com.gbInc.contact.service;

import com.gbInc.contact.DTO.contactFormDataDTO;
import com.gbInc.contact.persistence.repository.IcontactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class contactService implements IcontactService {

	@Autowired
	IcontactRepository contactRepo;
	
	public void save(contactFormDataDTO data){
		contactRepo.save(data);
	}
	
}
