package com.gbInc.contact.controller;

import com.gbInc.contact.DTO.badResponseDTO;
import com.gbInc.contact.exceptions.ContactDataException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class controllerAdvice {

	@ExceptionHandler(value=ContactDataException.class)
	public ResponseEntity<badResponseDTO> contactDataErrorHandler(ContactDataException e){
		return new ResponseEntity<>(new badResponseDTO(e.getCode(), e.getMessage()),e.getCode());
	}
	
}
