package com.gbInc.contact.persistence.repository;

import com.gbInc.contact.DTO.contactFormDataDTO;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository
public class contactRepository implements IcontactRepository {

	// private final Path TXT_PATH = Paths.get("contacts.txt");
	@Value("${user.txt.data}")
	private String TXT_PATH;
	
	private final String TXT_NAME = "contacto.txt";

	public void save(contactFormDataDTO contactDTO) {

		try {
			this.createFolder();
			
			String textLine = String.format("%s | %s | %s | %s | \n", contactDTO.getName(), contactDTO.getEmail(),
					contactDTO.getMessage(), LocalDate.now());
			Files.write(Paths.get(TXT_PATH +File.separator+ TXT_NAME), textLine.getBytes(StandardCharsets.UTF_8),
					StandardOpenOption.CREATE, StandardOpenOption.APPEND);
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void createFolder() throws Exception{
		new File(this.TXT_PATH).mkdir();
	}

}
