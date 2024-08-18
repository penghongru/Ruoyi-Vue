package com.ruoyi.common.excel;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.utils.StringUtils;
import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;
import org.springframework.util.ResourceUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ExportExcelService {

    public void exportExcelByTemplate(ExportExcelConfig config) throws IOException {
        // 加载导出excel模版
        XSSFWorkbook workbook = new XSSFWorkbook(getTemplateInputStream(config));
        fillData(workbook, config);
        // 将生成的excel输出到输出流
        workbook.write(config.getOutputStream());
    }

    /**
     * 填充数据
     *
     * @param workbook excel 模版
     * @param config   导出配置
     */
    public void fillData(XSSFWorkbook workbook, ExportExcelConfig config) {
        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            replaceAlias(workbook.getSheetAt(i), config);
            fillDocData(workbook.getSheetAt(i), config);
            fillListData(workbook.getSheetAt(i), config);
        }
    }

    /**
     * 替换别名为字段路径
     *
     * @param sheet  表格页
     * @param config 配置信息
     */
    public void replaceAlias(XSSFSheet sheet, ExportExcelConfig config) {
        if (!"customer".equals(config.getType()) || config.getAliasMap() == null) {
            return;
        }
        for (int rowIndex = 0; rowIndex < sheet.getLastRowNum(); rowIndex++) {
            XSSFRow row = sheet.getRow(rowIndex);
            for (int cellIndex = 0; cellIndex < row.getLastCellNum(); cellIndex++) {
                XSSFCell cell = row.getCell(cellIndex);
                String content = convertCellValueToString(cell);
                if (config.getAliasMap().containsKey(content)) {
                    setCellValue(cell, config.getAliasMap().get(content));
                }
            }
        }
    }

    /**
     * 填充列表数据
     *
     * @param sheet  文档页
     * @param config 配置信息
     */
    public void fillListData(XSSFSheet sheet, ExportExcelConfig config) {
        Map<String, Map<String, Object>> listLocation = analysisListLocation(sheet, config);
        Map<String, List<Map<String, Object>>> listMap = config.getListMap();
        for (Map.Entry<String, List<Map<String, Object>>> entry : listMap.entrySet()) {
            Map<String, Object> location = listLocation.get(entry.getKey());
            Integer rowIndex = (Integer) location.get("rowIndex");
            sheet.removeRow(sheet.getRow(rowIndex));
            for (int i = 0; i < entry.getValue().size(); i++) {
                sheet.shiftRows(i + rowIndex, sheet.getLastRowNum(), 1, true, false);
                XSSFRow row = sheet.getRow(i + rowIndex);
                if (row == null) {
                    row = sheet.createRow(i + rowIndex);
                }
                Map<String, Object> dataMap = entry.getValue().get(i);
                for (Map.Entry<String, Object> dataEntry : dataMap.entrySet()) {
                    Map<String, Integer> cellIndexMap = (Map<String, Integer>) location.get("cellIndex");
                    XSSFCell cell = row.getCell(cellIndexMap.get(dataEntry.getKey()));
                    setCellValue(cell, dataEntry.getValue());
                }
            }
        }
    }

    /**
     * 解析模版中列表数据的位置信息
     *
     * @param sheet
     * @param config
     * @return
     */
    public Map<String, Map<String, Object>> analysisListLocation(XSSFSheet sheet, ExportExcelConfig config) {
        Map<String, Map<String, Object>> listConfig = new HashMap<>();
        for (int rowIndex = 0; rowIndex < sheet.getLastRowNum(); rowIndex++) {
            XSSFRow row = sheet.getRow(rowIndex);
            for (int cellIndex = 0; cellIndex < row.getLastCellNum(); cellIndex++) {
                XSSFCell cell = row.getCell(cellIndex);
                String content = convertCellValueToString(cell);
                if (StringUtils.isEmpty(content) || !content.startsWith("list.")) {
                    continue;
                }
                for (Map.Entry<String, List<Map<String, Object>>> entry : config.getListMap().entrySet()) {
                    if (!content.startsWith(String.format("list.%s", entry.getKey()))) {
                        continue;
                    }
                    Map<String, Integer> cellIndexMap = new HashMap<>();
                    for (Map.Entry<String, Object> dataEntry : entry.getValue().get(0).entrySet()) {
                        if (!content.startsWith(String.format("list.%s.%s", entry.getKey(), dataEntry.getKey()))) {
                            continue;
                        }
                        cellIndexMap.put(dataEntry.getKey(), cellIndex);
                    }
                    listConfig.put(entry.getKey(), ImmutableMap.of(
                            "rowIndex", rowIndex,
                            "cellIndex", cellIndexMap
                    ));
                }
            }
        }
        return listConfig;
    }

    /**
     * 填充文档数据
     *
     * @param sheet  文档页
     * @param config 配置信息
     */
    public void fillDocData(XSSFSheet sheet, ExportExcelConfig config) {
        for (int rowIndex = 0; rowIndex < sheet.getLastRowNum(); rowIndex++) {
            XSSFRow row = sheet.getRow(rowIndex);
            for (int cellIndex = 0; cellIndex < row.getLastCellNum(); cellIndex++) {
                XSSFCell cell = row.getCell(cellIndex);
                analysisAndDealDocData(cell, config);
            }
        }
    }

    /**
     * 解析并填充单元格文档数据
     *
     * @param cell   单元格
     * @param config 配置
     */
    public void analysisAndDealDocData(XSSFCell cell, ExportExcelConfig config) {
        String content = convertCellValueToString(cell);
        if (StringUtils.isEmpty(content) || !content.startsWith("doc.")) {
            return;
        }
        for (Map.Entry<String, Map<String, Object>> entry : config.getDocMap().entrySet()) {
            if (!content.startsWith(String.format("doc.%s", entry.getKey()))) {
                continue;
            }
            for (Map.Entry<String, Object> dataEntry : entry.getValue().entrySet()) {
                if (!content.startsWith(String.format("doc.%s.%s", entry.getKey(), dataEntry.getKey()))) {
                    continue;
                }
                setCellValue(cell, dataEntry.getValue());
            }

        }
    }

    /**
     * 填充单元格内容
     *
     * @param cell    单元格
     * @param content 内容
     */
    public void setCellValue(XSSFCell cell, Object content) {
        if (content instanceof String) {
            cell.setCellValue((String) content);
        } else if (content instanceof Double) {
            cell.setCellValue((Double) content);
        } else if (content instanceof Integer) {
            cell.setCellValue((Integer) content);
        } else if (content instanceof Long) {
            cell.setCellValue((Long) content);
        } else if (content instanceof Boolean) {
            cell.setCellValue((Boolean) content);
        } else if (content instanceof Date) {
            cell.setCellValue((Date) content);
        }
    }


    /**
     * 获取模版文件流
     *
     * @param config 配置信息
     * @return 模版文件流
     * @throws IOException 模版读取异常
     */
    public InputStream getTemplateInputStream(ExportExcelConfig config) throws IOException {
        if ("customer".equals(config.getType())) {
            String path = RuoYiConfig.getUploadPath() + config.getTemplate().split("/upload")[1];
            return Files.newInputStream(Paths.get(path));
        } else {
            return FileUtils.openInputStream(ResourceUtils.getFile("classpath:template/" + config.getTemplate()));
        }
    }

    /**
     * 将单元格内容转换为字符串
     *
     * @param cell 单元格
     * @return 字符串内容
     */
    public static String convertCellValueToString(Cell cell) {
        if (cell == null) {
            return "";
        }
        switch (cell.getCellType()) {
            case NUMERIC:   //数字
                // 格式化科学计数法，取一位整数
                return new DecimalFormat("0").format(cell.getNumericCellValue());
            case STRING:    //字符串
                return cell.getStringCellValue();
            case BOOLEAN:   //布尔
                return Boolean.toString(cell.getBooleanCellValue());
            case FORMULA:   // 公式
                return cell.getCellFormula();
            case BLANK:     // 空值
            case ERROR:     // 故障
            default:
                return "";
        }
    }

}
