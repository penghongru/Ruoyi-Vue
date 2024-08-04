package com.ruoyi.business.domain;

import java.util.Date;

public class BusinessStatistic {
    private String userName;
    private String title;
    private Date endDate;
    private Double diamondCount;
    private String status;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Double getDiamondCount() {
        return diamondCount;
    }

    public void setDiamondCount(Double diamondCount) {
        this.diamondCount = diamondCount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
