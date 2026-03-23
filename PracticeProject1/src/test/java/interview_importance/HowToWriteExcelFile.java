package interview_importance;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class HowToWriteExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	     FileInputStream fis = new FileInputStream("./src/test/resources/TestSc.xlsx");
	     Workbook wb = WorkbookFactory.create(fis);
	     Sheet sh = wb.getSheet("Sheet1");
	     Row row = sh.getRow(1);
	        if (row == null) {
	            row = sh.createRow(1);
	        }
         Cell cell = row.createCell(4, CellType.STRING);
	     cell.setCellValue("Time");
	     
	     FileOutputStream fos = new FileOutputStream("./src/test/resources/TestSc.xlsx");
	     wb.write(fos);
	     wb.close();

	}

}
