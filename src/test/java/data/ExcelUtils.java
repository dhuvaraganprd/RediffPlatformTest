package data;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	FileInputStream fis;
	FileOutputStream fos;
	XSSFWorkbook wb;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	
	public int getLastRowNo(String filename) throws Exception {
		fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/"+filename);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheetAt(0);
		int rowCount=sheet.getLastRowNum();
		return rowCount;
	}
	
	public int getLastCellNo(String filename) throws Exception {
		fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/"+filename);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheetAt(0);
		int cellCount=sheet.getRow(0).getLastCellNum();
		return cellCount;
	}
	
	public String getCellData(String filename,int r,int c) throws Exception {
		fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/"+filename);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheetAt(0);
		row=sheet.getRow(r);
		cell=row.getCell(c);
		String data;
		try {
			data=cell.toString();
		}catch(Exception e) {
			System.out.println("No value is present in the cell so zero is set as default value");
			data="0";
			e.printStackTrace();
		}
		return data;
	}
}
