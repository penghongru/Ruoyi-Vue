package com.ruoyi.adapter.domail.ah;

import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;

public class StorageImport {

    @Excel(name = "贮存标识")
    private String platformId;

    @Excel(name = "设施名称")
    private String storageName;

    @Excel(name = "设施类型")
    private String storageType;

    @Excel(name = "负责人")
    private String personLiable;

    @Excel(name = "负责人电话")
    private String telephone;

    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    public String getStorageName() {
        return storageName;
    }

    public void setStorageName(String storageName) {
        this.storageName = storageName;
    }

    public String getStorageType() {
        return storageType;
    }

    public void setStorageType(String storageType) {
        this.storageType = storageType;
    }

    public String getPersonLiable() {
        return personLiable;
    }

    public void setPersonLiable(String personLiable) {
        this.personLiable = personLiable;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
}
