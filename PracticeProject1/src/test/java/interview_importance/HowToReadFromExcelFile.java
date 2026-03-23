package interview_importance;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class HowToReadFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/TestSc.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh1 = wb.getSheet("Campaign");
		String campaignName = sh1.getRow(1).getCell(0).getStringCellValue();
		String targetSize = sh1.getRow(1).getCell(1).getStringCellValue();
		System.out.println(campaignName);
		System.out.println(targetSize);
		Sheet sh2 = wb.getSheet("Product");
		String productName =sh2.getRow(1).getCell(0).getStringCellValue();
		String price = sh2.getRow(1).getCell(1).getStringCellValue();
		System.out.println(productName);
		System.out.println(price );
		
		 }
}
