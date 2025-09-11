package com.gbInc.contact.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ContactDataException extends RuntimeException{
	
	private HttpStatus code;
	
	public ContactDataException(String message,HttpStatus code) {
		super(message);
		this.code = code;
	}
	
	

}
