package DDT;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFromExcel;
import com.crm.FileUtility.ReadMultipleDataFromExcel;

public class ReadMultipleExcel {
	
	@Test
	public void main() throws EncryptedDocumentException, IOException
	{
		String[][] base=ReadMultipleDataFromExcel.multiple("Sheet1");
		System.out.println(base[0][0]);		
	}

}
