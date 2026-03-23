package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	public String togetDataFromExcelFile(String sheetname, int Rownum, int cellNum) throws EncryptedDocumentException, IOException  {
		FileInputStream fis = new FileInputStream("./src/test/resources/TestSc.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		String value = sh.getRow(Rownum).getCell(cellNum).getStringCellValue();
		wb.close(); 
		return value;
	}

public int togetLastRownum(String sheetname) throws EncryptedDocumentException, IOException {    
	  FileInputStream fis = new FileInputStream("./src/test/resources/TestSc.xlsx");
	  Workbook wb = WorkbookFactory.create(fis);
	  int rowNum = wb.getSheet(sheetname).getLastRowNum();
	  wb.close();
	  return rowNum;
	  }
	    
}
