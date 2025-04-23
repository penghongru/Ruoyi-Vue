package com.ruoyi.utils;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;

public class Belong {

    private String belongType;

    private BsEndCustomer endCustomer;

    private BsAgent agent;

    public String getBelongType() {
        return belongType;
    }

    public void setBelongType(String belongType) {
        this.belongType = belongType;
    }

    public BsEndCustomer getEndCustomer() {
        return endCustomer;
    }

    public void setEndCustomer(BsEndCustomer endCustomer) {
        this.endCustomer = endCustomer;
    }

    public BsAgent getAgent() {
        return agent;
    }

    public void setAgent(BsAgent agent) {
        this.agent = agent;
    }
}
