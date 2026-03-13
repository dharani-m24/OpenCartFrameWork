package utilities;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtility {
    public FileInputStream fis;
    public FileOutputStream fio;
    public XSSFWorkbook workbook;
    public XSSFSheet wsheet;
    public XSSFRow row;
    public XSSFCell cell;
    public CellStyle style;
    public String path;

    public ExcelUtility(String path) {
        this.path = path;

    }

    public int getRowCount(String sheet) throws IOException {

        fis = new FileInputStream(path);
        workbook = new XSSFWorkbook(fis);
        wsheet = workbook.getSheet(sheet);
        int rowCount = wsheet.getLastRowNum();
        workbook.close();
        fis.close();
        return rowCount;
    }

    public int getCellCount(String sheet, int rownum) throws IOException {
        fis = new FileInputStream(path);
        workbook = new XSSFWorkbook(fis);
        wsheet = workbook.getSheet(sheet);
        row = wsheet.getRow(rownum);
        int cellCount = row.getLastCellNum();
        workbook.close();
        fis.close();
        return cellCount;

    }

    public String getCellData(String sheet, int rownum, int cellnum) throws IOException {
        fis = new FileInputStream(path);
        workbook = new XSSFWorkbook(fis);
        wsheet = workbook.getSheet(sheet);
        row = wsheet.getRow(rownum);
        cell = row.getCell(cellnum);

        String data;
        try {
            data = cell.toString();
        } catch (Exception e) {
            data = "";
            System.out.println(e);
        }
        workbook.close();
        fis.close();
        return data;
    }

    public void setCellData(String sheet, int rownum, int cellnum, String data) throws IOException {

        fis = new FileInputStream(path);
        workbook = new XSSFWorkbook(fis);
        wsheet = workbook.getSheet(sheet);
        row = wsheet.getRow(rownum);
        cell = row.createCell(cellnum);
        cell.setCellValue(data);
        fio = new FileOutputStream(path);
        workbook.write(fio);
        workbook.close();
        fis.close();
        fio.close();

    }

    public void fillGreenColor(String sheet, int rownum, int cellnum) throws IOException {
        fis = new FileInputStream(path);
        workbook = new XSSFWorkbook(fis);
        wsheet = workbook.getSheet(sheet);
        row = wsheet.getRow(rownum);
        cell = row.getCell(cellnum);

        style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);
        fio = new FileOutputStream(path);

        workbook.write(fio);
        workbook.close();
        fis.close();
        fio.close();

    }

    public void fillRedColor(String sheet, int rownum, int cellnum) throws IOException {
        fis = new FileInputStream(path);
        workbook = new XSSFWorkbook(fis);
        wsheet = workbook.getSheet(sheet);
        row = wsheet.getRow(rownum);
        cell = row.getCell(cellnum);

        style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.RED.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);
        fio = new FileOutputStream(path);

        workbook.write(fio);
        workbook.close();
        fis.close();
        fio.close();

    }
}
