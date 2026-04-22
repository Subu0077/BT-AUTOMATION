package ExternalWorkForce.BeeForceProducts;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Comparator;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.Assert;

public class ExcelUtils {
	public static void fillExcelData(String filePath) throws Exception {

        FileInputStream fis = new FileInputStream(filePath);

        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        XSSFSheet sheet = workbook.getSheetAt(0);

        XSSFRow row = sheet.getRow(1);

        if(row == null){
            row = sheet.createRow(1);
        }

        row.createCell(0).setCellValue("1");
        row.createCell(1).setCellValue("R subramaniyam");
        row.createCell(2).setCellValue("923969955341");
        row.createCell(3).setCellValue("9566176442");

        fis.close();

        FileOutputStream fos = new FileOutputStream(filePath);

        workbook.write(fos);

        fos.close();
        workbook.close();
    }
	public static void verifyExcel(String path, String nameEmp, String empNumber, String dobEmp) throws Exception {

	    File[] files = new File(path).listFiles();

	    File latest = Arrays.stream(files)
	            .filter(f -> f.getName().contains("Employee Report Full List"))
	            .filter(f -> f.getName().endsWith(".xlsx"))
	            .max(Comparator.comparingLong(File::lastModified))
	            .orElse(null);

	    if (latest == null) Assert.fail("No Excel found");

	    Workbook wb = WorkbookFactory.create(new FileInputStream(latest));
	    Sheet sheet = wb.getSheetAt(0);

	    DataFormatter df = new DataFormatter();

	    Row header = sheet.getRow(0);

	    int nameCol = -1, empCol = -1, dobCol = -1;

	    for (Cell c : header) {
	        String colName = c.getStringCellValue().trim();

	        if (colName.equalsIgnoreCase("FIRST NAME"))
	            nameCol = c.getColumnIndex();

	        if (colName.equalsIgnoreCase("EMPLOYEE NUMBER"))
	            empCol = c.getColumnIndex();

	        if (colName.equalsIgnoreCase("DATE OF BIRTH"))
	            dobCol = c.getColumnIndex();
	    }

	    boolean found = false;

	    for (int i = 1; i <= sheet.getLastRowNum(); i++) {

	        Row r = sheet.getRow(i);
	        if (r == null) continue;

	        String name = df.formatCellValue(r.getCell(nameCol)).trim();
	        String emp = df.formatCellValue(r.getCell(empCol)).trim();
	        String dob = df.formatCellValue(r.getCell(dobCol)).trim();

	        System.out.println("Checking → " + name + " | " + emp + " | " + dob);

	        if (name.equalsIgnoreCase(nameEmp)
	                && emp.equals(empNumber)
	                && dob.equals(dobEmp)) {

	            found = true;
	            break;
	        }
	    }

	    wb.close();

	    Assert.assertTrue(found, "❌ Data not found in Excel");
	}
}

