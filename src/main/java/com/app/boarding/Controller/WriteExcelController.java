package com.app.boarding.Controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.boarding.Model.FileSheetModel;
import com.app.boarding.Service.WriteExcelService;

@RestController
public class WriteExcelController {
	@Autowired WriteExcelService excelService;
	@PostMapping("/postExcelfromDb")
	public String writeExcelController(@RequestBody FileSheetModel filepathAndsheetname ) throws IOException {
		return excelService.writeExcel(filepathAndsheetname);
	}
}