package com.gbInc.contact.controller;

import com.gbInc.contact.DTO.contactFormDataDTO;
import com.gbInc.contact.service.IcontactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/")
public class emailController {

	@Autowired
	IcontactService contactSV;
	
	@PostMapping("")
	public void saveContactData(@RequestBody contactFormDataDTO data){
		this.contactSV.save(data);
	}
	
}
