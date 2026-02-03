package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDateTime;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToFetchdataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis= new FileInputStream ("./TestData/TestScriptData.xlsx");
		
		Workbook wb= WorkbookFactory.create(fis);
		
		String Url = wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		
		System.out.println(Url);
		
		double Price = wb.getSheet("Sheet1").getRow(1).getCell(3).getNumericCellValue();
		
		System.out.println(Price);
		
		boolean Status = wb.getSheet("Sheet1").getRow(1).getCell(4).getBooleanCellValue();
		
		System.out.println(Status);
		
		LocalDateTime Date = wb.getSheet("Sheet1").getRow(1).getCell(5).getLocalDateTimeCellValue();
		
		System.out.println(Date);
		
		
		

	}

}
