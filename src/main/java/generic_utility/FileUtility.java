package generic_utility;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class FileUtility {

	
	public String getDataFromPropertiesFile(String key) throws IOException {
		// Get the java representation object of the physical file
		FileInputStream fis = new FileInputStream("C:\\Users\\sachi\\Desktop\\Appium\\AppiumTestFramework\\config\\config.properties");

		// Fetch keys by loading the properties file
		Properties pObj = new Properties();
		pObj.load(fis);

		// Get values by using getProperty method
		String value = pObj.getProperty(key);
		fis.close(); // Close stream to avoid resource leak
		return value;
	}

	
	public String getDataFromExcelFile(String sheetName, int rowNum, int cellNum)
			throws EncryptedDocumentException, IOException {
		FileInputStream fis2 = new FileInputStream("");
		Workbook wb = WorkbookFactory.create(fis2);
		String value = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
		wb.close();		// Close workbook to prevent memory leaks
		return value;
	}
}