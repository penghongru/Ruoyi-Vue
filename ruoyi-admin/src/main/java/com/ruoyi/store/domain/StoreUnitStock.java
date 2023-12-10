package com.ruoyi.store.domain;

public class StoreUnitStock {
    private Long id;
    private String name;
    private String unit;
    private Integer count;

    public StoreUnitStock(Long id, String name,String unit, Integer count) {
        this.id = id;
        this.name = name;
        this.unit = unit;
        this.count = count;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
