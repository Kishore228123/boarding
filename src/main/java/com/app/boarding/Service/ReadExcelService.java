package com.app.boarding.Service;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.app.boarding.Model.BoardingMembers;
import com.app.boarding.repo.ExcelRepo;

@Service
public class ReadExcelService {
	@Autowired
	 private JavaMailSender mailSender;
	@Autowired ExcelRepo excelRepo;
	    
	public List<BoardingMembers> getExcelData(MultipartFile file) throws IOException {
		List<BoardingMembers> list = new ArrayList<>();
		try(Workbook wb = WorkbookFactory.create(file.getInputStream())){
			Sheet sheet= wb.getSheetAt(0);
//			Row Header = sheet.getRow(0);
			for(int i=1;i<=sheet.getLastRowNum();i++) {
				try {
				BoardingMembers singlePersonDetail=new BoardingMembers();
				Row row = sheet.getRow(i);
				if(row ==null) continue;
				singlePersonDetail.setEmpName(row.getCell(1).getStringCellValue());
				singlePersonDetail.setDomain(row.getCell(2).getStringCellValue());
				singlePersonDetail.setDoj(row.getCell(3).getStringCellValue());
				singlePersonDetail.setAddress(row.getCell(4).getStringCellValue());
				singlePersonDetail.setPhone((long)row.getCell(5).getNumericCellValue());
				singlePersonDetail.setMailId(row.getCell(6).getStringCellValue());
				list.add(singlePersonDetail);
				excelRepo.save(singlePersonDetail);
				}catch(Exception e) {
					System.out.println(e);
				}
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
		for(BoardingMembers mails:list ) {
			String to = mails.getMailId();
			String subject = "Offer-Letter";
			String body = "Hi "+mails.getEmpName()+"\n\n Welcome to OnBoarding at FocusR";
			SimpleMailMessage msg = new SimpleMailMessage();
			msg.setTo(to);
			msg.setSubject(subject);
			msg.setText(body);
			mailSender.send(msg);		
		 }
		return list;
	}
}
