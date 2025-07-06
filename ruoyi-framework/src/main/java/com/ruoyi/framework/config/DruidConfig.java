package com.ruoyi.framework.config;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.sql.DataSource;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import com.alibaba.druid.pool.DruidDataSource;
import com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceBuilder;
import com.alibaba.druid.spring.boot.autoconfigure.properties.DruidStatProperties;
import com.alibaba.druid.util.Utils;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.framework.config.properties.DruidProperties;
import com.ruoyi.framework.datasource.DynamicDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * druid 配置多数据源
 * 
 * @author ruoyi
 */
@Configuration
public class DruidConfig
{
    private static final Logger log = LoggerFactory.getLogger(DruidConfig.class);

    @Bean
    @ConfigurationProperties("spring.datasource.druid.master")
    public DataSource masterDataSource(DruidProperties druidProperties)
    {
        DruidDataSource dataSource = DruidDataSourceBuilder.create().build();
        return druidProperties.dataSource(dataSource);
    }

    @Bean
    @ConfigurationProperties("spring.datasource.druid.slave")
    @ConditionalOnProperty(prefix = "spring.datasource.druid.slave", name = "enabled", havingValue = "true")
    public DataSource slaveDataSource(DruidProperties druidProperties)
    {
        DruidDataSource dataSource = DruidDataSourceBuilder.create().build();
        return druidProperties.dataSource(dataSource);
    }

    @Bean
    @ConfigurationProperties("spring.datasource.druid.tdengine")
    @ConditionalOnProperty(prefix = "spring.datasource.druid.tdengine", name = "enabled", havingValue = "true")
    public DataSource tdengineDataSource(DruidProperties druidProperties)
    {
        DruidDataSource dataSource = DruidDataSourceBuilder.create().build();
        dataSource.setName("TDengineDataSource");
        
        // 连接池配置优化
        dataSource.setInitialSize(10);          // 初始连接数
        dataSource.setMinIdle(10);              // 最小空闲连接数
        dataSource.setMaxActive(300);            // 最大连接数
        dataSource.setMaxWait(5000);           // 获取连接等待超时时间
        
        // 连接有效性检测
        dataSource.setValidationQuery("SELECT SERVER_STATUS()");
        dataSource.setTestOnBorrow(true);       // 申请连接时检测
        dataSource.setTestOnReturn(false);      // 归还连接时检测
        dataSource.setTestWhileIdle(true);      // 空闲时检测
        dataSource.setTimeBetweenEvictionRunsMillis(60000);  // 检测间隔
        dataSource.setMinEvictableIdleTimeMillis(300000);    // 连接保持空闲而不被驱逐的最小时间
        
        // 连接泄漏检测
        dataSource.setRemoveAbandoned(true);     // 开启连接泄漏检测
        dataSource.setRemoveAbandonedTimeout(1800); // 连接泄漏超时时间（秒）
        dataSource.setLogAbandoned(true);        // 记录连接泄漏日志
        
        // 连接池状态监控
        dataSource.setPoolPreparedStatements(true);
        dataSource.setMaxPoolPreparedStatementPerConnectionSize(20);
        
        // 确保maxActive至少为10
        if (dataSource.getMaxActive() < 10) {
            log.info("TDengine数据源的maxActive值过小，设置为默认值50");
            dataSource.setMaxActive(50);
        }
        
        // 为TDengine禁用所有过滤器
        try {
            // 设置为空字符串，表示不使用任何过滤器
            dataSource.setFilters("");
            dataSource.setProxyFilters(null);
        } catch (SQLException e) {
            // 记录异常但继续执行，不影响数据源创建
            log.error("为TDengine数据源禁用过滤器时发生错误: {}", e.getMessage(), e);
        }
        
        // 应用DruidProperties的处理，确保保留特定TDengine配置
        return druidProperties.dataSource(dataSource);
    }

