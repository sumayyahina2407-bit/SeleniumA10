package DataDrivenTesting;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchDataFromExcelFile1 {
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		//convert physical file to java obj
		FileInputStream fis = new FileInputStream("./src/test/resources/Test Data.xlsx");
		
		//fetch the workbook
		Workbook wb = WorkbookFactory.create(fis);
		
		//fetch the sheet
		Sheet sh = wb.getSheet("data");
		
		//fetch the row
		//Row r = sh.getRow(1);
		Row r = sh.getRow(1);
		
		//fetch the cell
		//Cell c = r.getCell(0);
		Cell c = r.getCell(1);
		
		//fetch the data
		//String data = c.getStringCellValue();
		double data = c.getNumericCellValue();
		System.out.println(data);
		

	}

}
