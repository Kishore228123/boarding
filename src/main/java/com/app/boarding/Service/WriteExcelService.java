package com.app.boarding.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.boarding.Model.BoardingMembers;
import com.app.boarding.Model.FileSheetModel;
import com.app.boarding.repo.ExcelRepo;

@Service
public class WriteExcelService {
	@Autowired ExcelRepo excelRepo;
	public String writeExcel(FileSheetModel filepathAndsheetname) throws IOException {
		//Db Array
		List<BoardingMembers> DbMemebers = new ArrayList<BoardingMembers>(excelRepo.findAll());
		int numberOfMembers = DbMemebers.size();
		Workbook workbook=null;
		String filePath = filepathAndsheetname.getFilepath();
		String sheetName=filepathAndsheetname.getSheet();
		File file= new File(filePath);
		try {
			//workbook initialization or creation
			if(file.exists()) {
				try (FileInputStream fis = new FileInputStream(file)) {
	                workbook = WorkbookFactory.create(fis);
	            }catch(Exception e) {
	            	System.out.println(e);
	            }
			}else {
				workbook = new XSSFWorkbook();
			}
		
		//Sheet Name fixing
		String finalSheetName = sheetName;
		if(workbook.getSheet(finalSheetName) !=null) {
			finalSheetName = sheetName + "_"+ UUID.randomUUID().toString().substring(0, 5);
		}
		
		Sheet sheet = workbook.createSheet(finalSheetName);
		Row headerRow = sheet.createRow(0);
		String[] columns = {"Board ID","Employee Name", "Domain", "DOJ", "Address", "Phone", "Mail ID"};
		int lenOfColumns = columns.length;
		for(int i=0;i<lenOfColumns;i++) {
			Cell cell = headerRow.createCell(i);
			cell.setCellValue(columns[i]);
		}
		
		//Data to set cell value in excel
		for (int i = 0; i < numberOfMembers; i++) {
            Row row = sheet.createRow(i + 2);
            BoardingMembers m = DbMemebers.get(i);
            row.createCell(0).setCellValue(m.getBoardingId() != null ? m.getBoardingId() : 0);
            row.createCell(1).setCellValue(m.getEmpName());
            row.createCell(2).setCellValue(m.getDomain());
            row.createCell(3).setCellValue(m.getDoj());
            row.createCell(4).setCellValue(m.getAddress());
            row.createCell(5).setCellValue(m.getPhone());
            row.createCell(6).setCellValue(m.getMailId());
        }
		}catch(Exception e) {
			System.out.println(e);	
		}
		//write the data to Excel
		try(FileOutputStream fos = new FileOutputStream(file)){
			workbook.write(fos);
		}catch(Exception e) {
			System.out.println(e);
		}finally {
		workbook.close();
		}
		return "Successfully Written to Excel from Db";
	}
}