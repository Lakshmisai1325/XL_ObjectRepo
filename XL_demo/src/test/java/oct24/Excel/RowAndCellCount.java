package oct24.Excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class RowAndCellCount {

	public static void main(String[] args) throws Throwable {
		// write a script No of rows and No of cells in excel
		//Read path of the excel file
		FileInputStream fi = new FileInputStream("D:/MydataFile.xlsx");
		//get workbook from file
		XSSFWorkbook wb = new XSSFWorkbook(fi);
		//get Sheet from wb
		XSSFSheet st = wb.getSheet("Emp");
		//get first row from sheet
		XSSFRow row = st.getRow(0);
		//count no of rows
		int rc = st.getLastRowNum();
		//count no of cells
		int cc = row.getLastCellNum();
		System.out.println("No of rows are : "+rc);
		System.out.println("No of cells are :"+cc);
		fi.close();
		wb.close();
		
	}

}
