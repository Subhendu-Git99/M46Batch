package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingDataFromMultipleRows 
{
	public static void main(String[] args) throws IOException {
		FileInputStream fis= new FileInputStream("./src\\test\\resources\\M46.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh= wb.getSheet("Sheet1");
		int rowcount = sh.getLastRowNum();
//		System.out.println(rowcount);
		for(int i=1; i<=rowcount;i++) {
		String value= sh.getRow(i).getCell(0).getStringCellValue();
		System.out.println(value);
	}
	}
}