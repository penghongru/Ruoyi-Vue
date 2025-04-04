package com.ruoyi.framework.config.properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import com.alibaba.druid.pool.DruidDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * druid 配置属性
 * 
 * @author ruoyi
 */
@Configuration
public class DruidProperties
{
    private static final Logger log = LoggerFactory.getLogger(DruidProperties.class);

    @Value("${spring.datasource.druid.initialSize:5}")
    private int initialSize;

    @Value("${spring.datasource.druid.minIdle:10}")
    private int minIdle;

    @Value("${spring.datasource.druid.maxActive:20}")
    private int maxActive;

    @Value("${spring.datasource.druid.maxWait:60000}")
    private int maxWait;

    @Value("${spring.datasource.druid.connectTimeout:30000}")
    private int connectTimeout;

    @Value("${spring.datasource.druid.socketTimeout:60000}")
    private int socketTimeout;

    @Value("${spring.datasource.druid.timeBetweenEvictionRunsMillis:60000}")
    private int timeBetweenEvictionRunsMillis;

    @Value("${spring.datasource.druid.minEvictableIdleTimeMillis:300000}")
    private int minEvictableIdleTimeMillis;

    @Value("${spring.datasource.druid.maxEvictableIdleTimeMillis:900000}")
    private int maxEvictableIdleTimeMillis;

    @Value("${spring.datasource.druid.validationQuery:SELECT 1 FROM DUAL}")
    private String validationQuery;

    @Value("${spring.datasource.druid.testWhileIdle:true}")
    private boolean testWhileIdle;

    @Value("${spring.datasource.druid.testOnBorrow:false}")
    private boolean testOnBorrow;

    @Value("${spring.datasource.druid.testOnReturn:false}")
    private boolean testOnReturn;

    public DruidDataSource dataSource(DruidDataSource datasource)
    {
        log.info("配置Druid数据源: {}", datasource.getName());
        
        /** 配置初始化大小、最小、最大 */
        if (datasource.getInitialSize() <= 0) {
            datasource.setInitialSize(initialSize);
        }
        
        // 确保maxActive值合法
        if (datasource.getMaxActive() < 10) {
            log.info("数据源[{}]的maxActive值[{}]小于10，设置为默认值[{}]", 
                    datasource.getName(), datasource.getMaxActive(), maxActive);
            datasource.setMaxActive(maxActive);
        }
        
        // 确保minIdle值合法且不大于maxActive
        if (datasource.getMinIdle() <= 0 || datasource.getMinIdle() > datasource.getMaxActive()) {
            int newMinIdle = Math.min(minIdle, datasource.getMaxActive());
            log.info("数据源[{}]的minIdle值[{}]不合法，设置为[{}]", 
                    datasource.getName(), datasource.getMinIdle(), newMinIdle);
            datasource.setMinIdle(newMinIdle);
        }

        /** 配置获取连接等待超时的时间 */
        datasource.setMaxWait(maxWait);
        
        /** 配置驱动连接超时时间，检测数据库建立连接的超时时间，单位是毫秒 */
        datasource.setConnectTimeout(connectTimeout);
        
        /** 配置网络超时时间，等待数据库操作完成的网络超时时间，单位是毫秒 */
        datasource.setSocketTimeout(socketTimeout);

        /** 配置间隔多久才进行一次检测，检测需要关闭的空闲连接，单位是毫秒 */
        datasource.setTimeBetweenEvictionRunsMillis(timeBetweenEvictionRunsMillis);

        /** 配置一个连接在池中最小、最大生存的时间，单位是毫秒 */
        datasource.setMinEvictableIdleTimeMillis(minEvictableIdleTimeMillis);
        datasource.setMaxEvictableIdleTimeMillis(maxEvictableIdleTimeMillis);

        /**
         * 用来检测连接是否有效的sql，要求是一个查询语句，常用select 'x'。如果validationQuery为null，testOnBorrow、testOnReturn、testWhileIdle都不会起作用。
         * 不设置validationQuery则使用Spring Boot默认的validationQuery,各数据库不同，默认MySQL为"select 1 from dual"
         */
        // 检查datasource是否已经设置了validationQuery，如果设置了就不再覆盖
        if (datasource.getValidationQuery() == null || datasource.getValidationQuery().isEmpty()) {
            datasource.setValidationQuery(validationQuery);
        }
        
        /** 建议配置为true，不影响性能，并且保证安全性。申请连接的时候检测，如果空闲时间大于timeBetweenEvictionRunsMillis，执行validationQuery检测连接是否有效。 */
        datasource.setTestWhileIdle(testWhileIdle);
        
        /** 申请连接时执行validationQuery检测连接是否有效，做了这个配置会降低性能。 */
        // 检查datasource是否已设置testOnBorrow
        if (!datasource.isTestOnBorrow()) {
            datasource.setTestOnBorrow(testOnBorrow);
        }
        
        /** 归还连接时执行validationQuery检测连接是否有效，做了这个配置会降低性能。 */
        datasource.setTestOnReturn(testOnReturn);
        
        log.info("Druid数据源配置完成: {} (initialSize={}, minIdle={}, maxActive={})", 
                datasource.getName(), datasource.getInitialSize(), datasource.getMinIdle(), datasource.getMaxActive());
        
        return datasource;
    }
}
