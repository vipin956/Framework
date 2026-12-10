package generic_Utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class File_utility {
	
	
	public static String getproperty(String key) {
		FileInputStream fis = null;
		try {
			fis = new FileInputStream("./src/main/resources/Commondata.properties");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Properties property = new Properties();
		try {
			property.load(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
		return property.getProperty(key);
}
	
	public static String[][] getMultirowExcel(String sheetname){
		
		FileInputStream fis = null;
		Workbook book = null;
		try {
			fis = new FileInputStream(File_utility.getproperty("excelPath"));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			book = WorkbookFactory.create(fis);
		} catch (EncryptedDocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int rowNum = getnumberofrows(sheetname);
		int cellNum = getnumberofcells(sheetname);
		
		String[][]data = new String[rowNum-1][cellNum];
		for (int i = 1; i < rowNum; i++) {

		    for (int j = 0; j < cellNum; j++) {

		        if (book.getSheet(sheetname).getRow(i).getCell(j) != null) {

		            data[i - 1][j] = book.getSheet(sheetname)
		                                  .getRow(i)
		                                  .getCell(j)
		                                  .toString();

		        } else {

		            data[i - 1][j] = "";
		        }
		    }
		}
		return data;	
	}
	
	public static int getnumberofrows(String sheetname) {
		FileInputStream fis = null;
		Workbook book = null;
		
		try {
			fis = new FileInputStream(File_utility.getproperty("excelPath"));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			book = WorkbookFactory.create(fis);
		} catch (EncryptedDocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return book.getSheet(sheetname).getPhysicalNumberOfRows();
		
	}
	
	public static int getnumberofcells(String sheetname) {
		
		FileInputStream fis = null;
		Workbook book = null;
		
		try {
			fis = new FileInputStream(File_utility.getproperty("excelPath"));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			book = WorkbookFactory.create(fis);
		} catch (EncryptedDocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return book.getSheet(sheetname).getRow(0).getPhysicalNumberOfCells();
	}
	
}