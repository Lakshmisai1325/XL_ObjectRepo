package oct24.Excel;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Celldata {

	public static void main(String[] args) throws Throwable {
		// write a script to get 9 row all cell data
		//read path of excel file
		FileInputStream fi = new FileInputStream("D:/MydataFile.xlsx");
		//get workbook from file
		XSSFWorkbook wb = new XSSFWorkbook(fi);
		//get sheet from workbook
		XSSFSheet ws = wb.getSheet("Emp");
		//count no of rows in sheet
		int rc = ws.getLastRowNum();
		System.out.println("No of rows are :"+rc);
		//get 9 row from sheet
		XSSFRow row = ws.getRow(9);
		//get each cell from row
		XSSFCell c1 = row.getCell(0);
		XSSFCell c2 = row.getCell(1);
		XSSFCell c3 = row.getCell(2);
		XSSFCell c4 = row.getCell(3);
		String fname = c1.getStringCellValue();
		String mname = c2.getStringCellValue();
		String lname = c3.getStringCellValue();
		int eid = (int) c4.getNumericCellValue();
		System.out.println(fname+ " "+mname+"  "+lname +"  "+eid);
		fi.close();
		wb.close();
	}

}
