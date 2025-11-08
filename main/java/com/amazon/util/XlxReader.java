package com.amazon.util;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.logging.log4j.util.Constants;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XlxReader {
	public FileInputStream fi;
	public FileOutputStream fo;

	public  XSSFSheet sheet;
	public  XSSFWorkbook workbook;
	public  XSSFCell cell;
	public  XSSFRow row;
	String path=null;

	public XlxReader(String path) {
		this.path =path;
	}

	public int getRowCount(String sheetName) throws IOException {
		fi = new FileInputStream(path);
		workbook= new XSSFWorkbook(fi);    
		sheet = workbook.getSheet(sheetName);
		int rowcount = sheet.getLastRowNum();
		workbook.close();
		fi.close();
		return rowcount;


	}
	
	public int getCellCount(String sheetName, int RowNum) throws IOException {
		fi = new FileInputStream(path);
		workbook= new XSSFWorkbook(fi);    
		sheet = workbook.getSheet(sheetName);
		 row = sheet.getRow(RowNum);
		 int cellcount = row.getLastCellNum();
		workbook.close();
		fi.close();
		return cellcount;


	}


	public  String getCellData(String sheetName,int RowNum, int ColNum) throws Exception {
		fi = new FileInputStream(path);
		workbook= new XSSFWorkbook(fi);    
		sheet = workbook.getSheet(sheetName);
		 row = sheet.getRow(RowNum);
		cell = row.getCell(ColNum);
		DataFormatter dataformatter = new DataFormatter();
		String data1 = null;
		try {
			dataformatter.formatCellValue(cell);
		} catch (Exception e) {
			data1="";
 }
		workbook.close();
		fi.close();
		return data1;


		
	}
	public  void setCellData(String sheetName, int RowNum, int ColNum, String data) throws Exception {
		fi = new FileInputStream(path);
		workbook= new XSSFWorkbook(fi);    
		sheet = workbook.getSheet(sheetName);
		 row = sheet.getRow(RowNum);
		cell = row.createCell(ColNum);
		cell.setCellValue(data);
		fo = new FileOutputStream(path);
		workbook.write(fo);
		workbook.close();
		fi.close();
		fo.close();


	}
}



