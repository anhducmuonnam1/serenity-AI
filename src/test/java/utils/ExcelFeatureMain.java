package utils;

public class ExcelFeatureMain {
    public static void main(String[] args) throws Exception {
        String excelPath = "src/test/resources/manual_testcases.xlsx";
        String jsonPath = "src/test/resources/keyword/dantri_steps.json";
        String featurePath = "src/test/resources/features/generated_from_excel.feature";
        ExcelToFeatureGenerator.generateFeatureFromExcel(excelPath, jsonPath, featurePath);
        System.out.println("Đã tạo file feature: " + featurePath);
    }
}
