package utils;
 
import java.io.FileInputStream;
 
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class ExcelReaderFromFile { 
/* 
  * Method Name: ExcelReaderFromFile
  * Author Name: Shalini Behera
  * Description: This method is used to read data from excel file
  * Parameters: String sheetName, int rowNum, int colNum
  * Return Type: String
*/
	public static String readData(String sheetName, int rowNum, int colNum){
        try {
            FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"/testData.xlsx");
            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheet(sheetName);
            Row row = sheet.getRow(rowNum);
            Cell cell = row.getCell(colNum);
            String value = cell.toString();
            System.out.println(value);
            return value;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}