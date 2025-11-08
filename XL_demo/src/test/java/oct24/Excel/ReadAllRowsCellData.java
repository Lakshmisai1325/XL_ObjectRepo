package oct24.Excel;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadAllRowsCellData {

	public static void main(String[] args) throws Throwable {
		// write a script to print All rows cell data
		//read path of the excel file
		FileInputStream fi = new FileInputStream("D:/MydataFile.xlsx");
		//get workbook from file
		XSSFWorkbook wb = new XSSFWorkbook(fi);
		//get sheet from wb
		XSSFSheet ws = wb.getSheet("Emp");
		//count no of rows in sheet
		int rc = ws.getLastRowNum();
		System.out.println("No of rows are :"+rc);
		for(int i=1;i<=rc;i++) {
			String fname = ws.getRow(i).getCell(0).getStringCellValue();
			String mname = ws.getRow(i).getCell(1).getStringCellValue();
			String lname = ws.getRow(i).getCell(2).getStringCellValue();
			int eid = (int) ws.getRow(i).getCell(3).getNumericCellValue();
			System.out.println(fname+"  "+mname+"  "+lname+"  "+eid);
		}
		fi.close();
		wb.close();

	}

}