    @Bean
    @ConfigurationProperties("spring.datasource.druid.tdengine-biz")
    public DataSource tdengineBizDataSource(DruidProperties druidProperties)
    {
        DruidDataSource dataSource = DruidDataSourceBuilder.create().build();
        dataSource.setName("TDengineBizDataSource");
        dataSource.setValidationQuery("SELECT SERVER_STATUS()");
        dataSource.setTestOnBorrow(true);
        try {
            dataSource.setFilters("");
            dataSource.setProxyFilters(null);
        } catch (SQLException e) {
            log.error("为TDengineBiz数据源禁用过滤器时发生错误: {}", e.getMessage(), e);
        }
        return druidProperties.dataSource(dataSource);
    }

    @Bean
    @ConfigurationProperties("spring.datasource.druid.tdengine-collector")
    public DataSource tdengineCollectorDataSource(DruidProperties druidProperties)
    {
        DruidDataSource dataSource = DruidDataSourceBuilder.create().build();
        dataSource.setName("TDengineCollectorDataSource");
        dataSource.setValidationQuery("SELECT SERVER_STATUS()");
        dataSource.setTestOnBorrow(true);
        try {
            dataSource.setFilters("");
            dataSource.setProxyFilters(null);
        } catch (SQLException e) {
            log.error("为TDengineCollector数据源禁用过滤器时发生错误: {}", e.getMessage(), e);
        }
        return druidProperties.dataSource(dataSource);
    }

    @Bean(name = "dynamicDataSource")
    @Primary
    public DynamicDataSource dataSource(DataSource masterDataSource)
    {
        Map<Object, Object> targetDataSources = new HashMap<>();
        targetDataSources.put(DataSourceType.MASTER.name(), masterDataSource);
        setDataSource(targetDataSources, DataSourceType.SLAVE.name(), "slaveDataSource");
        setDataSource(targetDataSources, DataSourceType.TDENGINE.name(), "tdengineDataSource");
        return new DynamicDataSource(masterDataSource, targetDataSources);
    }
    
    /**
     * 设置数据源
     * 
     * @param targetDataSources 备选数据源集合
     * @param sourceName 数据源名称
     * @param beanName bean名称
     */
    public void setDataSource(Map<Object, Object> targetDataSources, String sourceName, String beanName)
    {
        try
        {
            DataSource dataSource = SpringUtils.getBean(beanName);
            targetDataSources.put(sourceName, dataSource);
        }
        catch (Exception e)
        {
        }
    }

    /**
     * 去除监控页面底部的广告
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    @Bean
    @ConditionalOnProperty(name = "spring.datasource.druid.statViewServlet.enabled", havingValue = "true")
    public FilterRegistrationBean removeDruidFilterRegistrationBean(DruidStatProperties properties)
    {
        // 获取web监控页面的参数
        DruidStatProperties.StatViewServlet config = properties.getStatViewServlet();
        // 提取common.js的配置路径
        String pattern = config.getUrlPattern() != null ? config.getUrlPattern() : "/druid/*";
        String commonJsPattern = pattern.replaceAll("\\*", "js/common.js");
        final String filePath = "support/http/resources/js/common.js";
        // 创建filter进行过滤
        Filter filter = new Filter()
        {
            @Override
            public void init(javax.servlet.FilterConfig filterConfig) throws ServletException
            {
            }
            @Override
            public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
                    throws IOException, ServletException
            {
                chain.doFilter(request, response);
                // 重置缓冲区，响应头不会被重置
                response.resetBuffer();
                // 获取common.js
                String text = Utils.readFromResource(filePath);
                // 正则替换banner, 除去底部的广告信息
                text = text.replaceAll("<a.*?banner\"></a><br/>", "");
                text = text.replaceAll("powered.*?shrek.wang</a>", "");
                response.getWriter().write(text);
            }
            @Override
            public void destroy()
            {
            }
        };
        FilterRegistrationBean registrationBean = new FilterRegistrationBean();
        registrationBean.setFilter(filter);
        registrationBean.addUrlPatterns(commonJsPattern);
        return registrationBean;
    }
}
