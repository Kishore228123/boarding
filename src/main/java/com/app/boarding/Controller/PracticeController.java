package com.app.boarding.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.boarding.Model.BoardingMembers;
import com.app.boarding.repo.ExcelRepo;

@RestController
@RequestMapping("/PracticeQuery")
public class PracticeController {
	@Autowired
	private ExcelRepo excelRepo;
//	@Autowired
//	private PasswordEncoder passEncoder;
//	
//	@GetMapping
//	public String getByPass() {
//		return passEncoder.encode("K@333");
//	}

	private static final Logger log = LoggerFactory.getLogger(PracticeController.class);
	@GetMapping("/{name}")
	@PreAuthorize("#name ==  authentication.name")
	public String getBoardingMembers(@PathVariable String name) {
		log.info("This is a method that finds emplyee record using employee name");
		return "PracticeQuery";
	}
}
