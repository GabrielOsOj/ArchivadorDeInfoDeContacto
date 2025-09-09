package com.gbInc.contact.persistence.repository;

import com.gbInc.contact.DTO.contactFormDataDTO;
import org.springframework.stereotype.Repository;


public interface IcontactRepository {

	public void save(contactFormDataDTO contactDTO);
	
}
