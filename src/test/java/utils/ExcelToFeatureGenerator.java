package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.*;
import java.util.*;
import org.json.JSONArray;
import org.json.JSONObject;

public class ExcelToFeatureGenerator {
    /**
     * Đọc file Excel testcase và file JSON keyword, sinh ra file feature.
     * @param excelPath Đường dẫn file Excel testcase
     * @param jsonPath Đường dẫn file JSON keyword
     * @param featurePath Đường dẫn file feature đầu ra
     */
    public static void generateFeatureFromExcel(String excelPath, String jsonPath, String featurePath) throws Exception {
        // Đọc keyword JSON
        String jsonStr = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(jsonPath)));
        JSONArray keywords = new JSONArray(jsonStr);
        // Đọc Excel
        try (FileInputStream fis = new FileInputStream(excelPath);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);
            StringBuilder feature = new StringBuilder();
            feature.append("Feature: Generated from Excel\n\n");
            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;
                String title = getCell(row, 1);
                String steps = getCell(row, 2);
                String expected = getCell(row, 3);
                feature.append("  Scenario: ").append(title).append("\n");
                // Tách các bước
                String[] stepLines = steps.split("\\d+\\. ");
                for (String step : stepLines) {
                    step = step.trim();
                    if (step.isEmpty()) continue;
                    String gherkinStep = mapStepToKeyword(step, keywords);
                    feature.append("    ").append(gherkinStep).append("\n");
                }
                // Map expected result với step Then
                if (!expected.isEmpty()) {
                    String thenStep = mapExpectedToThen(expected, keywords);
                    feature.append("    ").append(thenStep).append("\n");
                }
                feature.append("\n");
            }
            // Ghi ra file feature
            try (FileWriter fw = new FileWriter(featurePath)) {
                fw.write(feature.toString());
            }
        }
    }

    // Lấy giá trị ô, trả về chuỗi rỗng nếu null
    private static String getCell(Row row, int idx) {
        Cell cell = row.getCell(idx);
        return cell == null ? "" : cell.toString().trim();
    }

    // Map step manual sang step keyword
    private static String mapStepToKeyword(String step, JSONArray keywords) {
        step = step.toLowerCase();
        if (step.contains("truy cập trang")) {
            String url = step.replaceAll(".*truy cập trang ?", "");
            return "Given I go to url \"" + url + "\"";
        }
        if (step.contains("click vào ô tìm kiếm")) {
            return "When I click element with xpath \"//input[@class='input-search-header']\"";
        }
        if (step.contains("nhập") && step.contains("vào ô tìm kiếm")) {
            String text = step.replaceAll(".*nhập ?\\\"?", "").replaceAll("\\\"? vào ô tìm kiếm.*", "");
            return "When I enter \"" + text + "\" into element with xpath \"//input[@class='input-search-header']\"";
        }
        if (step.contains("click vào nút đăng nhập")) {
            return "When I click element with xpath \"//button[@id='login']\"";
        }
        // Có thể mở rộng thêm các rule khác
        return "# Step manual: " + step;
    }

    // Map expected result sang step Then
    private static String mapExpectedToThen(String expected, JSONArray keywords) {
        expected = expected.toLowerCase();
        if (expected.contains("ô tìm kiếm hiển thị")) {
            return "Then element with xpath \"//input[@class='input-search-header']\" should be visible";
        }
        if (expected.contains("trang chủ hiển thị")) {
            return "Then element with xpath \"//body\" should be visible";
        }
        if (expected.contains("form đăng nhập hiển thị")) {
            return "Then element with xpath \"//form[@id='login-form']\" should be visible";
        }
        // Có thể mở rộng thêm các rule khác
        return "# Expected: " + expected;
    }
}
