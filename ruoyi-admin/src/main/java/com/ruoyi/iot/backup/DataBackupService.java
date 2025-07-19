package com.ruoyi.iot.backup;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.iot.service.IDeviceDataCollectorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 数据备份服务
 * 当缓冲区满时，将数据临时保存到文件，避免数据丢失
 * 定期恢复备份数据到数据库
 * 
 * @author system
 * @date 2025-01-19
 */
@Service
public class DataBackupService {
    
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");
    
    @Resource
    private IDeviceDataCollectorService deviceDataCollectorService;
    
    @Value("${iot.backup.enabled:true}")
    private boolean backupEnabled;
    
    @Value("${iot.backup.directory:/tmp/iot-backup}")
    private String backupDirectory;
    
    @Value("${iot.backup.maxFileSize:10485760}") // 10MB
    private long maxFileSize;
    
    @Value("${iot.backup.maxFiles:100}")
    private int maxFiles;
    
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final AtomicLong fileCounter = new AtomicLong(0);
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
    
    @PostConstruct
    public void init() {
        if (!backupEnabled) {
            LOGGER.info("数据备份服务已禁用");
            return;
        }
        
        try {
            // 创建备份目录
            Path backupPath = Paths.get(backupDirectory);
            if (!Files.exists(backupPath)) {
                Files.createDirectories(backupPath);
                LOGGER.info("创建备份目录: {}", backupDirectory);
            }
            
            // 检查现有备份文件
            checkExistingBackupFiles();
            
            LOGGER.info("数据备份服务已启动，备份目录: {}, 最大文件大小: {}MB, 最大文件数: {}", 
                       backupDirectory, maxFileSize / 1024 / 1024, maxFiles);
                       
        } catch (Exception e) {
            LOGGER.error("初始化数据备份服务失败: {}", e.getMessage(), e);
        }
    }
    
