package com.gbInc.contact.DTO;

import org.springframework.http.HttpStatus;


public record badResponseDTO(HttpStatus statusCode, String msg){}
