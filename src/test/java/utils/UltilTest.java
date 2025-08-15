package utils;

import org.junit.Test;
import com.opencsv.exceptions.CsvValidationException;
import java.io.IOException;

public class UltilTest {
    @Test
    public void testConvertCsvToXlsx() throws IOException, CsvValidationException {
        String csvPath = "src/test/resources/manual_testcases.csv";
        String xlsxPath = "src/test/resources/manual_testcases.xlsx";
        Ultil.convertCsvToXlsx(csvPath, xlsxPath);
        // Bạn có thể kiểm tra file xlsx đã được tạo ra ở đường dẫn trên
    }

    @Test
    public void testConvertXlsxToCsv() throws IOException {
        String xlsxPath = "src/test/resources/manual_testcases.xlsx";
        String csvPath = "src/test/resources/manual_testcases.csv";
        Ultil.convertXlsxToCsv(xlsxPath, csvPath);
        // Bạn có thể kiểm tra file csv đã được tạo ra ở đường dẫn trên
    }
}
