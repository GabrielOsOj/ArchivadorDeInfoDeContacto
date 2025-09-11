package com.gbInc.contact.DTO;

import org.springframework.http.HttpStatus;


public record responseDTO(HttpStatus status, String message){}
