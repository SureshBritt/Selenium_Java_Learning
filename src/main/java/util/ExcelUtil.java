// src/test/java/util/ExcelUtil.java
package util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtil implements Closeable {
    private final File file;
    private Workbook wb;

    public ExcelUtil(String path) {
        this.file = Path.of(path).toFile();
    }

    private Workbook wb() throws IOException {
        if (wb == null) {
            if (!file.exists()) throw new FileNotFoundException(file.getAbsolutePath());
            try (FileInputStream fis = new FileInputStream(file)) {
                wb = new XSSFWorkbook(fis);
            }
        }
        return wb;
    }

    public int getRowCount(String sheet) throws IOException {
        Sheet sh = wb().getSheet(sheet);
        return sh == null ? 0 : sh.getPhysicalNumberOfRows();
    }

    public int getColCount(String sheet) throws IOException {
        Sheet sh = wb().getSheet(sheet);
        if (sh == null || sh.getPhysicalNumberOfRows() == 0) return 0;
        return sh.getRow(0).getPhysicalNumberOfCells();
    }

    public String getCell(String sheet, int row, int col) throws IOException {
        Sheet sh = wb().getSheet(sheet);
        Row r = sh.getRow(row);
        if (r == null) return "";
        Cell c = r.getCell(col, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (c == null) return "";
        c.setCellType(CellType.STRING);
        return c.getStringCellValue();
    }

    public Object[][] readSheetAs2D(String sheet, boolean hasHeader) throws IOException {
        Sheet sh = wb().getSheet(sheet);
        List<Object[]> rows = new ArrayList<>();
        int start = hasHeader ? 1 : 0;
        for (int i = start; i < sh.getPhysicalNumberOfRows(); i++) {
            Row r = sh.getRow(i);
            int cols = r.getPhysicalNumberOfCells();
            Object[] arr = new Object[cols];
            for (int j = 0; j < cols; j++) {
                arr[j] = getCell(sheet, i, j);
            }
            rows.add(arr);
        }
        return rows.toArray(new Object[0][]);
    }

    public void setCell(String sheet, int row, int col, String value) throws IOException {
        Sheet sh = wb().getSheet(sheet);
        if (sh == null) sh = wb().createSheet(sheet);
        Row r = sh.getRow(row);
        if (r == null) r = sh.createRow(row);
        Cell c = r.getCell(col, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
        c.setCellValue(value);
        save();
    }

    private void save() throws IOException {
        try (FileOutputStream fos = new FileOutputStream(file)) {
            wb.write(fos);
        }
    }

    @Override public void close() throws IOException { if (wb != null) wb.close(); }
}
