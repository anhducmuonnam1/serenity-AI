package utils;

import java.io.FileReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import com.opencsv.CSVReader;

public class Ultil {

    public static void convertXlsxToCsv(String xlsxFilePath, String csvFilePath) throws IOException {
        try (XSSFWorkbook workbook = new XSSFWorkbook(xlsxFilePath);
             java.io.OutputStreamWriter writer = new java.io.OutputStreamWriter(new java.io.FileOutputStream(csvFilePath), "UTF-8")) {
            Sheet sheet = workbook.getSheetAt(0);
            for (int r = 0; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                if (row == null) {
                    writer.write("\n");
                    continue;
                }
                List<String> cells = new ArrayList<>();
                for (int c = 0; c < row.getLastCellNum(); c++) {
                    Cell cell = row.getCell(c);
                    String val = cell == null ? "" : cell.toString().replaceAll("\r|\n", " ");
                    // Escape dấu phẩy và dấu nháy kép
                    if (val.contains(",") || val.contains("\"")) {
                        val = '"' + val.replace("\"", "\"\"") + '"';
                    }
                    cells.add(val);
                }
                writer.write(String.join(",", cells));
                writer.write("\n");
            }
        }
    }
    public static void convertCsvToXlsx(String csvFilePath, String xlsxFilePath) throws IOException, com.opencsv.exceptions.CsvValidationException {
        try (CSVReader reader = new CSVReader(new FileReader(csvFilePath));
             XSSFWorkbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Sheet1");
            String[] nextLine;
            int rowNum = 0;
            while ((nextLine = reader.readNext()) != null) {
                Row row = sheet.createRow(rowNum++);
                for (int i = 0; i < nextLine.length; i++) {
                    row.createCell(i).setCellValue(nextLine[i]);
                }
            }
            try (FileOutputStream fileOut = new FileOutputStream(xlsxFilePath)) {
                workbook.write(fileOut);
            }
        }
    }
    /**
     * Gộp các step (Step1, Step2, ...) thành một ô duy nhất trong cột Step cho mỗi testcase.
     * @param inputXlsxFile Đường dẫn file xlsx gốc
     * @param outputXlsxFile Đường dẫn file xlsx đầu ra
     * @throws IOException
     */
    public static void mergeStepsToSingleColumn(String inputXlsxFile, String outputXlsxFile) throws IOException {
        try (XSSFWorkbook workbook = new XSSFWorkbook(inputXlsxFile);
             XSSFWorkbook newWorkbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.getSheetAt(0);
            Sheet newSheet = newWorkbook.createSheet("Sheet1");
            int lastRow = sheet.getLastRowNum();
            Row header = sheet.getRow(0);
            int stepStartCol = -1;
            int stepEndCol = -1;
            // Tìm vị trí các cột Step1, Step2, ...
            for (int i = 0; i < header.getLastCellNum(); i++) {
                String cellVal = header.getCell(i).getStringCellValue();
                if (cellVal.startsWith("Step1")) stepStartCol = i;
                if (cellVal.startsWith("Step")) stepEndCol = i;
            }
            // Tạo header mới
            Row newHeader = newSheet.createRow(0);
            int newCol = 0;
            for (int i = 0; i < header.getLastCellNum(); i++) {
                String cellVal = header.getCell(i).getStringCellValue();
                if (!cellVal.startsWith("Step")) {
                    newHeader.createCell(newCol++).setCellValue(cellVal);
                }
            }
            newHeader.createCell(newCol).setCellValue("Step");
            // Gộp các step cho từng dòng
            for (int r = 1; r <= lastRow; r++) {
                Row row = sheet.getRow(r);
                Row newRow = newSheet.createRow(r);
                int colIdx = 0;
                // Copy các cột không phải step
                for (int i = 0; i < header.getLastCellNum(); i++) {
                    String cellVal = header.getCell(i).getStringCellValue();
                    if (!cellVal.startsWith("Step")) {
                        Cell cell = row.getCell(i);
                        newRow.createCell(colIdx++).setCellValue(cell != null ? cell.toString() : "");
                    }
                }
                // Gộp các step
                StringBuilder steps = new StringBuilder();
                for (int i = 0; i < header.getLastCellNum(); i++) {
                    String cellVal = header.getCell(i).getStringCellValue();
                    if (cellVal.startsWith("Step")) {
                        Cell cell = row.getCell(i);
                        if (cell != null && !cell.toString().isEmpty()) {
                            if (steps.length() > 0) steps.append("\n");
                            steps.append(cell.toString());
                        }
                    }
                }
                newRow.createCell(colIdx).setCellValue(steps.toString());
            }
            try (FileOutputStream out = new FileOutputStream(outputXlsxFile)) {
                newWorkbook.write(out);
            }
        }
    }
}
