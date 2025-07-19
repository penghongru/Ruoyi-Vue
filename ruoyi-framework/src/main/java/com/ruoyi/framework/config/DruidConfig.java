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
import com.ruoyi.framework.datasource.TDengineDataSource;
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
        
        // 明确设置TDengine的验证查询，避免使用默认的 SELECT 1 FROM DUAL
        dataSource.setValidationQuery("SELECT 1");
        dataSource.setTestOnBorrow(false);  // 禁用获取连接时的验证，避免TDengine语法不兼容
        dataSource.setTestOnReturn(false);  // 禁用归还连接时的验证
        dataSource.setTestWhileIdle(true);  // 仅在空闲时验证
        
        // 连接池配置
        dataSource.setInitialSize(30);
        dataSource.setMinIdle(120);
        dataSource.setMaxActive(900);
        dataSource.setMaxWait(10000);
        
        // 连接检测时间配置
        dataSource.setTimeBetweenEvictionRunsMillis(60000);
        dataSource.setMinEvictableIdleTimeMillis(300000);
        
        // 确保maxActive至少为10
        if (dataSource.getMaxActive() < 10) {
            log.info("TDengine数据源的maxActive值过小，设置为默认值20");
            dataSource.setMaxActive(20);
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
    @ConfigurationProperties("spring.datasource.druid.tdengine-collector")
    @ConditionalOnProperty(prefix = "spring.datasource.druid.tdengine-collector", name = "enabled", havingValue = "true")
    public DataSource tdengineCollectorDataSource(DruidProperties druidProperties)
    {
        TDengineDataSource dataSource = new TDengineDataSource();
        dataSource.setName("TDengineCollectorDataSource");
        
        // TDengine采集数据源优化配置：完全禁用验证，避免连接回收错误
        dataSource.setValidationQuery("SELECT 1");
        dataSource.setValidationQueryTimeout(3);
        dataSource.setTestOnBorrow(false);      // 禁用获取连接时的验证，提升写入性能
        dataSource.setTestOnReturn(false);      // 禁用归还连接时的验证
        dataSource.setTestWhileIdle(false);     // 禁用空闲时验证，避免验证查询错误
        // 禁用连接泄漏检测
        dataSource.setRemoveAbandoned(false);
        dataSource.setLogAbandoned(false);
        // 禁用异步初始化
        dataSource.setAsyncInit(false);
        
        // 采集数据源配置优化（优化写入性能）
        dataSource.setInitialSize(20);           // 初始连接数
        dataSource.setMinIdle(30);              // 最小空闲连接数
        dataSource.setMaxActive(200);           // 最大连接数（写入需要更多连接）
        dataSource.setMaxWait(10000);           // 获取连接等待超时时间
        
        // 连接检测时间配置
        dataSource.setTimeBetweenEvictionRunsMillis(60000);  // 检测间隔
        dataSource.setMinEvictableIdleTimeMillis(300000);    // 连接保持空闲时间
        dataSource.setMaxEvictableIdleTimeMillis(600000);    // 连接最大空闲时间
        
        // 连接泄漏检测
        dataSource.setRemoveAbandoned(true);     // 开启连接泄漏检测
        dataSource.setRemoveAbandonedTimeout(300); // 连接泄漏超时时间（秒）
        dataSource.setLogAbandoned(false);       // 不记录连接泄漏日志，避免性能影响
        
        // 为采集数据源禁用所有过滤器以提升写入性能
        try {
            dataSource.setFilters("");
            dataSource.setProxyFilters(null);
        } catch (SQLException e) {
            log.error("为TDengine采集数据源禁用过滤器时发生错误: {}", e.getMessage(), e);
        }
        
        return druidProperties.dataSource(dataSource);
    }

    @Bean
    @ConfigurationProperties("spring.datasource.druid.tdengine-business")
    @ConditionalOnProperty(prefix = "spring.datasource.druid.tdengine-business", name = "enabled", havingValue = "true")
    public DataSource tdengineBusinessDataSource(DruidProperties druidProperties)
    {
        TDengineDataSource dataSource = new TDengineDataSource();
        dataSource.setName("TDengineBusinessDataSource");
        
        // TDengine业务数据源优化配置：禁用验证，避免连接回收错误
        dataSource.setValidationQuery("SELECT 1");
        dataSource.setValidationQueryTimeout(3);
        dataSource.setTestOnBorrow(false);      // 禁用获取连接时的验证
        dataSource.setTestOnReturn(false);      // 禁用归还连接时的验证
        dataSource.setTestWhileIdle(false);     // 禁用空闲时验证，避免验证查询错误
        // 禁用连接泄漏检测
        dataSource.setRemoveAbandoned(false);
        dataSource.setLogAbandoned(false);
        // 禁用异步初始化
        dataSource.setAsyncInit(false);
        
        // 业务数据源配置优化（优化查询性能）
        dataSource.setInitialSize(10);           // 初始连接数
        dataSource.setMinIdle(15);              // 最小空闲连接数
        dataSource.setMaxActive(100);           // 最大连接数（查询相对较少）
        dataSource.setMaxWait(30000);           // 获取连接等待超时时间（查询可以等待更长时间）
        
        // 连接检测时间配置
        dataSource.setTimeBetweenEvictionRunsMillis(60000);  // 检测间隔
        dataSource.setMinEvictableIdleTimeMillis(300000);    // 连接保持空闲时间
        dataSource.setMaxEvictableIdleTimeMillis(900000);    // 连接最大空闲时间
        
        // 连接泄漏检测
        dataSource.setRemoveAbandoned(true);     // 开启连接泄漏检测
        dataSource.setRemoveAbandonedTimeout(1800); // 连接泄漏超时时间（秒）
        dataSource.setLogAbandoned(true);        // 记录连接泄漏日志（业务查询可以开启）
        
        // 为业务数据源禁用wall过滤器，但可以开启stat监控
        try {
            dataSource.setFilters("stat");  // 启用统计监控
        } catch (SQLException e) {
            log.error("为TDengine业务数据源设置过滤器时发生错误: {}", e.getMessage(), e);
            try {
                dataSource.setFilters("");
                dataSource.setProxyFilters(null);
            } catch (SQLException ex) {
                log.error("禁用TDengine业务数据源过滤器时发生错误: {}", ex.getMessage(), ex);
            }
        }
        
        return druidProperties.dataSource(dataSource);
    }

    /**
     * 为了兼容性，创建 tdengineBizDataSource 别名，指向业务数据源
     */
    @Bean(name = "tdengineBizDataSource")
    @ConditionalOnProperty(prefix = "spring.datasource.druid.tdengine-business", name = "enabled", havingValue = "true")
    public DataSource tdengineBizDataSource() {
        try {
            return SpringUtils.getBean("tdengineBusinessDataSource");
        } catch (Exception e) {
            // 如果业务数据源不可用，使用默认的TDengine数据源
            return SpringUtils.getBean("tdengineDataSource");
        }
    }

    @Bean(name = "dynamicDataSource")
    @Primary
    public DynamicDataSource dataSource(DataSource masterDataSource)
    {
        Map<Object, Object> targetDataSources = new HashMap<>();
        targetDataSources.put(DataSourceType.MASTER.name(), masterDataSource);
        setDataSource(targetDataSources, DataSourceType.SLAVE.name(), "slaveDataSource");
        
        // 设置分离的TDengine数据源
        setDataSource(targetDataSources, "TDENGINE_COLLECTOR", "tdengineCollectorDataSource");
        setDataSource(targetDataSources, "TDENGINE_BUSINESS", "tdengineBusinessDataSource");
        
        // 保留原始的TDengine数据源引用以确保兼容性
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
