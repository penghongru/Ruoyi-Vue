package com.ruoyi.finance.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.bean.BeanUtils;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 我司收款账户对象 jiayuhua_company_receive_account
 *
 * @author hongru
 * @date 2023-12-18
 */
public class CompanyReceiveAccountWrapper extends CompanyReceiveAccount implements AppendixWrapper {


    private double balance;
    private double pay;
    private double receive;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getPay() {
        return pay;
    }

    public void setPay(double pay) {
        this.pay = pay;
    }

    public double getReceive() {
        return receive;
    }

    public void setReceive(double receive) {
        this.receive = receive;
    }

    @Override
    public List<Appendix> getImgList() {
        return null;
    }

    @Override
    public List<Appendix> getFileList() {
        return null;
    }

    @Override
    public void setImgList(List<Appendix> imgList) {

    }

    @Override
    public void setFileList(List<Appendix> fileList) {

    }
}
