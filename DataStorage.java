package Day2;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataStorage {

	public String[][] setdata() throws IOException
	{
		XSSFWorkbook Wb = new XSSFWorkbook("C:\\Users\\DHISRINI\\OneDrive - Capgemini\\Documents\\Selenium\\SeleniumDailyPractice\\DataFolder\\DatavalueExcel.xlsx");
		
		XSSFSheet ws = Wb.getSheet("Sheet1");
		
		int rowcount  =  ws.getLastRowNum();
		
		int columncount  =  ws.getRow(1).getLastCellNum();
		
		String[][] Data = new String[rowcount][columncount];
		
		for (int i = 1; i <= rowcount; i++) 
		{
			XSSFRow row = ws.getRow(i);
			for (int j = 0; j <columncount; j++) 
			{
				String AllData = row.getCell(j).getStringCellValue();
				Data[i-1][j] = AllData;
			}		
		}
		Wb.close();
		return Data;
	}
}
