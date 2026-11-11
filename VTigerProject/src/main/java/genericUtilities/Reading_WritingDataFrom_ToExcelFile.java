package genericUtilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Reading_WritingDataFrom_ToExcelFile {
	public Workbook wb;
	Sheet sh;
	FileInputStream fis;
	
	public Sheet makeExcelSheetInReadMood(String sheetName) throws Exception {
		fis=new FileInputStream("./src/test/resources/"+sheetName+".xlsx");
		wb=WorkbookFactory.create(fis);
		sh=wb.getSheet(sheetName);
		return sh;
	}
	
	public String readingDataFromExcelFile(int row,int cell) throws EncryptedDocumentException, IOException {
		return sh.getRow(row).getCell(cell).getStringCellValue();
		
		
	}
	
	public int getTotalNumberOfRows(String sheetName) throws Exception {
		fis=new FileInputStream("./src/test/resources/"+sheetName+".xlsx");
		wb=WorkbookFactory.create(fis);
		sh=wb.getSheet(sheetName);
		return sh.getPhysicalNumberOfRows();
	}
	
	public int getTotalNumberOfColumns(String sheetName) throws Exception {
		fis=new FileInputStream("./src/test/resources/"+sheetName+".xlsx");
		wb=WorkbookFactory.create(fis);
		sh=wb.getSheet(sheetName);
		return sh.getRow(0).getPhysicalNumberOfCells();
	}
	
	public void writeDataInSheet(String filePath,String sheet, String data,int row,int cell) throws Exception {
		fis=new FileInputStream("./src/test/resources/"+filePath+".xlsx");
		wb=WorkbookFactory.create(fis);
		
		wb.getSheet(sheet).getRow(row).createCell(cell).setCellValue(data);
		FileOutputStream fos=new FileOutputStream("./src/test/resources/"+filePath+".xlsx");
		wb.write(fos);
		wb.close();
	}
	
	public void createSheet(String filePath,String sheetName) throws Exception {
		fis = new FileInputStream("./src/test/resources/"+filePath+".xlsx");
		wb = WorkbookFactory.create(fis);
		
		wb.createSheet("sheetName");
		FileOutputStream fos = new FileOutputStream("./src/test/resources/"+filePath+".xlsx");
		wb.write(fos);
		wb.close();
	}
}
