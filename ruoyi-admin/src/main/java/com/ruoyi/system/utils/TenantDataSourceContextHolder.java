package com.ruoyi.system.utils;


/**
 * 数据源切换处理
 *
 * @author devjd
 */

public class TenantDataSourceContextHolder {

    private static final ThreadLocal<String> db = new ThreadLocal<>();

    public static void setDataSourceKey(String key) {
        db.set(key);
    }

    public static void useDefaultDataSource() {
        setDataSourceKey("default_db");
    }

    /**
     * 选择租户执行
     *
     * @param tenantName 租户名称
     * @param apply      执行操作
     * @throws Exception
     */
    public static void selectDataSourceAndRun(String tenantName, Apply apply) throws Exception {
        String currentDataSourceKey = getDataSourceKey();
        setDataSourceKey(tenantName);
        apply.run();
        clearDataSourceKey();
        setDataSourceKey(currentDataSourceKey);
    }

    /**
     * 选择master数据源执行
     *
     * @param apply 执行操作
     * @throws Exception
     */
    public static void selectMasterDataSourceAndRun(Apply apply) throws Exception {
        selectDataSourceAndRun("default_db", apply);
    }


    public static String getDataSourceKey() {
        return db.get();
    }

    public static void clearDataSourceKey() {
        db.remove();
    }

    public interface Apply {
        public void run() throws Exception;
    }


}
