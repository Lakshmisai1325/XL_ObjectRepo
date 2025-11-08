package oct25;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadAndWrite {

	public static void main(String[] args) throws Throwable {
		// write a script to read all rows and cells and write a outputStream into results excel file
		//read path of the file
		FileInputStream fi = new FileInputStream("D:/MydataFile.xlsx");
		//get workbook from file
		XSSFWorkbook wb = new XSSFWorkbook(fi);
		//get sheet from wb
		XSSFSheet ws = wb.getSheet("Emp");
		//count no of rows in sheet
		int rc = ws.getLastRowNum();
		System.out.println("No of rows are ::"+rc);
		//iterating all rows 
		for(int i=1;i<=rc;i++) {
			//read all rows each cell data
			String fname = ws.getRow(i).getCell(0).getStringCellValue();
			String mname = ws.getRow(i).getCell(1).getStringCellValue();
			String lname = ws.getRow(i).getCell(2).getStringCellValue();
			int eid = (int) ws.getRow(i).getCell(3).getNumericCellValue();
			System.out.println(fname+"  "+mname+"  "+lname+"  "+eid);
			//write status into status cell
			ws.getRow(i).createCell(4).setCellValue("pass");
		}
		fi.close();
		FileOutputStream fo = new FileOutputStream("D:/Results.xlsx");
		wb.write(fo);
		fo.close();
		wb.close();

	}

}
