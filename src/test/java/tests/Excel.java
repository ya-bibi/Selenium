package tests;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fis=new FileInputStream("Path");
		
		Workbook wb=new XSSFWorkbook(fis);
		
		Sheet sheet=wb.getSheetAt(0);
		wb.getSheet("sheetname")	;
		for(int i=0;i<=sheet.getLastRowNum();i++)
		{
			Row row=sheet.getRow(i);
			
			String username=row.getCell(0).getStringCellValue();
			String password=row.getCell(1).getStringCellValue();
			
			System.out.println("Username"+username+" | Password:"+password);
		
		}
		wb.close();
		fis.close();

	}

}