    /**
     * 备份数据到文件
     */
    public boolean backupData(List<BsDeviceData> dataList) {
        if (!backupEnabled || dataList == null || dataList.isEmpty()) {
            return false;
        }
        
        try {
            String timestamp = dateFormat.format(new Date());
            long counter = fileCounter.incrementAndGet();
            String fileName = String.format("backup_%s_%06d.json", timestamp, counter);
            Path filePath = Paths.get(backupDirectory, fileName);
            
            // 写入数据到文件
            try (FileWriter writer = new FileWriter(filePath.toFile())) {
                objectMapper.writeValue(writer, dataList);
            }
            
            LOGGER.info("数据已备份到文件: {}, 数据量: {} 条", fileName, dataList.size());
            
            // 检查文件数量限制
            cleanupOldBackupFiles();
            
            return true;
            
        } catch (Exception e) {
            LOGGER.error("备份数据到文件失败: {}", e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 定期恢复备份数据
     * 每5分钟执行一次
     */
    @Scheduled(fixedRate = 300000)
    public void recoverBackupData() {
        if (!backupEnabled) {
            return;
        }
        
        try {
            Path backupPath = Paths.get(backupDirectory);
            if (!Files.exists(backupPath)) {
                return;
            }
            
            File[] backupFiles = backupPath.toFile().listFiles((dir, name) -> 
                name.startsWith("backup_") && name.endsWith(".json"));
                
            if (backupFiles == null || backupFiles.length == 0) {
                return;
            }
            
            LOGGER.info("开始恢复备份数据，发现 {} 个备份文件", backupFiles.length);
            
            int recoveredFiles = 0;
            int totalRecords = 0;
            
            for (File backupFile : backupFiles) {
                try {
                    List<BsDeviceData> dataList = recoverDataFromFile(backupFile);
                    if (dataList != null && !dataList.isEmpty()) {
                        int insertedCount = deviceDataCollectorService.insertDeviceDataBatch(dataList);
                        if (insertedCount > 0) {
                            totalRecords += insertedCount;
                            recoveredFiles++;
                            
                            // 删除已恢复的备份文件
                            if (backupFile.delete()) {
                                LOGGER.info("已恢复并删除备份文件: {}, 恢复数据: {} 条", 
                                           backupFile.getName(), insertedCount);
                            } else {
                                LOGGER.warn("无法删除已恢复的备份文件: {}", backupFile.getName());
                            }
                        } else {
                            LOGGER.warn("备份文件恢复失败: {}, 数据量: {} 条", 
                                       backupFile.getName(), dataList.size());
                        }
                    }
                } catch (Exception e) {
                    LOGGER.error("恢复备份文件失败: {}, 错误: {}", backupFile.getName(), e.getMessage(), e);
                }
            }
            
            if (recoveredFiles > 0) {
                LOGGER.info("备份数据恢复完成，恢复文件数: {}, 恢复数据总量: {} 条", recoveredFiles, totalRecords);
            }
            
        } catch (Exception e) {
            LOGGER.error("恢复备份数据异常: {}", e.getMessage(), e);
        }
    }
    
    /**
     * 从文件恢复数据
     */
    private List<BsDeviceData> recoverDataFromFile(File backupFile) {
        try (FileReader reader = new FileReader(backupFile)) {
            return objectMapper.readValue(reader, 
                objectMapper.getTypeFactory().constructCollectionType(List.class, BsDeviceData.class));
        } catch (Exception e) {
            LOGGER.error("读取备份文件失败: {}, 错误: {}", backupFile.getName(), e.getMessage());
            return null;
        }
    }
    
    /**
     * 检查现有备份文件
     */
    private void checkExistingBackupFiles() {
        try {
            Path backupPath = Paths.get(backupDirectory);
            File[] existingFiles = backupPath.toFile().listFiles((dir, name) -> 
                name.startsWith("backup_") && name.endsWith(".json"));
                
            if (existingFiles != null && existingFiles.length > 0) {
                LOGGER.info("发现 {} 个现有备份文件，将在下次恢复任务中处理", existingFiles.length);
            }
        } catch (Exception e) {
            LOGGER.warn("检查现有备份文件失败: {}", e.getMessage());
        }
    }
    
    /**
     * 清理过期的备份文件
     */
    private void cleanupOldBackupFiles() {
        try {
            Path backupPath = Paths.get(backupDirectory);
            File[] backupFiles = backupPath.toFile().listFiles((dir, name) -> 
                name.startsWith("backup_") && name.endsWith(".json"));
                
            if (backupFiles != null && backupFiles.length > maxFiles) {
                // 按修改时间排序，删除最旧的文件
                java.util.Arrays.sort(backupFiles, (a, b) -> 
                    Long.compare(a.lastModified(), b.lastModified()));
                    
                int filesToDelete = backupFiles.length - maxFiles;
                for (int i = 0; i < filesToDelete; i++) {
                    if (backupFiles[i].delete()) {
                        LOGGER.info("删除过期备份文件: {}", backupFiles[i].getName());
                    }
                }
            }
        } catch (Exception e) {
            LOGGER.warn("清理过期备份文件失败: {}", e.getMessage());
        }
    }
    
    /**
     * 获取备份状态信息
     */
    public String getBackupStatus() {
        if (!backupEnabled) {
            return "备份服务已禁用";
        }
        
        try {
            Path backupPath = Paths.get(backupDirectory);
            if (!Files.exists(backupPath)) {
                return "备份目录不存在";
            }
            
            File[] backupFiles = backupPath.toFile().listFiles((dir, name) -> 
                name.startsWith("backup_") && name.endsWith(".json"));
                
            int fileCount = backupFiles != null ? backupFiles.length : 0;
            long totalSize = 0;
            
            if (backupFiles != null) {
                for (File file : backupFiles) {
                    totalSize += file.length();
                }
            }
            
            return String.format("备份文件数: %d, 总大小: %.2fMB, 备份目录: %s", 
                                fileCount, totalSize / 1024.0 / 1024.0, backupDirectory);
                                
        } catch (Exception e) {
            return "获取备份状态失败: " + e.getMessage();
        }
    }
}
