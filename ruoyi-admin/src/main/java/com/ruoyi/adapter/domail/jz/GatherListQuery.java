package com.ruoyi.adapter.domail.jz;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("查询产生台账列表")
public class GatherListQuery {

    private Page page;
    private String bciId;
    private String wlpgBcode;
    private String wlpgScode;
    private String wlpgName;
    private String wlpgYear;
    private String type;

    public Page getPage() {
        return page;
    }

    public void setPage(Page page) {
        this.page = page;
    }

    public String getBciId() {
        return bciId;
    }

    public void setBciId(String bciId) {
        this.bciId = bciId;
    }

    public String getWlpgBcode() {
        return wlpgBcode;
    }

    public void setWlpgBcode(String wlpgBcode) {
        this.wlpgBcode = wlpgBcode;
    }

    public String getWlpgScode() {
        return wlpgScode;
    }

    public void setWlpgScode(String wlpgScode) {
        this.wlpgScode = wlpgScode;
    }

    public String getWlpgName() {
        return wlpgName;
    }

    public void setWlpgName(String wlpgName) {
        this.wlpgName = wlpgName;
    }

    public String getWlpgYear() {
        return wlpgYear;
    }

    public void setWlpgYear(String wlpgYear) {
        this.wlpgYear = wlpgYear;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public static class Page {
        private int current;
        private int size;

        public int getCurrent() {
            return current;
        }

        public void setCurrent(int current) {
            this.current = current;
        }

        public int getSize() {
            return size;
        }

        public void setSize(int size) {
            this.size = size;
        }
    }
}
