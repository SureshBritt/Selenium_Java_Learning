package day24PracticeSolution.core;



import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtil implements Closeable {
    private final File file;
    private Workbook wb;

    public ExcelUtil(String relativePath) {
        this.file = Paths.get(relativePath).toFile();
    }

    private Workbook wb() throws IOException {
        if (wb == null) try (FileInputStream fis = new FileInputStream(file)) {
            wb = new XSSFWorkbook(fis);
        }
        return wb;
    }

    public Object[][] readAs2D(String sheetName, boolean hasHeader) throws IOException {
        Sheet sh = wb().getSheet(sheetName);
        List<Object[]> out = new ArrayList<>();
        int start = hasHeader ? 1 : 0;
        for (int i = start; i < sh.getPhysicalNumberOfRows(); i++) {
            Row r = sh.getRow(i);
            int cols = r.getPhysicalNumberOfCells();
            Object[] row = new Object[cols];
            for (int j = 0; j < cols; j++) {
                Cell c = r.getCell(j, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                row[j] = (c == null) ? "" : getString(c);
            }
            out.add(row);
        }
        return out.toArray(new Object[0][]);
    }

    private static String getString(Cell c) {
        c.setCellType(CellType.STRING);
        return c.getStringCellValue();
    }

    @Override public void close() throws IOException { if (wb != null) wb.close(); }
}
