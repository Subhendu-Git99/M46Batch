package dataDrivenTesting;


	import java.io.FileInputStream;
	import java.io.FileOutputStream;
	import java.io.IOException;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	
	public class WritingDataBackToExcel2 {
		public static void main(String[] args) throws EncryptedDocumentException, IOException {
			
			FileInputStream fis=new FileInputStream("./src/test/resources/M46.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sh = wb.createSheet("Sheet6");
			Row r = sh.createRow(0);
			Cell c = r.createCell(3);
			c.setCellValue("Subhendu");
			FileOutputStream fos=new FileOutputStream("./src/test/resources/M46.xlsx");
			wb.write(fos);
			wb.close();

		}

	}


