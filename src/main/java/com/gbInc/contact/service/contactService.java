package com.gbInc.contact.service;

import com.gbInc.contact.DTO.contactFormDataDTO;
import com.gbInc.contact.exceptions.ContactDataException;
import com.gbInc.contact.exceptions.ExceptionMessages;
import com.gbInc.contact.persistence.repository.IcontactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class contactService implements IcontactService {

	@Autowired
	IcontactRepository contactRepo;

	public void save(contactFormDataDTO data) {
		this.JSONverifiquer(data);
		contactRepo.save(data);
	}

	private void JSONverifiquer(contactFormDataDTO json) {
		
		if (json.getName()==null|| json.getName().isBlank()) {
			throw new ContactDataException(ExceptionMessages.INVALID_NAME_MSG, HttpStatus.BAD_REQUEST);
		}
		
		if (json.getEmail()==null|| json.getEmail().isBlank()) {
			throw new ContactDataException(ExceptionMessages.INVALID_EMAIL_MSG, HttpStatus.BAD_REQUEST);
		}
		
		if (json.getMessage()==null|| json.getMessage().isBlank()) {
			throw new ContactDataException(ExceptionMessages.INVALID_MESSAGE_CONTENT_MSG, HttpStatus.BAD_REQUEST);
		}
		
		if(!json.getEmail().contains("@")){
			throw new ContactDataException(ExceptionMessages.INVALID_EMAIL_FORMAT_MSG, HttpStatus.BAD_REQUEST);
		}	
		
		if(json.getName().length()>50){
			throw new ContactDataException(ExceptionMessages.TOO_LARGE_NAME_MSG,HttpStatus.BAD_REQUEST);
		}
		
		if(json.getMessage().length()>200){
			throw new ContactDataException(ExceptionMessages.TOO_LARGE_MESSAGE_MSG,HttpStatus.BAD_REQUEST);
		}
	}

}
