package com.ruoyi.common.excel;

import java.io.OutputStream;
import java.util.List;
import java.util.Map;

public class ExportExcelConfig {
    private String template;
    private OutputStream outputStream;
    private Map<String,Map<String,Object>> docMap;
    private Map<String, List<Map<String,Object>>> listMap;

    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    public OutputStream getOutputStream() {
        return outputStream;
    }

    public void setOutputStream(OutputStream outputStream) {
        this.outputStream = outputStream;
    }

    public Map<String, Map<String, Object>> getDocMap() {
        return docMap;
    }

    public void setDocMap(Map<String, Map<String, Object>> docMap) {
        this.docMap = docMap;
    }

    public Map<String, List<Map<String, Object>>> getListMap() {
        return listMap;
    }

    public void setListMap(Map<String, List<Map<String, Object>>> listMap) {
        this.listMap = listMap;
    }
}
