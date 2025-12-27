package ma.formations.poi;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

public class AppendExcelExample {

    private static final String FILE_PATH =
            "C:\\tests\\example.xlsx";

    public static void main(String[] args) throws IOException, InvalidFormatException {

        try (FileInputStream file = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(file)) {

            Sheet sheet = workbook.getSheetAt(0);
            int lastRow = sheet.getLastRowNum();

            Row newRow = sheet.createRow(lastRow + 1);
            newRow.createCell(0).setCellValue("xyz");
            newRow.createCell(1).setCellValue("appended");
            newRow.createCell(2).setCellValue(2025);

            try (FileOutputStream out = new FileOutputStream(FILE_PATH)) {
                workbook.write(out);
                System.out.println("Data appended successfully.");
            }
        }
    }
}