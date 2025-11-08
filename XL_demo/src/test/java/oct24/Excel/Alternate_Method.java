package oct24.Excel;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Alternate_Method {

	public static void main(String[] args) throws Throwable {
		// write a script to print all rows and cells data
		//read path of the excel file
		FileInputStream fi = new FileInputStream("D:/MydataFile.xlsx");
		//get workbook from file
		XSSFWorkbook wb = new XSSFWorkbook(fi);
		//get sheet from wb
		XSSFSheet ws = wb.getSheet("Emp");
		//count no of rows in sheet
		int rc = ws.getLastRowNum();
		System.out.println("No of rows are :"+rc);
		//get 5th row first cell data
		String fname = ws.getRow(5).getCell(0).getStringCellValue();
		//get 8th row second cell data
		String mname = ws.getRow(8).getCell(1).getStringCellValue();
		//get 2nd row Third cell data
		String lname = ws.getRow(2).getCell(2).getStringCellValue();
		//get 10th row fourth cell data
		int eid = (int)ws.getRow(10).getCell(3).getNumericCellValue();
		System.out.println(fname+"  "+mname+"  "+lname+"  "+eid);
		fi.close();
		wb.close();
	}

}
