package Kamal.JavaSelenium.Chapter9_ExcelDataDrivenTest;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {
	 private Workbook workbook; // Apache POI's Workbook interface to represent the Excel file
	 // Constructor to load the Excel file
	  public ExcelUtils(String filePath) {
	    try (FileInputStream fis = new FileInputStream(filePath)) {
	      this.workbook = WorkbookFactory.create(fis);
	    } catch (Exception e) {
	      throw new RuntimeException("Failed to open Excel file: " + filePath);
	    }
	  }

	  public String getCellData(String sheetName, String rowName, String colName) {
	    Sheet sheet = workbook.getSheet(sheetName);
	    if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);

	    // find column index from header row (assumed row 0)
	    Row header = sheet.getRow(0);
	    System.out.println("Header row is: "+header);
	    if (header == null) throw new RuntimeException("Header row is missing in sheet: " + sheetName);

	    int colIndex = -1;
	    for (Cell cell : header) {
	      if (cell != null && colName.equalsIgnoreCase(getCellString(cell))) {
	        colIndex = cell.getColumnIndex();
	        System.out.println("Column index for '"+colName+"' is: "+colIndex);
	        break;
	      }
	    }
	    if (colIndex == -1) throw new RuntimeException("Column not found: " + colName);

	    // find row by matching first cell with rowName
	    System.out.println("Total rows in sheet '"+sheetName+"' are: "+sheet.getLastRowNum());
	    for (int r = 1; r <= sheet.getLastRowNum(); r++) {
	      Row row = sheet.getRow(r);
	      if (row == null) continue;
	      Cell firstCell = row.getCell(0);
	      if (firstCell != null && rowName.equalsIgnoreCase(getCellString(firstCell))) {
	        Cell target = row.getCell(colIndex);
	        return getCellString(target);
	      }
	    }

	    throw new RuntimeException("Row not found: " + rowName);
	  }

	  private String getCellString(Cell cell) {
	    if (cell == null) return "";
	    switch (cell.getCellType()) {
	      case STRING: return cell.getStringCellValue();
	      case NUMERIC:
	        if (DateUtil.isCellDateFormatted(cell)) return cell.getDateCellValue().toString();
	        return String.valueOf(cell.getNumericCellValue());
	      case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
	      case FORMULA: return cell.getCellFormula();
	      case BLANK: return "";
	      default: return cell.toString();
	    }
	  }

	  public void close() {
	    try {
	      if (workbook != null) workbook.close();
	    } catch (IOException ignored) {}
	  }
	

}
