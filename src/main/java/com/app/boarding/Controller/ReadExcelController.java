package com.app.boarding.Controller;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.app.boarding.Model.BoardingMembers;
import com.app.boarding.Service.ReadExcelService;


@RestController
public class ReadExcelController {
	
	@Autowired
	ReadExcelService excelReaderService ;
	@GetMapping("/CheckJwt")
	public String println() {
		return "JwtCheckingOnAllEndPointss";
	}
	
	@PostMapping("/postExcelToDb")
	public List<BoardingMembers> getExcelData(@RequestParam("file") MultipartFile file) {
		List<BoardingMembers> data =new ArrayList<>();
		
		try {
			 return excelReaderService.getExcelData(file);
		}catch(Exception e) {
			System.out.println(e);
		}
		
		return data;
	}
	
}
