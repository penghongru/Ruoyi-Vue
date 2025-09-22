-- MySQL dump 10.13  Distrib 5.7.44, for Win64 (x86_64)
--
-- Host: localhost    Database: hazardous-waste
-- ------------------------------------------------------
-- Server version	5.7.44-log

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `hazardous-waste`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `hazardous-waste` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `hazardous-waste`;

--
-- Table structure for table `gen_table`
--

DROP TABLE IF EXISTS `gen_table`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `gen_table` (
  `table_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_name` varchar(200) DEFAULT '' COMMENT '表名称',
  `table_comment` varchar(500) DEFAULT '' COMMENT '表描述',
  `sub_table_name` varchar(64) DEFAULT NULL COMMENT '关联子表的表名',
  `sub_table_fk_name` varchar(64) DEFAULT NULL COMMENT '子表关联的外键名',
  `class_name` varchar(100) DEFAULT '' COMMENT '实体类名称',
  `tpl_category` varchar(200) DEFAULT 'crud' COMMENT '使用的模板（crud单表操作 tree树表操作）',
  `tpl_web_type` varchar(30) DEFAULT '' COMMENT '前端模板类型（element-ui模版 element-plus模版）',
  `package_name` varchar(100) DEFAULT NULL COMMENT '生成包路径',
  `module_name` varchar(30) DEFAULT NULL COMMENT '生成模块名',
  `business_name` varchar(30) DEFAULT NULL COMMENT '生成业务名',
  `function_name` varchar(50) DEFAULT NULL COMMENT '生成功能名',
  `function_author` varchar(50) DEFAULT NULL COMMENT '生成功能作者',
  `gen_type` char(1) DEFAULT '0' COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
  `gen_path` varchar(200) DEFAULT '/' COMMENT '生成路径（不填默认项目路径）',
  `options` varchar(1000) DEFAULT NULL COMMENT '其它生成选项',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`table_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='代码生成业务表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `gen_table`
--

LOCK TABLES `gen_table` WRITE;
/*!40000 ALTER TABLE `gen_table` DISABLE KEYS */;
/*!40000 ALTER TABLE `gen_table` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `gen_table_column`
--

DROP TABLE IF EXISTS `gen_table_column`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `gen_table_column` (
  `column_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_id` bigint(20) DEFAULT NULL COMMENT '归属表编号',
  `column_name` varchar(200) DEFAULT NULL COMMENT '列名称',
  `column_comment` varchar(500) DEFAULT NULL COMMENT '列描述',
  `column_type` varchar(100) DEFAULT NULL COMMENT '列类型',
  `java_type` varchar(500) DEFAULT NULL COMMENT 'JAVA类型',
  `java_field` varchar(200) DEFAULT NULL COMMENT 'JAVA字段名',
  `is_pk` char(1) DEFAULT NULL COMMENT '是否主键（1是）',
  `is_increment` char(1) DEFAULT NULL COMMENT '是否自增（1是）',
  `is_required` char(1) DEFAULT NULL COMMENT '是否必填（1是）',
  `is_insert` char(1) DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `is_edit` char(1) DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `is_list` char(1) DEFAULT NULL COMMENT '是否列表字段（1是）',
  `is_query` char(1) DEFAULT NULL COMMENT '是否查询字段（1是）',
  `query_type` varchar(200) DEFAULT 'EQ' COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `html_type` varchar(200) DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `dict_type` varchar(200) DEFAULT '' COMMENT '字典类型',
  `sort` int(11) DEFAULT NULL COMMENT '排序',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`column_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='代码生成业务表字段';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `gen_table_column`
--

LOCK TABLES `gen_table_column` WRITE;
/*!40000 ALTER TABLE `gen_table_column` DISABLE KEYS */;
/*!40000 ALTER TABLE `gen_table_column` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `hw_outbound_record`
--

DROP TABLE IF EXISTS `hw_outbound_record`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `hw_outbound_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_config_id` bigint(20) DEFAULT NULL COMMENT '平台id',
  `record_id` bigint(20) NOT NULL COMMENT '入库记录id',
  `waste_id` bigint(20) NOT NULL COMMENT '危废编号',
  `waste_name` varchar(64) NOT NULL COMMENT '危废名称',
  `storage_id` bigint(20) NOT NULL COMMENT '贮存设备编号',
  `storage_name` varchar(64) NOT NULL COMMENT '贮存设备名称',
  `waste_source_id` bigint(20) DEFAULT NULL COMMENT '产废源编号',
  `waste_source_name` varchar(64) DEFAULT NULL COMMENT '产废源名称',
  `generate_date` datetime NOT NULL COMMENT '产生时间',
  `print_type` varchar(64) DEFAULT NULL COMMENT '标签打印配置',
  `type` varchar(64) DEFAULT NULL COMMENT '入库类型: 0-立即入库;1-稍后入库',
  `unit` varchar(64) NOT NULL COMMENT '单位',
  `weight` double NOT NULL COMMENT '重量',
  `deal_method` varchar(64) DEFAULT NULL COMMENT '处置方式',
  `outbound_target` varchar(2048) DEFAULT '' COMMENT '出库去向信息',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='出库记录表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hw_outbound_record`
--

LOCK TABLES `hw_outbound_record` WRITE;
/*!40000 ALTER TABLE `hw_outbound_record` DISABLE KEYS */;
/*!40000 ALTER TABLE `hw_outbound_record` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `hw_platform_config`
--

DROP TABLE IF EXISTS `hw_platform_config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `hw_platform_config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `user_id` varchar(1024) DEFAULT NULL COMMENT '用户id,逗号分隔',
  `flag` varchar(64) DEFAULT '' COMMENT '平台标识',
  `content` varchar(2048) DEFAULT '' COMMENT '平台配置信息',
  `def_flag` varchar(64) DEFAULT '' COMMENT '当前使用平台',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='平台配置表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hw_platform_config`
--

LOCK TABLES `hw_platform_config` WRITE;
/*!40000 ALTER TABLE `hw_platform_config` DISABLE KEYS */;
INSERT INTO `hw_platform_config` VALUES (5,'1,4','浙江','{\"tpOpenId\":\"gm1504c49ukaoo2a19adut0vxyspe91s\",\"enterprise\":\"温州弗迪电池有限公司\",\"bciName\":\"温州弗迪电池有限公司\",\"tpwUserName\":\"WZfd2024\",\"bciOpenId\":\"tjmggjnnlvd326ziuz5wsr6zjq06b2f5\"}','温州弗迪电池有限公司','admin','2025-03-29 16:32:47','admin','2025-03-29 16:32:47');
/*!40000 ALTER TABLE `hw_platform_config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `hw_storage`
--

DROP TABLE IF EXISTS `hw_storage`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `hw_storage` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_config_id` bigint(20) DEFAULT NULL COMMENT '平台id',
  `platform_id` varchar(64) DEFAULT '' COMMENT '贮存标识-浙江,江西,湖南,安徽平台',
  `storageName` varchar(64) DEFAULT '' COMMENT '设施名称-广东,浙江,江西,湖南,安徽平台',
  `storageType` varchar(64) DEFAULT '' COMMENT '设施类型-浙江,江西,湖南,安徽平台',
  `personLiable` varchar(64) DEFAULT '' COMMENT '负责人-江西,湖南,安徽平台',
  `telephone` varchar(64) DEFAULT '' COMMENT '负责人电话-江西,湖南,安徽平台',
  `facilityCode` varchar(64) DEFAULT '' COMMENT '设施编码-广东,浙江,江西,湖南,安徽平台',
  `capacity` varchar(64) DEFAULT '' COMMENT '贮存能力-江西,湖南,安徽平台',
  `capacityUnit` varchar(64) DEFAULT '' COMMENT '贮存能力单位-江西,湖南,安徽平台',
  `size` varchar(64) DEFAULT '' COMMENT '设施大小-江西,湖南,安徽平台',
  `sizeUnit` varchar(64) DEFAULT '' COMMENT '设施大小单位-江西,湖南,安徽平台',
  `ability` varchar(64) DEFAULT '' COMMENT '能力-广东平台',
  `big_deal_method` varchar(64) DEFAULT '' COMMENT '处置方式大类-广东平台',
  `little_deal_method` varchar(64) DEFAULT '' COMMENT '处置方式小类-广东平台',
  `flag` varchar(64) DEFAULT '' COMMENT '平台标识',
  `platform_info` varchar(512) DEFAULT '' COMMENT '平台数据',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='贮存表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hw_storage`
--

LOCK TABLES `hw_storage` WRITE;
/*!40000 ALTER TABLE `hw_storage` DISABLE KEYS */;
INSERT INTO `hw_storage` VALUES (2,5,'1025875','危险废物贮存场','1','','','TS002','','','','','','','','浙江','{\"id\":1025875,\"wpsSsbm\":\"TS002\",\"wpsSsmc\":\"危险废物贮存场\",\"wpsZcsslx\":\"1\"}','',NULL,'',NULL);
/*!40000 ALTER TABLE `hw_storage` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `hw_warehouse_record`
--

DROP TABLE IF EXISTS `hw_warehouse_record`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `hw_warehouse_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_config_id` bigint(20) DEFAULT NULL COMMENT '平台id',
  `waste_id` bigint(20) NOT NULL COMMENT '危废编号',
  `waste_name` varchar(64) NOT NULL COMMENT '危废名称',
  `storage_id` bigint(20) NOT NULL COMMENT '贮存设备编号',
  `storage_name` varchar(64) NOT NULL COMMENT '贮存设备名称',
  `waste_source_id` bigint(20) NOT NULL DEFAULT '-1' COMMENT '产废源编号',
  `waste_source_name` varchar(64) NOT NULL DEFAULT '-' COMMENT '产废源名称',
  `generate_date` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '产生时间',
  `print_type` varchar(64) NOT NULL COMMENT '标签打印配置',
  `type` varchar(64) NOT NULL COMMENT '入库类型: 0-立即入库;1-稍后入库',
  `status` varchar(64) NOT NULL COMMENT '状态',
  `unit` varchar(64) NOT NULL COMMENT '单位',
  `weight` double NOT NULL COMMENT '重量',
  `upload_info` varchar(2048) DEFAULT NULL COMMENT '上报信息',
  `dept_part_id` varchar(64) DEFAULT NULL COMMENT '台账部门id-浙江平台',
  `package_count` int(11) DEFAULT '0' COMMENT '包装数量',
  `remark` varchar(512) DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='入库记录表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hw_warehouse_record`
--

LOCK TABLES `hw_warehouse_record` WRITE;
/*!40000 ALTER TABLE `hw_warehouse_record` DISABLE KEYS */;
INSERT INTO `hw_warehouse_record` VALUES (11,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',227,'检测车间','2025-03-29 16:33:56','0','0','1','吨',0,'{\"id\":7325753,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241743237231666633\",\"wlprProduce\":0.0,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"SS\",\"wlprScssbm\":\"MF0003\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-03-29 16:33:51\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-03-29 16:33:51\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250329001\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241743237232140157\",\"wlerEntry\":0.000000,\"wlerEntryTime\":\"2025-03-29 16:33:52\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"吴文骏\",\"wlerZcjbr\":\"成丹\",\"wlerStatus\":1,\"wlerShape\":\"SS\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-03-29 16:33:52\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250329001\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"b5f078d47b4c49e5aa08c8adc7bfd72d\",\"wlerBqgjsxm\":\"GFB0B7B2B1B0BBB2B6B1B1B7B0B1B1B2B2B2B2B2B382\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GFB0B7B2B1B0BBB2B6B1B1B7B0B1B1B2B2B2B2B2B382\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-03-29 16:33:57','温州弗迪电池有限公司','2025-03-29 16:33:57'),(12,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',228,'叠装车间','2025-03-29 16:35:50','0','0','1','吨',0,'{\"id\":7325762,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241743237345165351\",\"wlprProduce\":0.0,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"SS\",\"wlprScssbm\":\"MF0002\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-03-29 16:35:45\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-03-29 16:35:45\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250329002\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241743237345661396\",\"wlerEntry\":0.000000,\"wlerEntryTime\":\"2025-03-29 16:35:45\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"吴文骏\",\"wlerZcjbr\":\"成丹\",\"wlerStatus\":1,\"wlerShape\":\"SS\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-03-29 16:35:45\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250329002\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"c6b0290d196945d9b71780246438f168\",\"wlerBqgjsxm\":\"GF2F282D2E2F242D292E2829282E2E2D2D2D2D2D2C1D\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF2F282D2E2F242D292E2829282E2E2D2D2D2D2D2C1D\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-03-29 16:35:50','温州弗迪电池有限公司','2025-03-29 16:35:50'),(13,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',231,'制片车间','2025-04-02 15:50:25','0','0','1','吨',0.009,'{\"id\":7374283,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241743580220760656\",\"wlprProduce\":0.009,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"SS\",\"wlprScssbm\":\"MF0001\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-04-02 15:50:20\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-04-02 15:50:20\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250402001\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241743580221304695\",\"wlerEntry\":0.009000,\"wlerEntryTime\":\"2025-04-02 15:50:21\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"吴文骏\",\"wlerZcjbr\":\"成丹\",\"wlerStatus\":1,\"wlerShape\":\"SS\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-04-02 15:50:21\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250402001\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"937d1b077562493ea851b0637806b268\",\"wlerBqgjsxm\":\"GF737471757173717274717370727271717171717341\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF737471757173717274717370727271717171717341\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-04-02 15:50:26','温州弗迪电池有限公司','2025-04-02 15:50:26'),(14,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',227,'检测车间','2025-04-26 14:24:18','0','0','1','吨',0,'{\"id\":7652596,\"wlpgId\":2025047,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241745648654275454\",\"wlprProduce\":0.0,\"wlprJldw\":1,\"wlprBcode\":\"HW06\",\"wlprScode\":\"900-404-06\",\"wlprName\":\"废电解液\",\"wlprShape\":\"SS\",\"wlprScssbm\":\"MF0003\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-04-26 14:24:14\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-04-26 14:24:14\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9004040620250426001\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241745648654924437\",\"wlerEntry\":0.000000,\"wlerEntryTime\":\"2025-04-26 14:24:14\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"吴文骏\",\"wlerZcjbr\":\"成丹\",\"wlerStatus\":1,\"wlerShape\":\"SS\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-04-26 14:24:14\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9004040620250426001\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"a23187256a83451e930ef775a93c3f07\",\"wlerBqgjsxm\":\"GF484F4A4E484C4A48484E4B4F49494A4A4A4A4A4B7A\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF484F4A4E484C4A48484E4B4F49494A4A4A4A4A4B7A\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-04-26 14:24:18','温州弗迪电池有限公司','2025-04-26 14:24:18'),(15,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',227,'检测车间','2025-07-11 13:28:03','0','0','1','吨',0.018,'{\"id\":8527460,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241752211687094556\",\"wlprProduce\":0.018,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"SS\",\"wlprScssbm\":\"MF0003\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-11 13:28:07\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-11 13:28:07\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250711001\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241752211687831996\",\"wlerEntry\":0.018000,\"wlerEntryTime\":\"2025-07-11 13:28:07\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"吴文骏\",\"wlerZcjbr\":\"成丹\",\"wlerStatus\":1,\"wlerShape\":\"SS\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-11 13:28:07\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250711001\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"d589c8d4b6704155ae4b3e9ce3af13d2\",\"wlerBqgjsxm\":\"GFD1D6D3D4D2D2D3D2D1DBD3DBD0D0D3D3D3D3D3D2E3\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GFD1D6D3D4D2D2D3D2D1DBD3DBD0D0D3D3D3D3D3D2E3\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-11 13:28:03','温州弗迪电池有限公司','2025-07-11 13:28:03'),(16,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',231,'制片车间','2025-07-18 09:53:42','0','0','1','吨',0.253,'{\"id\":8605014,\"wlpgId\":2025046,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241752803625391029\",\"wlprProduce\":0.253,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"772-006-49\",\"wlprName\":\"蒸馏残渣\",\"wlprShape\":\"SS\",\"wlprScssbm\":\"MF0001\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-18 09:53:45\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-18 09:53:45\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G7720064920250718001\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241752803626038378\",\"wlerEntry\":0.253000,\"wlerEntryTime\":\"2025-07-18 09:53:46\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"吴文骏\",\"wlerZcjbr\":\"成丹\",\"wlerStatus\":1,\"wlerShape\":\"SS\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-18 09:53:46\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G7720064920250718001\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"f9f21c2154a64ce58cb5288ee2df5108\",\"wlerBqgjsxm\":\"GF696E6B6C6A636B626E686F6D68686B6B6B6B6B6A5B\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF696E6B6C6A636B626E686F6D68686B6B6B6B6B6A5B\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-18 09:53:43','温州弗迪电池有限公司','2025-07-18 09:53:43'),(18,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',231,'制片车间','2025-07-23 14:36:05','0','0','1','吨',0.153,'{\"id\":8664221,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241753252567791184\",\"wlprProduce\":0.153,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"S\",\"wlprScssbm\":\"MF0001\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-23 14:36:07\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-23 14:36:07\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250723001\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241753252569877111\",\"wlerEntry\":0.153000,\"wlerEntryTime\":\"2025-07-23 14:36:09\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"刘飞鹏\",\"wlerZcjbr\":\"王拓\",\"wlerStatus\":1,\"wlerShape\":\"S\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-23 14:36:09\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250723001\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"dc64d2f440fc4473b1feb77f1029522c\",\"wlerBqgjsxm\":\"GF8780858287868587868384858686858585858584B5\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF8780858287868587868384858686858585858584B5\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-23 14:36:05','温州弗迪电池有限公司','2025-07-23 14:36:05'),(19,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',231,'制片车间','2025-07-23 14:39:00','0','0','1','吨',0.176,'{\"id\":8664279,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241753252741096395\",\"wlprProduce\":0.176,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"S\",\"wlprScssbm\":\"MF0001\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-23 14:39:01\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-23 14:39:01\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250723002\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241753252742951363\",\"wlerEntry\":0.176000,\"wlerEntryTime\":\"2025-07-23 14:39:02\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"刘飞鹏\",\"wlerZcjbr\":\"王拓\",\"wlerStatus\":1,\"wlerShape\":\"S\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-23 14:39:02\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250723002\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"8a2846c5c8fa41a38b50bc30d7bfc576\",\"wlerBqgjsxm\":\"GF6661646366676466676D6467676764646464646554\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF6661646366676466676D6467676764646464646554\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-23 14:39:01','温州弗迪电池有限公司','2025-07-23 14:39:01'),(20,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',231,'制片车间','2025-07-23 14:41:37','0','0','1','吨',0.134,'{\"id\":8664342,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241753252898172677\",\"wlprProduce\":0.134,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"S\",\"wlprScssbm\":\"MF0001\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-23 14:41:38\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-23 14:41:38\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250723003\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241753252899834549\",\"wlerEntry\":0.134000,\"wlerEntryTime\":\"2025-07-23 14:41:39\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"刘飞鹏\",\"wlerZcjbr\":\"王拓\",\"wlerStatus\":1,\"wlerShape\":\"S\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-23 14:41:39\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250723003\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"5ebc3ef2c915491aa9a347e76cb53318\",\"wlerBqgjsxm\":\"GFC8CFCACDC8C9CAC8CECBCECAC9C9CACACACACACBFA\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GFC8CFCACDC8C9CAC8CECBCECAC9C9CACACACACACBFA\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-23 14:41:38','温州弗迪电池有限公司','2025-07-23 14:41:38'),(21,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',231,'制片车间','2025-07-23 14:44:06','0','0','1','吨',0.108,'{\"id\":8664382,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241753253047461031\",\"wlprProduce\":0.108,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"S\",\"wlprScssbm\":\"MF0001\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-23 14:44:07\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-23 14:44:07\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250723004\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241753253048961557\",\"wlerEntry\":0.108000,\"wlerEntryTime\":\"2025-07-23 14:44:08\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"刘飞鹏\",\"wlerZcjbr\":\"王拓\",\"wlerStatus\":1,\"wlerShape\":\"S\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-23 14:44:08\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250723004\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"8b28976db78643cf821c448a9569fec2\",\"wlerBqgjsxm\":\"GF45424740454447454343474E444447474747474677\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF45424740454447454343474E444447474747474677\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-23 14:44:07','温州弗迪电池有限公司','2025-07-23 14:44:07'),(22,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',231,'制片车间','2025-07-23 14:46:44','0','0','1','吨',0.156,'{\"id\":8664441,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241753253205535455\",\"wlprProduce\":0.156,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"S\",\"wlprScssbm\":\"MF0001\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-23 14:46:45\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-23 14:46:45\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250723005\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241753253207139295\",\"wlerEntry\":0.156000,\"wlerEntryTime\":\"2025-07-23 14:46:47\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"刘飞鹏\",\"wlerZcjbr\":\"王拓\",\"wlerStatus\":1,\"wlerShape\":\"S\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-23 14:46:47\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250723005\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"b36de6cb67bf4433b1e8b78b71ea636a\",\"wlerBqgjsxm\":\"GFAFA8ADAAAFAEADAFA9ABA9AAAEAEADADADADADAC9D\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GFAFA8ADAAAFAEADAFA9ABA9AAAEAEADADADADADAC9D\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-23 14:46:45','温州弗迪电池有限公司','2025-07-23 14:46:45'),(23,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',231,'制片车间','2025-07-23 14:48:50','0','0','1','吨',0.08,'{\"id\":8664470,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241753253331296462\",\"wlprProduce\":0.08,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"S\",\"wlprScssbm\":\"MF0001\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-23 14:48:51\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-23 14:48:51\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250723006\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241753253333370364\",\"wlerEntry\":0.080000,\"wlerEntryTime\":\"2025-07-23 14:48:53\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"刘飞鹏\",\"wlerZcjbr\":\"王拓\",\"wlerStatus\":1,\"wlerShape\":\"S\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-23 14:48:53\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250723006\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"68d6daa831ed4a85aa35c4964147654a\",\"wlerBqgjsxm\":\"GFCCCBCEC9CCCDCECCCAC6CBCDCDCDCECECECECECFFE\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GFCCCBCEC9CCCDCECCCAC6CBCDCDCDCECECECECECFFE\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-23 14:48:50','温州弗迪电池有限公司','2025-07-23 14:48:50'),(24,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',231,'制片车间','2025-07-23 14:52:23','0','0','1','吨',0.157,'{\"id\":8664536,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241753253544356816\",\"wlprProduce\":0.157,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"S\",\"wlprScssbm\":\"MF0001\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-23 14:52:24\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-23 14:52:24\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250723007\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241753253546425011\",\"wlerEntry\":0.157000,\"wlerEntryTime\":\"2025-07-23 14:52:26\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"刘飞鹏\",\"wlerZcjbr\":\"王拓\",\"wlerStatus\":1,\"wlerShape\":\"S\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-23 14:52:26\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250723007\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"579fb5e608dd41578264b928a39d834f\",\"wlerBqgjsxm\":\"GF7C7B7E797C7D7E7C7B7C7C787D7D7E7E7E7E7E7F4E\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF7C7B7E797C7D7E7C7B7C7C787D7D7E7E7E7E7E7F4E\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-23 14:52:24','温州弗迪电池有限公司','2025-07-23 14:52:24'),(25,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',231,'制片车间','2025-07-23 14:56:39','0','0','1','吨',0.113,'{\"id\":8664609,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241753253800413806\",\"wlprProduce\":0.113,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"S\",\"wlprScssbm\":\"MF0001\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-23 14:56:40\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-23 14:56:40\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250723008\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241753253802162309\",\"wlerEntry\":0.113000,\"wlerEntryTime\":\"2025-07-23 14:56:42\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"刘飞鹏\",\"wlerZcjbr\":\"王拓\",\"wlerStatus\":1,\"wlerShape\":\"S\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-23 14:56:42\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250723008\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"718416776859466f85da638b9e5179fb\",\"wlerBqgjsxm\":\"GF8A8D888F8A8B888A8D8E8C8A8B8B888888888889B8\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF8A8D888F8A8B888A8D8E8C8A8B8B888888888889B8\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-23 14:56:40','温州弗迪电池有限公司','2025-07-23 14:56:40'),(26,5,44,'沾染危化品的废弃物',2,'危险废物贮存场',231,'制片车间','2025-07-23 14:58:17','0','0','1','吨',0.135,'{\"id\":8664634,\"wlpgId\":2025055,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241753253897626714\",\"wlprProduce\":0.135,\"wlprJldw\":1,\"wlprBcode\":\"HW49\",\"wlprScode\":\"900-041-49\",\"wlprName\":\"沾染危化品的废弃物\",\"wlprShape\":\"S\",\"wlprScssbm\":\"MF0001\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-23 14:58:17\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-23 14:58:17\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9000414920250723009\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241753253899361364\",\"wlerEntry\":0.135000,\"wlerEntryTime\":\"2025-07-23 14:58:19\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"刘飞鹏\",\"wlerZcjbr\":\"王拓\",\"wlerStatus\":1,\"wlerShape\":\"S\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-23 14:58:19\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9000414920250723009\",\"wlerComponents\":\"沾染危化品的废弃物\",\"wlerHarmfulIngredient\":\"乙醇、石墨、导电剂、粘合剂等\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"6acb0bdf96754938bc27c3e44e2724a4\",\"wlerBqgjsxm\":\"GFF8FFFAFDF8F9FAF8FFF2FBF3F9F9FAFAFAFAFAFBCA\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GFF8FFFAFDF8F9FAF8FFF2FBF3F9F9FAFAFAFAFAFBCA\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-23 14:58:17','温州弗迪电池有限公司','2025-07-23 14:58:17'),(27,5,34,'废电解液',2,'危险废物贮存场',228,'叠装车间','2025-07-24 08:49:13','0','0','1','吨',1.231,'{\"id\":8670026,\"wlpgId\":2025047,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241753318157246902\",\"wlprProduce\":1.231,\"wlprJldw\":1,\"wlprBcode\":\"HW06\",\"wlprScode\":\"900-404-06\",\"wlprName\":\"废电解液\",\"wlprShape\":\"L\",\"wlprScssbm\":\"MF0002\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-24 08:49:17\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-24 08:49:17\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9004040620250724001\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241753318158974079\",\"wlerEntry\":1.231000,\"wlerEntryTime\":\"2025-07-24 08:49:18\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"刘飞鹏\",\"wlerZcjbr\":\"王拓\",\"wlerStatus\":1,\"wlerShape\":\"L\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-24 08:49:18\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9004040620250724001\",\"wlerComponents\":\"废电解液\",\"wlerHarmfulIngredient\":\"废电解液\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"8157ae777b9a4e50b9d30cced3a5f525\",\"wlerBqgjsxm\":\"GF969194939690949C909D959D9797949494949495A4\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF969194939690949C909D959D9797949494949495A4\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-24 08:49:13','温州弗迪电池有限公司','2025-07-24 08:49:13'),(28,5,34,'废电解液',2,'危险废物贮存场',230,'叠装车间','2025-07-24 08:55:38','0','0','1','吨',1.126,'{\"id\":8670196,\"wlpgId\":2025047,\"bciId\":480302,\"wpiId\":652443,\"wlprBatchCode\":\"HWCS03241753318540237834\",\"wlprProduce\":1.126,\"wlprJldw\":1,\"wlprBcode\":\"HW06\",\"wlprScode\":\"900-404-06\",\"wlprName\":\"废电解液\",\"wlprShape\":\"L\",\"wlprScssbm\":\"MF0002\",\"wlprRqbzbm\":\"TS002\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"刘伟\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-07-24 08:55:40\",\"wlprCreator\":\"温州弗迪电池有限公司\",\"wlprCreateTime\":\"2025-07-24 08:55:40\",\"wlprNumberCode\":\"91330324MAC5UL9Q4G9004040620250724002\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK03241753318542052303\",\"wlerEntry\":1.126000,\"wlerEntryTime\":\"2025-07-24 08:55:42\",\"wlerZcssbm\":\"TS002\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"刘飞鹏\",\"wlerZcjbr\":\"王拓\",\"wlerStatus\":1,\"wlerShape\":\"L\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-07-24 08:55:42\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330324MAC5UL9Q4G9004040620250724002\",\"wlerComponents\":\"废电解液\",\"wlerHarmfulIngredient\":\"废电解液\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"6fe686ff067147da835f784fc1946ea4\",\"wlerBqgjsxm\":\"GFBEB9BCBBBEB8BCB4B9B9B8BEBFBFBCBCBCBCBCBE8C\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GFBEB9BCBBBEB8BCB4B9B9B8BEBFBFBCBCBCBCBCBE8C\\\"}\",\"wlerType\":1}',NULL,0,NULL,'温州弗迪电池有限公司','2025-07-24 08:55:38','温州弗迪电池有限公司','2025-07-24 08:55:38');
/*!40000 ALTER TABLE `hw_warehouse_record` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `hw_waste`
--

DROP TABLE IF EXISTS `hw_waste`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `hw_waste` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_config_id` bigint(20) DEFAULT NULL COMMENT '平台id',
  `platform_id` varchar(64) DEFAULT '' COMMENT '产废设施id-江西,湖南,安徽平台',
  `name` varchar(128) DEFAULT '' COMMENT '名称',
  `big_no` varchar(128) DEFAULT '' COMMENT '大类编码',
  `little_no` varchar(128) DEFAULT '' COMMENT '小类编码',
  `dangerous` varchar(512) DEFAULT '' COMMENT '有害物质名称',
  `danger_feature` varchar(128) DEFAULT '' COMMENT '危险特性',
  `plan_id` varchar(128) DEFAULT '' COMMENT '计划id-浙江平台',
  `ledger_id` varchar(128) DEFAULT '' COMMENT '台账汇总id-浙江平台',
  `pattern` varchar(128) DEFAULT '' COMMENT '物理形态-广东,江西,湖南,安徽平台',
  `type` varchar(64) DEFAULT '' COMMENT '危废类型-江西,湖南,安徽平台',
  `unit` varchar(64) DEFAULT '' COMMENT '计量单位-江西,湖南,安徽平台',
  `main_components` varchar(256) DEFAULT '' COMMENT '主要成分-江西,湖南,安徽平台',
  `danger_situation` varchar(64) DEFAULT '' COMMENT '危险情况-江西,湖南,安徽平台',
  `emergency_measure` varchar(64) DEFAULT '' COMMENT '注意事项-江西,湖南,安徽平台',
  `production_no` varchar(64) DEFAULT NULL COMMENT '产生设施编码',
  `production_name` varchar(64) DEFAULT NULL COMMENT '产生设施名称',
  `container_no` varchar(64) DEFAULT NULL COMMENT '容器编码',
  `container_type` varchar(64) DEFAULT '' COMMENT '容器类型-江西,湖南,安徽平台',
  `container_material` varchar(64) DEFAULT '' COMMENT '容器材质-江西,湖南,安徽平台',
  `container_size` varchar(64) DEFAULT '' COMMENT '容器容量-江西,湖南,安徽平台',
  `flag` varchar(64) DEFAULT '' COMMENT '平台标识',
  `platform_info` varchar(2048) DEFAULT '' COMMENT '平台数据',
  `available` varchar(64) DEFAULT NULL COMMENT '是否可用',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=48 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='危废表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hw_waste`
--

LOCK TABLES `hw_waste` WRITE;
/*!40000 ALTER TABLE `hw_waste` DISABLE KEYS */;
INSERT INTO `hw_waste` VALUES (34,5,'','废电解液','HW06','900-404-06','废电解液','T,I','652443','2025047','L','11','','废电解液','','废电解液',NULL,NULL,NULL,'2','2','4','浙江','{\"id\":3554946,\"wpiId\":652443,\"wlpgId\":2025047,\"wpdType\":11,\"wpdBcode\":\"HW06\",\"wpdScode\":\"900-404-06\",\"wpdName\":\"废电解液\",\"wpdHarmful\":\"废电解液\",\"wpdFeature\":\"T,I\"}','Y','',NULL,'温州弗迪电池有限公司','2025-07-23 09:58:46'),(35,5,'','含油废滤料','HW08','900-249-08','废矿物油','T,I','652443','2025048','','11','','','','',NULL,NULL,NULL,'','','','浙江','{\"id\":3554947,\"wpiId\":652443,\"wlpgId\":2025048,\"wpdType\":11,\"wpdBcode\":\"HW08\",\"wpdScode\":\"900-249-08\",\"wpdName\":\"含油废滤料\",\"wpdHarmful\":\"废矿物油\",\"wpdFeature\":\"T,I\"}',NULL,'',NULL,'',NULL),(36,5,'','废油桶','HW08','900-249-08','废矿物油','T,I','652443','2025045','','11','','','','',NULL,NULL,NULL,'','','','浙江','{\"id\":3554948,\"wpiId\":652443,\"wlpgId\":2025045,\"wpdType\":11,\"wpdBcode\":\"HW08\",\"wpdScode\":\"900-249-08\",\"wpdName\":\"废油桶\",\"wpdHarmful\":\"废矿物油\",\"wpdFeature\":\"T,I\"}',NULL,'',NULL,'',NULL),(37,5,'','废润滑油,废机油','HW08','900-249-08','废矿物油','T,I','652443','2025049','L','11','','废矿物油','','废矿物油',NULL,NULL,NULL,'2','1','9','浙江','{\"id\":3554949,\"wpiId\":652443,\"wlpgId\":2025049,\"wpdType\":11,\"wpdBcode\":\"HW08\",\"wpdScode\":\"900-249-08\",\"wpdName\":\"废润滑油,废机油\",\"wpdHarmful\":\"废矿物油\",\"wpdFeature\":\"T,I\"}','Y','',NULL,'温州弗迪电池有限公司','2025-04-22 18:39:29'),(38,5,'','石墨污泥','HW49','772-006-49','石墨','In,T','652443','2025050','','11','','','','',NULL,NULL,NULL,'','','','浙江','{\"id\":3554950,\"wpiId\":652443,\"wlpgId\":2025050,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"772-006-49\",\"wpdName\":\"石墨污泥\",\"wpdHarmful\":\"石墨\",\"wpdFeature\":\"In,T\"}',NULL,'',NULL,'',NULL),(39,5,'','蒸馏残渣','HW49','772-006-49','残留有机物','In,T','652443','2025046','L','11','','残留有机物','','残留有机物',NULL,NULL,NULL,'2','2','4','浙江','{\"id\":3554951,\"wpiId\":652443,\"wlpgId\":2025046,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"772-006-49\",\"wpdName\":\"蒸馏残渣\",\"wpdHarmful\":\"残留有机物\",\"wpdFeature\":\"In,T\"}',NULL,'',NULL,'温州弗迪电池有限公司','2025-07-23 09:58:57'),(40,5,'','废沸石','HW49','900-039-49','有机废气','T','652443','2025051','','11','','','','',NULL,NULL,NULL,'','','','浙江','{\"id\":3554952,\"wpiId\":652443,\"wlpgId\":2025051,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-039-49\",\"wpdName\":\"废沸石\",\"wpdHarmful\":\"有机废气\",\"wpdFeature\":\"T\"}',NULL,'',NULL,'',NULL),(41,5,'','废周转桶','HW49','900-041-49','化学品沾染','T,In','652443','2025053','S','11','','化学品','','化学品沾染等',NULL,NULL,NULL,'2','9','3','浙江','{\"id\":3554953,\"wpiId\":652443,\"wlpgId\":2025053,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-041-49\",\"wpdName\":\"废周转桶\",\"wpdHarmful\":\"化学品沾染\",\"wpdFeature\":\"T,In\"}','Y','',NULL,'温州弗迪电池有限公司','2025-07-23 09:59:26'),(42,5,'','废无尘布','HW49','900-041-49','乙醇、石墨、导电剂、粘合剂等','T,In','652443','2025052','','11','','','','',NULL,NULL,NULL,'','','','浙江','{\"id\":3554954,\"wpiId\":652443,\"wlpgId\":2025052,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-041-49\",\"wpdName\":\"废无尘布\",\"wpdHarmful\":\"乙醇、石墨、导电剂、粘合剂等\",\"wpdFeature\":\"T,In\"}',NULL,'',NULL,'',NULL),(43,5,'','废滤芯','HW49','900-041-49','有机杂质','T,In','652443','2025054','','11','','','','',NULL,NULL,NULL,'','','','浙江','{\"id\":3554955,\"wpiId\":652443,\"wlpgId\":2025054,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-041-49\",\"wpdName\":\"废滤芯\",\"wpdHarmful\":\"有机杂质\",\"wpdFeature\":\"T,In\"}',NULL,'',NULL,'',NULL),(44,5,'','沾染危化品的废弃物','HW49','900-041-49','乙醇、石墨、导电剂、粘合剂等','T,In','652443','2025055','S','11','','石墨,乙醇,导电剂,粘合剂等','','石墨,乙醇,导电剂,粘合剂等',NULL,NULL,NULL,'1','9','3','浙江','{\"id\":3554956,\"wpiId\":652443,\"wlpgId\":2025055,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-041-49\",\"wpdName\":\"沾染危化品的废弃物\",\"wpdHarmful\":\"乙醇、石墨、导电剂、粘合剂等\",\"wpdFeature\":\"T,In\"}','Y','',NULL,'温州弗迪电池有限公司','2025-07-23 16:00:18'),(45,5,'','沾染物(空容器)','HW49','900-041-49','危化品等','T,In','652443','2025056','','11','','','','',NULL,NULL,NULL,'','','','浙江','{\"id\":3554957,\"wpiId\":652443,\"wlpgId\":2025056,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-041-49\",\"wpdName\":\"沾染物(空容器)\",\"wpdHarmful\":\"危化品等\",\"wpdFeature\":\"T,In\"}',NULL,'',NULL,'',NULL),(46,5,'','脱附废液','HW49','900-047-49','有机溶剂','T,C','652443','2025057','','11','','','','',NULL,NULL,NULL,'','','','浙江','{\"id\":3554958,\"wpiId\":652443,\"wlpgId\":2025057,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-047-49\",\"wpdName\":\"脱附废液\",\"wpdHarmful\":\"有机溶剂\",\"wpdFeature\":\"T,C\"}',NULL,'',NULL,'',NULL),(47,5,'','质检废液','HW49','900-047-49','有机溶剂','T,C','652443','2025058','','11','','','','',NULL,NULL,NULL,'','','','浙江','{\"id\":3554959,\"wpiId\":652443,\"wlpgId\":2025058,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-047-49\",\"wpdName\":\"质检废液\",\"wpdHarmful\":\"有机溶剂\",\"wpdFeature\":\"T,C\"}',NULL,'',NULL,'',NULL);
/*!40000 ALTER TABLE `hw_waste` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `hw_waste_source`
--

DROP TABLE IF EXISTS `hw_waste_source`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `hw_waste_source` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_config_id` bigint(20) DEFAULT NULL COMMENT '平台id',
  `platform_id` varchar(64) DEFAULT '' COMMENT '产废设施id-浙江,江西,湖南,安徽平台',
  `facility_name` varchar(64) DEFAULT '' COMMENT '产废设施名称-浙江,江西,湖南,安徽平台',
  `facility_code` varchar(64) DEFAULT '' COMMENT '产废设施编码-浙江,江西,湖南,安徽平台',
  `capacity` varchar(64) DEFAULT '' COMMENT '生产能力-江西,湖南,安徽平台',
  `capacity_unit` varchar(64) DEFAULT '' COMMENT '计量单位-江西,湖南,安徽平台',
  `production` varchar(64) DEFAULT '' COMMENT '对应产废环节名称-浙江平台',
  `produce_count` varchar(64) DEFAULT '' COMMENT '本年度预计产量-浙江平台',
  `flag` varchar(64) DEFAULT '' COMMENT '平台标识',
  `platform_info` varchar(512) DEFAULT '' COMMENT '平台数据',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=241 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='产废源表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hw_waste_source`
--

LOCK TABLES `hw_waste_source` WRITE;
/*!40000 ALTER TABLE `hw_waste_source` DISABLE KEYS */;
INSERT INTO `hw_waste_source` VALUES (227,5,'938157','检测车间','MF0003','','','注液化成','110.000000','浙江','{\"id\":938157,\"wpdfSsbm\":\"MF0003\",\"wpdfSsmc\":\"检测车间\",\"wpdfDycfhjmc\":\"注液化成\",\"wpdfProduce\":110.000000}','',NULL,'',NULL),(228,5,'938158','叠装车间','MF0002','','','压铸产生','5.000000','浙江','{\"id\":938158,\"wpdfSsbm\":\"MF0002\",\"wpdfSsmc\":\"叠装车间\",\"wpdfDycfhjmc\":\"压铸产生\",\"wpdfProduce\":5.000000}','',NULL,'',NULL),(229,5,'938159','叠装车间','MF0002','','','压铸产生','27.000000','浙江','{\"id\":938159,\"wpdfSsbm\":\"MF0002\",\"wpdfSsmc\":\"叠装车间\",\"wpdfDycfhjmc\":\"压铸产生\",\"wpdfProduce\":27.000000}','',NULL,'',NULL),(230,5,'938160','叠装车间','MF0002','','','压铸产生','20.000000','浙江','{\"id\":938160,\"wpdfSsbm\":\"MF0002\",\"wpdfSsmc\":\"叠装车间\",\"wpdfDycfhjmc\":\"压铸产生\",\"wpdfProduce\":20.000000}','',NULL,'',NULL),(231,5,'938161','制片车间','MF0001','','','混料产生','10.000000','浙江','{\"id\":938161,\"wpdfSsbm\":\"MF0001\",\"wpdfSsmc\":\"制片车间\",\"wpdfDycfhjmc\":\"混料产生\",\"wpdfProduce\":10.000000}','',NULL,'',NULL),(232,5,'938162','制片车间','MF0001','','','溶剂回收产生','120.000000','浙江','{\"id\":938162,\"wpdfSsbm\":\"MF0001\",\"wpdfSsmc\":\"制片车间\",\"wpdfDycfhjmc\":\"溶剂回收产生\",\"wpdfProduce\":120.000000}','',NULL,'',NULL),(233,5,'938163','检测车间','MF0003','','','废气吸收产生','98.900000','浙江','{\"id\":938163,\"wpdfSsbm\":\"MF0003\",\"wpdfSsmc\":\"检测车间\",\"wpdfDycfhjmc\":\"废气吸收产生\",\"wpdfProduce\":98.900000}','',NULL,'',NULL),(234,5,'938164','制片车间','MF0001','','','有机溶剂回收产生','1.000000','浙江','{\"id\":938164,\"wpdfSsbm\":\"MF0001\",\"wpdfSsmc\":\"制片车间\",\"wpdfDycfhjmc\":\"有机溶剂回收产生\",\"wpdfProduce\":1.000000}','',NULL,'',NULL),(235,5,'938165','制片车间','MF0001','','','化学品擦拭','2.000000','浙江','{\"id\":938165,\"wpdfSsbm\":\"MF0001\",\"wpdfSsmc\":\"制片车间\",\"wpdfDycfhjmc\":\"化学品擦拭\",\"wpdfProduce\":2.000000}','',NULL,'',NULL),(236,5,'938166','检测车间','MF0003','','','电解液生产产生','2.700000','浙江','{\"id\":938166,\"wpdfSsbm\":\"MF0003\",\"wpdfSsmc\":\"检测车间\",\"wpdfDycfhjmc\":\"电解液生产产生\",\"wpdfProduce\":2.700000}','',NULL,'',NULL),(237,5,'938167','叠装车间','MF0002','','','组装产品产生','100.000000','浙江','{\"id\":938167,\"wpdfSsbm\":\"MF0002\",\"wpdfSsmc\":\"叠装车间\",\"wpdfDycfhjmc\":\"组装产品产生\",\"wpdfProduce\":100.000000}','',NULL,'',NULL),(238,5,'938168','制片车间','MF0001','','','混料产生','30.000000','浙江','{\"id\":938168,\"wpdfSsbm\":\"MF0001\",\"wpdfSsmc\":\"制片车间\",\"wpdfDycfhjmc\":\"混料产生\",\"wpdfProduce\":30.000000}','',NULL,'',NULL),(239,5,'938169','制片车间','MF0001','','','脱附工艺产生','1.340000','浙江','{\"id\":938169,\"wpdfSsbm\":\"MF0001\",\"wpdfSsmc\":\"制片车间\",\"wpdfDycfhjmc\":\"脱附工艺产生\",\"wpdfProduce\":1.340000}','',NULL,'',NULL),(240,5,'938170','检测车间','MF0003','','','电解液生产产生','1.000000','浙江','{\"id\":938170,\"wpdfSsbm\":\"MF0003\",\"wpdfSsmc\":\"检测车间\",\"wpdfDycfhjmc\":\"电解液生产产生\",\"wpdfProduce\":1.000000}','',NULL,'',NULL);
/*!40000 ALTER TABLE `hw_waste_source` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_blob_triggers`
--

DROP TABLE IF EXISTS `qrtz_blob_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qrtz_blob_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `blob_data` blob COMMENT '存放持久化Trigger对象',
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`) USING BTREE,
  CONSTRAINT `QRTZ_BLOB_TRIGGERS_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='Blob类型的触发器表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_blob_triggers`
--

LOCK TABLES `qrtz_blob_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_blob_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_blob_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_calendars`
--

DROP TABLE IF EXISTS `qrtz_calendars`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qrtz_calendars` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `calendar_name` varchar(200) NOT NULL COMMENT '日历名称',
  `calendar` blob NOT NULL COMMENT '存放持久化calendar对象',
  PRIMARY KEY (`sched_name`,`calendar_name`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='日历信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_calendars`
--

LOCK TABLES `qrtz_calendars` WRITE;
/*!40000 ALTER TABLE `qrtz_calendars` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_calendars` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_cron_triggers`
--

DROP TABLE IF EXISTS `qrtz_cron_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qrtz_cron_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `cron_expression` varchar(200) NOT NULL COMMENT 'cron表达式',
  `time_zone_id` varchar(80) DEFAULT NULL COMMENT '时区',
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`) USING BTREE,
  CONSTRAINT `QRTZ_CRON_TRIGGERS_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='Cron类型的触发器表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_cron_triggers`
--

LOCK TABLES `qrtz_cron_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_cron_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_cron_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_fired_triggers`
--

DROP TABLE IF EXISTS `qrtz_fired_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qrtz_fired_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `entry_id` varchar(95) NOT NULL COMMENT '调度器实例id',
  `trigger_name` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `instance_name` varchar(200) NOT NULL COMMENT '调度器实例名',
  `fired_time` bigint(13) NOT NULL COMMENT '触发的时间',
  `sched_time` bigint(13) NOT NULL COMMENT '定时器制定的时间',
  `priority` int(11) NOT NULL COMMENT '优先级',
  `state` varchar(16) NOT NULL COMMENT '状态',
  `job_name` varchar(200) DEFAULT NULL COMMENT '任务名称',
  `job_group` varchar(200) DEFAULT NULL COMMENT '任务组名',
  `is_nonconcurrent` varchar(1) DEFAULT NULL COMMENT '是否并发',
  `requests_recovery` varchar(1) DEFAULT NULL COMMENT '是否接受恢复执行',
  PRIMARY KEY (`sched_name`,`entry_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='已触发的触发器表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_fired_triggers`
--

LOCK TABLES `qrtz_fired_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_fired_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_fired_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_job_details`
--

DROP TABLE IF EXISTS `qrtz_job_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qrtz_job_details` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `job_name` varchar(200) NOT NULL COMMENT '任务名称',
  `job_group` varchar(200) NOT NULL COMMENT '任务组名',
  `description` varchar(250) DEFAULT NULL COMMENT '相关介绍',
  `job_class_name` varchar(250) NOT NULL COMMENT '执行任务类名称',
  `is_durable` varchar(1) NOT NULL COMMENT '是否持久化',
  `is_nonconcurrent` varchar(1) NOT NULL COMMENT '是否并发',
  `is_update_data` varchar(1) NOT NULL COMMENT '是否更新数据',
  `requests_recovery` varchar(1) NOT NULL COMMENT '是否接受恢复执行',
  `job_data` blob COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`,`job_name`,`job_group`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='任务详细信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_job_details`
--

LOCK TABLES `qrtz_job_details` WRITE;
/*!40000 ALTER TABLE `qrtz_job_details` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_job_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_locks`
--

DROP TABLE IF EXISTS `qrtz_locks`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qrtz_locks` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `lock_name` varchar(40) NOT NULL COMMENT '悲观锁名称',
  PRIMARY KEY (`sched_name`,`lock_name`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='存储的悲观锁信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_locks`
--

LOCK TABLES `qrtz_locks` WRITE;
/*!40000 ALTER TABLE `qrtz_locks` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_locks` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_paused_trigger_grps`
--

DROP TABLE IF EXISTS `qrtz_paused_trigger_grps`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qrtz_paused_trigger_grps` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  PRIMARY KEY (`sched_name`,`trigger_group`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='暂停的触发器表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_paused_trigger_grps`
--

LOCK TABLES `qrtz_paused_trigger_grps` WRITE;
/*!40000 ALTER TABLE `qrtz_paused_trigger_grps` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_paused_trigger_grps` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_scheduler_state`
--

DROP TABLE IF EXISTS `qrtz_scheduler_state`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qrtz_scheduler_state` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `instance_name` varchar(200) NOT NULL COMMENT '实例名称',
  `last_checkin_time` bigint(13) NOT NULL COMMENT '上次检查时间',
  `checkin_interval` bigint(13) NOT NULL COMMENT '检查间隔时间',
  PRIMARY KEY (`sched_name`,`instance_name`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='调度器状态表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_scheduler_state`
--

LOCK TABLES `qrtz_scheduler_state` WRITE;
/*!40000 ALTER TABLE `qrtz_scheduler_state` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_scheduler_state` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_simple_triggers`
--

DROP TABLE IF EXISTS `qrtz_simple_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qrtz_simple_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `repeat_count` bigint(7) NOT NULL COMMENT '重复的次数统计',
  `repeat_interval` bigint(12) NOT NULL COMMENT '重复的间隔时间',
  `times_triggered` bigint(10) NOT NULL COMMENT '已经触发的次数',
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`) USING BTREE,
  CONSTRAINT `QRTZ_SIMPLE_TRIGGERS_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='简单触发器的信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_simple_triggers`
--

LOCK TABLES `qrtz_simple_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_simple_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_simple_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_simprop_triggers`
--

DROP TABLE IF EXISTS `qrtz_simprop_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qrtz_simprop_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `str_prop_1` varchar(512) DEFAULT NULL COMMENT 'String类型的trigger的第一个参数',
  `str_prop_2` varchar(512) DEFAULT NULL COMMENT 'String类型的trigger的第二个参数',
  `str_prop_3` varchar(512) DEFAULT NULL COMMENT 'String类型的trigger的第三个参数',
  `int_prop_1` int(11) DEFAULT NULL COMMENT 'int类型的trigger的第一个参数',
  `int_prop_2` int(11) DEFAULT NULL COMMENT 'int类型的trigger的第二个参数',
  `long_prop_1` bigint(20) DEFAULT NULL COMMENT 'long类型的trigger的第一个参数',
  `long_prop_2` bigint(20) DEFAULT NULL COMMENT 'long类型的trigger的第二个参数',
  `dec_prop_1` decimal(13,4) DEFAULT NULL COMMENT 'decimal类型的trigger的第一个参数',
  `dec_prop_2` decimal(13,4) DEFAULT NULL COMMENT 'decimal类型的trigger的第二个参数',
  `bool_prop_1` varchar(1) DEFAULT NULL COMMENT 'Boolean类型的trigger的第一个参数',
  `bool_prop_2` varchar(1) DEFAULT NULL COMMENT 'Boolean类型的trigger的第二个参数',
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`) USING BTREE,
  CONSTRAINT `QRTZ_SIMPROP_TRIGGERS_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='同步机制的行锁表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_simprop_triggers`
--

LOCK TABLES `qrtz_simprop_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_simprop_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_simprop_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qrtz_triggers`
--

DROP TABLE IF EXISTS `qrtz_triggers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qrtz_triggers` (
  `sched_name` varchar(120) NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) NOT NULL COMMENT '触发器的名字',
  `trigger_group` varchar(200) NOT NULL COMMENT '触发器所属组的名字',
  `job_name` varchar(200) NOT NULL COMMENT 'qrtz_job_details表job_name的外键',
  `job_group` varchar(200) NOT NULL COMMENT 'qrtz_job_details表job_group的外键',
  `description` varchar(250) DEFAULT NULL COMMENT '相关介绍',
  `next_fire_time` bigint(13) DEFAULT NULL COMMENT '上一次触发时间（毫秒）',
  `prev_fire_time` bigint(13) DEFAULT NULL COMMENT '下一次触发时间（默认为-1表示不触发）',
  `priority` int(11) DEFAULT NULL COMMENT '优先级',
  `trigger_state` varchar(16) NOT NULL COMMENT '触发器状态',
  `trigger_type` varchar(8) NOT NULL COMMENT '触发器的类型',
  `start_time` bigint(13) NOT NULL COMMENT '开始时间',
  `end_time` bigint(13) DEFAULT NULL COMMENT '结束时间',
  `calendar_name` varchar(200) DEFAULT NULL COMMENT '日程表名称',
  `misfire_instr` smallint(2) DEFAULT NULL COMMENT '补偿执行的策略',
  `job_data` blob COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`,`trigger_name`,`trigger_group`) USING BTREE,
  KEY `sched_name` (`sched_name`,`job_name`,`job_group`) USING BTREE,
  CONSTRAINT `QRTZ_TRIGGERS_ibfk_1` FOREIGN KEY (`sched_name`, `job_name`, `job_group`) REFERENCES `qrtz_job_details` (`sched_name`, `job_name`, `job_group`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='触发器详细信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qrtz_triggers`
--

LOCK TABLES `qrtz_triggers` WRITE;
/*!40000 ALTER TABLE `qrtz_triggers` DISABLE KEYS */;
/*!40000 ALTER TABLE `qrtz_triggers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_config`
--

DROP TABLE IF EXISTS `sys_config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_config` (
  `config_id` int(5) NOT NULL AUTO_INCREMENT COMMENT '参数主键',
  `config_name` varchar(100) DEFAULT '' COMMENT '参数名称',
  `config_key` varchar(100) DEFAULT '' COMMENT '参数键名',
  `config_value` varchar(500) DEFAULT '' COMMENT '参数键值',
  `config_type` char(1) DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`config_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=101 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='参数配置表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_config`
--

LOCK TABLES `sys_config` WRITE;
/*!40000 ALTER TABLE `sys_config` DISABLE KEYS */;
INSERT INTO `sys_config` VALUES (1,'主框架页-默认皮肤样式名称','sys.index.skinName','skin-blue','Y','admin','2024-09-22 12:35:16','',NULL,'蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow'),(2,'用户管理-账号初始密码','sys.user.initPassword','123456','Y','admin','2024-09-22 12:35:16','',NULL,'初始化密码 123456'),(3,'主框架页-侧边栏主题','sys.index.sideTheme','theme-light','Y','admin','2024-09-22 12:35:16','',NULL,'深色主题theme-dark，浅色主题theme-light'),(4,'账号自助-验证码开关','sys.account.captchaEnabled','false','Y','admin','2024-09-22 12:35:16','',NULL,'是否开启验证码功能（true开启，false关闭）'),(5,'账号自助-是否开启用户注册功能','sys.account.registerUser','false','Y','admin','2024-09-22 12:35:16','',NULL,'是否开启注册用户功能（true开启，false关闭）'),(6,'用户登录-黑名单列表','sys.login.blackIPList','','Y','admin','2024-09-22 12:35:16','',NULL,'设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）'),(7,'多租户功能','sys.tenant.enable','false','Y','admin','2024-09-22 12:35:16','',NULL,'是否开启多租户功能（true开启，false关闭）'),(100,'称重设备端口','sys.weight.device.port','COM1','Y','admin','2024-11-07 00:31:28','',NULL,NULL);
/*!40000 ALTER TABLE `sys_config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_dept`
--

DROP TABLE IF EXISTS `sys_dept`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_dept` (
  `dept_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '部门id',
  `parent_id` bigint(20) DEFAULT '0' COMMENT '父部门id',
  `ancestors` varchar(50) DEFAULT '' COMMENT '祖级列表',
  `dept_name` varchar(30) DEFAULT '' COMMENT '部门名称',
  `order_num` int(4) DEFAULT '0' COMMENT '显示顺序',
  `leader` varchar(20) DEFAULT NULL COMMENT '负责人',
  `phone` varchar(11) DEFAULT NULL COMMENT '联系电话',
  `email` varchar(50) DEFAULT NULL COMMENT '邮箱',
  `status` char(1) DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=110 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='部门表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_dept`
--

LOCK TABLES `sys_dept` WRITE;
/*!40000 ALTER TABLE `sys_dept` DISABLE KEYS */;
INSERT INTO `sys_dept` VALUES (100,0,'0','谷雨科技',0,'谷雨','15888888888','peng_hongru@163.com','0','0','admin','2024-09-22 12:35:15','',NULL),(101,100,'0,100','深圳总公司',1,'谷雨','15888888888','peng_hongru@163.com','0','0','admin','2024-09-22 12:35:15','',NULL),(102,100,'0,100','长沙分公司',2,'谷雨','15888888888','peng_hongru@163.com','0','0','admin','2024-09-22 12:35:15','',NULL),(103,101,'0,100,101','研发部门',1,'谷雨','15888888888','peng_hongru@163.com','0','0','admin','2024-09-22 12:35:15','',NULL),(104,101,'0,100,101','市场部门',2,'谷雨','15888888888','peng_hongru@163.com','0','0','admin','2024-09-22 12:35:15','',NULL),(105,101,'0,100,101','测试部门',3,'谷雨','15888888888','peng_hongru@163.com','0','0','admin','2024-09-22 12:35:15','',NULL),(106,101,'0,100,101','财务部门',4,'谷雨','15888888888','peng_hongru@163.com','0','0','admin','2024-09-22 12:35:15','',NULL),(107,101,'0,100,101','运维部门',5,'谷雨','15888888888','peng_hongru@163.com','0','0','admin','2024-09-22 12:35:15','',NULL),(108,102,'0,100,102','市场部门',1,'谷雨','15888888888','peng_hongru@163.com','0','0','admin','2024-09-22 12:35:15','',NULL),(109,102,'0,100,102','财务部门',2,'谷雨','15888888888','peng_hongru@163.com','0','0','admin','2024-09-22 12:35:15','',NULL);
/*!40000 ALTER TABLE `sys_dept` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_dict_data`
--

DROP TABLE IF EXISTS `sys_dict_data`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_dict_data` (
  `dict_code` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `dict_sort` int(4) DEFAULT '0' COMMENT '字典排序',
  `dict_label` varchar(100) DEFAULT '' COMMENT '字典标签',
  `dict_value` varchar(100) DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) DEFAULT '' COMMENT '字典类型',
  `css_class` varchar(100) DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(100) DEFAULT NULL COMMENT '表格回显样式',
  `is_default` char(1) DEFAULT 'N' COMMENT '是否默认（Y是 N否）',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=105 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='字典数据表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_dict_data`
--

LOCK TABLES `sys_dict_data` WRITE;
/*!40000 ALTER TABLE `sys_dict_data` DISABLE KEYS */;
INSERT INTO `sys_dict_data` VALUES (1,1,'男','0','sys_user_sex','','','Y','0','admin','2024-09-22 12:35:16','',NULL,'性别男'),(2,2,'女','1','sys_user_sex','','','N','0','admin','2024-09-22 12:35:16','',NULL,'性别女'),(3,3,'未知','2','sys_user_sex','','','N','0','admin','2024-09-22 12:35:16','',NULL,'性别未知'),(4,1,'显示','0','sys_show_hide','','primary','Y','0','admin','2024-09-22 12:35:16','',NULL,'显示菜单'),(5,2,'隐藏','1','sys_show_hide','','danger','N','0','admin','2024-09-22 12:35:16','',NULL,'隐藏菜单'),(6,1,'正常','0','sys_normal_disable','','primary','Y','0','admin','2024-09-22 12:35:16','',NULL,'正常状态'),(7,2,'停用','1','sys_normal_disable','','danger','N','0','admin','2024-09-22 12:35:16','',NULL,'停用状态'),(8,1,'正常','0','sys_job_status','','primary','Y','0','admin','2024-09-22 12:35:16','',NULL,'正常状态'),(9,2,'暂停','1','sys_job_status','','danger','N','0','admin','2024-09-22 12:35:16','',NULL,'停用状态'),(10,1,'默认','DEFAULT','sys_job_group','','','Y','0','admin','2024-09-22 12:35:16','',NULL,'默认分组'),(11,2,'系统','SYSTEM','sys_job_group','','','N','0','admin','2024-09-22 12:35:16','',NULL,'系统分组'),(12,1,'是','Y','sys_yes_no','','primary','Y','0','admin','2024-09-22 12:35:16','',NULL,'系统默认是'),(13,2,'否','N','sys_yes_no','','danger','N','0','admin','2024-09-22 12:35:16','',NULL,'系统默认否'),(14,1,'通知','1','sys_notice_type','','warning','Y','0','admin','2024-09-22 12:35:16','',NULL,'通知'),(15,2,'公告','2','sys_notice_type','','success','N','0','admin','2024-09-22 12:35:16','',NULL,'公告'),(16,1,'正常','0','sys_notice_status','','primary','Y','0','admin','2024-09-22 12:35:16','',NULL,'正常状态'),(17,2,'关闭','1','sys_notice_status','','danger','N','0','admin','2024-09-22 12:35:16','',NULL,'关闭状态'),(18,99,'其他','0','sys_oper_type','','info','N','0','admin','2024-09-22 12:35:16','',NULL,'其他操作'),(19,1,'新增','1','sys_oper_type','','info','N','0','admin','2024-09-22 12:35:16','',NULL,'新增操作'),(20,2,'修改','2','sys_oper_type','','info','N','0','admin','2024-09-22 12:35:16','',NULL,'修改操作'),(21,3,'删除','3','sys_oper_type','','danger','N','0','admin','2024-09-22 12:35:16','',NULL,'删除操作'),(22,4,'授权','4','sys_oper_type','','primary','N','0','admin','2024-09-22 12:35:16','',NULL,'授权操作'),(23,5,'导出','5','sys_oper_type','','warning','N','0','admin','2024-09-22 12:35:16','',NULL,'导出操作'),(24,6,'导入','6','sys_oper_type','','warning','N','0','admin','2024-09-22 12:35:16','',NULL,'导入操作'),(25,7,'强退','7','sys_oper_type','','danger','N','0','admin','2024-09-22 12:35:16','',NULL,'强退操作'),(26,8,'生成代码','8','sys_oper_type','','warning','N','0','admin','2024-09-22 12:35:16','',NULL,'生成操作'),(27,9,'清空数据','9','sys_oper_type','','danger','N','0','admin','2024-09-22 12:35:16','',NULL,'清空操作'),(28,1,'成功','0','sys_common_status','','primary','N','0','admin','2024-09-22 12:35:16','',NULL,'正常状态'),(29,2,'失败','1','sys_common_status','','danger','N','0','admin','2024-09-22 12:35:16','',NULL,'停用状态'),(100,0,'桶','桶','packaging_type',NULL,'default','N','0','admin','2024-10-13 15:52:21','',NULL,NULL),(101,0,'编织袋','编织袋','packaging_type',NULL,'default','N','0','admin','2024-10-13 15:52:29','',NULL,NULL),(102,0,'箱','箱','packaging_type',NULL,'default','N','0','admin','2024-10-13 15:52:42','',NULL,NULL),(103,0,'散装','散装','packaging_type',NULL,'default','N','0','admin','2024-10-13 15:52:52','',NULL,NULL),(104,0,'其他','其他','packaging_type',NULL,'default','N','0','admin','2024-10-13 15:53:04','',NULL,NULL);
/*!40000 ALTER TABLE `sys_dict_data` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_dict_type`
--

DROP TABLE IF EXISTS `sys_dict_type`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_dict_type` (
  `dict_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) DEFAULT '' COMMENT '字典类型',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `config_type` char(1) DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE KEY `dict_type` (`dict_type`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=101 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='字典类型表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_dict_type`
--

LOCK TABLES `sys_dict_type` WRITE;
/*!40000 ALTER TABLE `sys_dict_type` DISABLE KEYS */;
INSERT INTO `sys_dict_type` VALUES (1,'用户性别','sys_user_sex','0','Y','admin','2024-09-22 12:35:16','',NULL,'用户性别列表'),(2,'菜单状态','sys_show_hide','0','Y','admin','2024-09-22 12:35:16','',NULL,'菜单状态列表'),(3,'系统开关','sys_normal_disable','0','Y','admin','2024-09-22 12:35:16','',NULL,'系统开关列表'),(4,'任务状态','sys_job_status','0','Y','admin','2024-09-22 12:35:16','',NULL,'任务状态列表'),(5,'任务分组','sys_job_group','0','Y','admin','2024-09-22 12:35:16','',NULL,'任务分组列表'),(6,'系统是否','sys_yes_no','0','Y','admin','2024-09-22 12:35:16','',NULL,'系统是否列表'),(7,'通知类型','sys_notice_type','0','Y','admin','2024-09-22 12:35:16','',NULL,'通知类型列表'),(8,'通知状态','sys_notice_status','0','Y','admin','2024-09-22 12:35:16','',NULL,'通知状态列表'),(9,'操作类型','sys_oper_type','0','Y','admin','2024-09-22 12:35:16','',NULL,'操作类型列表'),(10,'系统状态','sys_common_status','0','Y','admin','2024-09-22 12:35:16','',NULL,'登录状态列表'),(100,'包装类型','packaging_type','0','N','admin','2024-10-13 15:51:40','',NULL,NULL);
/*!40000 ALTER TABLE `sys_dict_type` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_job`
--

DROP TABLE IF EXISTS `sys_job`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_job` (
  `job_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `job_name` varchar(64) NOT NULL DEFAULT '' COMMENT '任务名称',
  `job_group` varchar(64) NOT NULL DEFAULT 'DEFAULT' COMMENT '任务组名',
  `invoke_target` varchar(500) NOT NULL COMMENT '调用目标字符串',
  `cron_expression` varchar(255) DEFAULT '' COMMENT 'cron执行表达式',
  `misfire_policy` varchar(20) DEFAULT '3' COMMENT '计划执行错误策略（1立即执行 2执行一次 3放弃执行）',
  `concurrent` char(1) DEFAULT '1' COMMENT '是否并发执行（0允许 1禁止）',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1暂停）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT '' COMMENT '备注信息',
  PRIMARY KEY (`job_id`,`job_name`,`job_group`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='定时任务调度表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_job`
--

LOCK TABLES `sys_job` WRITE;
/*!40000 ALTER TABLE `sys_job` DISABLE KEYS */;
INSERT INTO `sys_job` VALUES (1,'系统默认（无参）','DEFAULT','ryTask.ryNoParams','0/10 * * * * ?','3','1','1','admin','2024-09-22 12:35:16','',NULL,''),(2,'系统默认（有参）','DEFAULT','ryTask.ryParams(\'ry\')','0/15 * * * * ?','3','1','1','admin','2024-09-22 12:35:16','',NULL,''),(3,'系统默认（多参）','DEFAULT','ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)','0/20 * * * * ?','3','1','1','admin','2024-09-22 12:35:16','',NULL,'');
/*!40000 ALTER TABLE `sys_job` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_job_log`
--

DROP TABLE IF EXISTS `sys_job_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_job_log` (
  `job_log_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '任务日志ID',
  `job_name` varchar(64) NOT NULL COMMENT '任务名称',
  `job_group` varchar(64) NOT NULL COMMENT '任务组名',
  `invoke_target` varchar(500) NOT NULL COMMENT '调用目标字符串',
  `job_message` varchar(500) DEFAULT NULL COMMENT '日志信息',
  `status` char(1) DEFAULT '0' COMMENT '执行状态（0正常 1失败）',
  `exception_info` varchar(2000) DEFAULT '' COMMENT '异常信息',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`job_log_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='定时任务调度日志表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_job_log`
--

LOCK TABLES `sys_job_log` WRITE;
/*!40000 ALTER TABLE `sys_job_log` DISABLE KEYS */;
/*!40000 ALTER TABLE `sys_job_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_logininfor`
--

DROP TABLE IF EXISTS `sys_logininfor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_logininfor` (
  `info_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
  `user_name` varchar(50) DEFAULT '' COMMENT '用户账号',
  `ipaddr` varchar(128) DEFAULT '' COMMENT '登录IP地址',
  `login_location` varchar(255) DEFAULT '' COMMENT '登录地点',
  `browser` varchar(50) DEFAULT '' COMMENT '浏览器类型',
  `os` varchar(50) DEFAULT '' COMMENT '操作系统',
  `status` char(1) DEFAULT '0' COMMENT '登录状态（0成功 1失败）',
  `msg` varchar(255) DEFAULT '' COMMENT '提示消息',
  `login_time` datetime DEFAULT NULL COMMENT '访问时间',
  PRIMARY KEY (`info_id`) USING BTREE,
  KEY `idx_sys_logininfor_s` (`status`) USING BTREE,
  KEY `idx_sys_logininfor_lt` (`login_time`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=183 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='系统访问记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_logininfor`
--

LOCK TABLES `sys_logininfor` WRITE;
/*!40000 ALTER TABLE `sys_logininfor` DISABLE KEYS */;
INSERT INTO `sys_logininfor` VALUES (168,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-03-29 16:30:37'),(169,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-03-29 16:30:43'),(170,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-03-29 16:33:01'),(171,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-03-29 16:33:06'),(172,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-04-16 10:10:48'),(173,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-04-22 18:40:13'),(174,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-04-23 08:29:27'),(175,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-04-23 08:30:10'),(176,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-04-25 13:38:25'),(177,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-07-11 13:27:10'),(178,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-07-18 09:55:55'),(179,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-07-18 10:52:49'),(180,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-07-19 11:50:46'),(181,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-07-19 19:57:10'),(182,'温州弗迪电池有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-07-22 13:15:22');
/*!40000 ALTER TABLE `sys_logininfor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_menu`
--

DROP TABLE IF EXISTS `sys_menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_menu` (
  `menu_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` varchar(50) NOT NULL COMMENT '菜单名称',
  `parent_id` bigint(20) DEFAULT '0' COMMENT '父菜单ID',
  `order_num` int(4) DEFAULT '0' COMMENT '显示顺序',
  `path` varchar(200) DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) DEFAULT NULL COMMENT '组件路径',
  `query` varchar(255) DEFAULT NULL COMMENT '路由参数',
  `is_frame` int(1) DEFAULT '1' COMMENT '是否为外链（0是 1否）',
  `is_cache` int(1) DEFAULT '0' COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` char(1) DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` char(1) DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `status` char(1) DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) DEFAULT '#' COMMENT '菜单图标',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2051 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='菜单权限表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_menu`
--

LOCK TABLES `sys_menu` WRITE;
/*!40000 ALTER TABLE `sys_menu` DISABLE KEYS */;
INSERT INTO `sys_menu` VALUES (1,'系统管理',0,1,'system',NULL,'',1,0,'M','0','0','','system','admin','2024-09-22 12:35:15','',NULL,'系统管理目录'),(2,'系统监控',0,2,'monitor',NULL,'',1,0,'M','0','0','','monitor','admin','2024-09-22 12:35:15','',NULL,'系统监控目录'),(3,'系统工具',0,3,'tool',NULL,'',1,0,'M','0','0','','tool','admin','2024-09-22 12:35:15','',NULL,'系统工具目录'),(100,'用户管理',1,1,'user','system/user/index','',1,0,'C','0','0','system:user:list','user','admin','2024-09-22 12:35:15','',NULL,'用户管理菜单'),(101,'角色管理',1,2,'role','system/role/index','',1,0,'C','0','0','system:role:list','peoples','admin','2024-09-22 12:35:15','',NULL,'角色管理菜单'),(102,'菜单管理',1,3,'menu','system/menu/index','',1,0,'C','0','0','system:menu:list','tree-table','admin','2024-09-22 12:35:15','',NULL,'菜单管理菜单'),(103,'部门管理',1,4,'dept','system/dept/index','',1,0,'C','0','0','system:dept:list','tree','admin','2024-09-22 12:35:15','',NULL,'部门管理菜单'),(104,'岗位管理',1,5,'post','system/post/index','',1,0,'C','0','0','system:post:list','post','admin','2024-09-22 12:35:15','',NULL,'岗位管理菜单'),(105,'字典管理',1,6,'dict','system/dict/index','',1,0,'C','0','0','system:dict:list','dict','admin','2024-09-22 12:35:15','',NULL,'字典管理菜单'),(106,'参数设置',1,7,'config','system/config/index','',1,0,'C','0','0','system:config:list','edit','admin','2024-09-22 12:35:15','',NULL,'参数设置菜单'),(107,'通知公告',1,8,'notice','system/notice/index','',1,0,'C','0','0','system:notice:list','message','admin','2024-09-22 12:35:15','',NULL,'通知公告菜单'),(108,'日志管理',1,9,'log','','',1,0,'M','0','0','','log','admin','2024-09-22 12:35:15','',NULL,'日志管理菜单'),(109,'在线用户',2,1,'online','monitor/online/index','',1,0,'C','0','0','monitor:online:list','online','admin','2024-09-22 12:35:15','',NULL,'在线用户菜单'),(110,'定时任务',2,2,'job','monitor/job/index','',1,0,'C','0','0','monitor:job:list','job','admin','2024-09-22 12:35:15','',NULL,'定时任务菜单'),(111,'数据监控',2,3,'druid','monitor/druid/index','',1,0,'C','0','0','monitor:druid:list','druid','admin','2024-09-22 12:35:15','',NULL,'数据监控菜单'),(112,'服务监控',2,4,'server','monitor/server/index','',1,0,'C','0','0','monitor:server:list','server','admin','2024-09-22 12:35:15','',NULL,'服务监控菜单'),(113,'缓存监控',2,5,'cache','monitor/cache/index','',1,0,'C','0','0','monitor:cache:list','redis','admin','2024-09-22 12:35:16','',NULL,'缓存监控菜单'),(114,'缓存列表',2,6,'cacheList','monitor/cache/list','',1,0,'C','0','0','monitor:cache:list','redis-list','admin','2024-09-22 12:35:16','',NULL,'缓存列表菜单'),(115,'表单构建',3,1,'build','tool/build/index','',1,0,'C','0','0','tool:build:list','build','admin','2024-09-22 12:35:16','',NULL,'表单构建菜单'),(116,'代码生成',3,2,'gen','tool/gen/index','',1,0,'C','0','0','tool:gen:list','code','admin','2024-09-22 12:35:16','',NULL,'代码生成菜单'),(117,'系统接口',3,3,'swagger','tool/swagger/index','',1,0,'C','0','0','tool:swagger:list','swagger','admin','2024-09-22 12:35:16','',NULL,'系统接口菜单'),(500,'操作日志',108,1,'operlog','monitor/operlog/index','',1,0,'C','0','0','monitor:operlog:list','form','admin','2024-09-22 12:35:16','',NULL,'操作日志菜单'),(501,'登录日志',108,2,'logininfor','monitor/logininfor/index','',1,0,'C','0','0','monitor:logininfor:list','logininfor','admin','2024-09-22 12:35:16','',NULL,'登录日志菜单'),(1000,'用户查询',100,1,'','','',1,0,'F','0','0','system:user:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1001,'用户新增',100,2,'','','',1,0,'F','0','0','system:user:add','#','admin','2024-09-22 12:35:16','',NULL,''),(1002,'用户修改',100,3,'','','',1,0,'F','0','0','system:user:edit','#','admin','2024-09-22 12:35:16','',NULL,''),(1003,'用户删除',100,4,'','','',1,0,'F','0','0','system:user:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1004,'用户导出',100,5,'','','',1,0,'F','0','0','system:user:export','#','admin','2024-09-22 12:35:16','',NULL,''),(1005,'用户导入',100,6,'','','',1,0,'F','0','0','system:user:import','#','admin','2024-09-22 12:35:16','',NULL,''),(1006,'重置密码',100,7,'','','',1,0,'F','0','0','system:user:resetPwd','#','admin','2024-09-22 12:35:16','',NULL,''),(1007,'角色查询',101,1,'','','',1,0,'F','0','0','system:role:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1008,'角色新增',101,2,'','','',1,0,'F','0','0','system:role:add','#','admin','2024-09-22 12:35:16','',NULL,''),(1009,'角色修改',101,3,'','','',1,0,'F','0','0','system:role:edit','#','admin','2024-09-22 12:35:16','',NULL,''),(1010,'角色删除',101,4,'','','',1,0,'F','0','0','system:role:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1011,'角色导出',101,5,'','','',1,0,'F','0','0','system:role:export','#','admin','2024-09-22 12:35:16','',NULL,''),(1012,'菜单查询',102,1,'','','',1,0,'F','0','0','system:menu:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1013,'菜单新增',102,2,'','','',1,0,'F','0','0','system:menu:add','#','admin','2024-09-22 12:35:16','',NULL,''),(1014,'菜单修改',102,3,'','','',1,0,'F','0','0','system:menu:edit','#','admin','2024-09-22 12:35:16','',NULL,''),(1015,'菜单删除',102,4,'','','',1,0,'F','0','0','system:menu:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1016,'部门查询',103,1,'','','',1,0,'F','0','0','system:dept:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1017,'部门新增',103,2,'','','',1,0,'F','0','0','system:dept:add','#','admin','2024-09-22 12:35:16','',NULL,''),(1018,'部门修改',103,3,'','','',1,0,'F','0','0','system:dept:edit','#','admin','2024-09-22 12:35:16','',NULL,''),(1019,'部门删除',103,4,'','','',1,0,'F','0','0','system:dept:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1020,'岗位查询',104,1,'','','',1,0,'F','0','0','system:post:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1021,'岗位新增',104,2,'','','',1,0,'F','0','0','system:post:add','#','admin','2024-09-22 12:35:16','',NULL,''),(1022,'岗位修改',104,3,'','','',1,0,'F','0','0','system:post:edit','#','admin','2024-09-22 12:35:16','',NULL,''),(1023,'岗位删除',104,4,'','','',1,0,'F','0','0','system:post:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1024,'岗位导出',104,5,'','','',1,0,'F','0','0','system:post:export','#','admin','2024-09-22 12:35:16','',NULL,''),(1025,'字典查询',105,1,'#','','',1,0,'F','0','0','system:dict:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1026,'字典新增',105,2,'#','','',1,0,'F','0','0','system:dict:add','#','admin','2024-09-22 12:35:16','',NULL,''),(1027,'字典修改',105,3,'#','','',1,0,'F','0','0','system:dict:edit','#','admin','2024-09-22 12:35:16','',NULL,''),(1028,'字典删除',105,4,'#','','',1,0,'F','0','0','system:dict:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1029,'字典导出',105,5,'#','','',1,0,'F','0','0','system:dict:export','#','admin','2024-09-22 12:35:16','',NULL,''),(1030,'参数查询',106,1,'#','','',1,0,'F','0','0','system:config:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1031,'参数新增',106,2,'#','','',1,0,'F','0','0','system:config:add','#','admin','2024-09-22 12:35:16','',NULL,''),(1032,'参数修改',106,3,'#','','',1,0,'F','0','0','system:config:edit','#','admin','2024-09-22 12:35:16','',NULL,''),(1033,'参数删除',106,4,'#','','',1,0,'F','0','0','system:config:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1034,'参数导出',106,5,'#','','',1,0,'F','0','0','system:config:export','#','admin','2024-09-22 12:35:16','',NULL,''),(1035,'公告查询',107,1,'#','','',1,0,'F','0','0','system:notice:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1036,'公告新增',107,2,'#','','',1,0,'F','0','0','system:notice:add','#','admin','2024-09-22 12:35:16','',NULL,''),(1037,'公告修改',107,3,'#','','',1,0,'F','0','0','system:notice:edit','#','admin','2024-09-22 12:35:16','',NULL,''),(1038,'公告删除',107,4,'#','','',1,0,'F','0','0','system:notice:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1039,'操作查询',500,1,'#','','',1,0,'F','0','0','monitor:operlog:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1040,'操作删除',500,2,'#','','',1,0,'F','0','0','monitor:operlog:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1041,'日志导出',500,3,'#','','',1,0,'F','0','0','monitor:operlog:export','#','admin','2024-09-22 12:35:16','',NULL,''),(1042,'登录查询',501,1,'#','','',1,0,'F','0','0','monitor:logininfor:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1043,'登录删除',501,2,'#','','',1,0,'F','0','0','monitor:logininfor:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1044,'日志导出',501,3,'#','','',1,0,'F','0','0','monitor:logininfor:export','#','admin','2024-09-22 12:35:16','',NULL,''),(1045,'账户解锁',501,4,'#','','',1,0,'F','0','0','monitor:logininfor:unlock','#','admin','2024-09-22 12:35:16','',NULL,''),(1046,'在线查询',109,1,'#','','',1,0,'F','0','0','monitor:online:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1047,'批量强退',109,2,'#','','',1,0,'F','0','0','monitor:online:batchLogout','#','admin','2024-09-22 12:35:16','',NULL,''),(1048,'单条强退',109,3,'#','','',1,0,'F','0','0','monitor:online:forceLogout','#','admin','2024-09-22 12:35:16','',NULL,''),(1049,'任务查询',110,1,'#','','',1,0,'F','0','0','monitor:job:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1050,'任务新增',110,2,'#','','',1,0,'F','0','0','monitor:job:add','#','admin','2024-09-22 12:35:16','',NULL,''),(1051,'任务修改',110,3,'#','','',1,0,'F','0','0','monitor:job:edit','#','admin','2024-09-22 12:35:16','',NULL,''),(1052,'任务删除',110,4,'#','','',1,0,'F','0','0','monitor:job:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1053,'状态修改',110,5,'#','','',1,0,'F','0','0','monitor:job:changeStatus','#','admin','2024-09-22 12:35:16','',NULL,''),(1054,'任务导出',110,6,'#','','',1,0,'F','0','0','monitor:job:export','#','admin','2024-09-22 12:35:16','',NULL,''),(1055,'生成查询',116,1,'#','','',1,0,'F','0','0','tool:gen:query','#','admin','2024-09-22 12:35:16','',NULL,''),(1056,'生成修改',116,2,'#','','',1,0,'F','0','0','tool:gen:edit','#','admin','2024-09-22 12:35:16','',NULL,''),(1057,'生成删除',116,3,'#','','',1,0,'F','0','0','tool:gen:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(1058,'导入代码',116,4,'#','','',1,0,'F','0','0','tool:gen:import','#','admin','2024-09-22 12:35:16','',NULL,''),(1059,'预览代码',116,5,'#','','',1,0,'F','0','0','tool:gen:preview','#','admin','2024-09-22 12:35:16','',NULL,''),(1060,'生成代码',116,6,'#','','',1,0,'F','0','0','tool:gen:code','#','admin','2024-09-22 12:35:16','',NULL,''),(1061,'错误日志',108,3,'errorlog','monitor/errorlog/index','',1,0,'C','0','0','monitor:errorlog:list','bug','admin','2024-09-22 12:35:16','',NULL,''),(2000,'租户管理',1,0,'tenant','system/tenant/index','',1,0,'C','0','0','system:tenant:list','international','admin','2024-09-22 12:35:16','',NULL,'租户管理菜单'),(2001,'租户管理查询',2000,1,'#','','',1,0,'F','0','0','system:tenant:query','#','admin','2024-09-22 12:35:16','',NULL,''),(2002,'租户管理新增',2000,2,'#','','',1,0,'F','0','0','system:tenant:add','#','admin','2024-09-22 12:35:16','',NULL,''),(2003,'租户管理修改',2000,3,'#','','',1,0,'F','0','0','system:tenant:edit','#','admin','2024-09-22 12:35:16','',NULL,''),(2004,'租户管理删除',2000,4,'#','','',1,0,'F','0','0','system:tenant:remove','#','admin','2024-09-22 12:35:16','',NULL,''),(2005,'租户管理导出',2000,5,'#','','',1,0,'F','0','0','system:tenant:export','#','admin','2024-09-22 12:35:16','',NULL,''),(2039,'终端',0,0,'terminal',NULL,NULL,1,0,'M','0','0',NULL,'#','admin','2024-10-12 06:16:29','',NULL,''),(2040,'平台配置',2039,52,'platform','terminal/platform/index',NULL,1,0,'C','0','0','','#','admin','2024-10-12 06:18:03','admin','2024-10-13 16:11:03',''),(2041,'用户管理',2039,51,'user','terminal/user/index',NULL,1,0,'C','0','0','','#','admin','2024-10-12 08:29:32','admin','2024-10-13 16:10:56',''),(2042,'称重上报',2039,11,'weigh','terminal/weigh/index',NULL,1,0,'C','0','0',NULL,'#','admin','2024-10-12 19:17:45','',NULL,''),(2043,'数据暂存',2039,21,'storage','terminal/storage/index',NULL,1,0,'C','0','0',NULL,'#','admin','2024-10-13 14:26:42','',NULL,''),(2044,'电子台账',2039,31,'ledger','terminal/ledger/index',NULL,1,0,'C','0','0','','#','admin','2024-10-13 15:04:53','admin','2024-10-13 15:11:13',''),(2045,'出库台账',2039,32,'ledger-t2','terminal/ledger/t2',NULL,1,0,'C','0','0','','#','admin','2024-10-13 15:58:03','admin','2024-10-13 15:58:49',''),(2046,'取消称重台账',2039,33,'ledger-t3','terminal/ledger/t3',NULL,1,0,'C','0','0','','#','admin','2024-10-13 15:58:31','admin','2024-10-13 15:58:55',''),(2047,'出库',2039,41,'outbound','terminal/outbound/index',NULL,1,0,'C','0','0',NULL,'#','admin','2024-10-13 16:11:22','',NULL,''),(2048,'危废查询',2039,42,'waste','terminal/waste/index',NULL,1,0,'C','0','0',NULL,'#','admin','2024-10-13 16:19:52','',NULL,''),(2049,'库存统计',2039,34,'databoard','terminal/databoard/index',NULL,1,0,'C','0','0',NULL,'#','admin','2024-10-20 00:10:39','',NULL,''),(2050,'称重配置',2039,53,'platform-weigh','terminal/platform/weigh',NULL,1,0,'C','0','0',NULL,'#','admin','2024-11-07 03:49:58','',NULL,'');
/*!40000 ALTER TABLE `sys_menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_notice`
--

DROP TABLE IF EXISTS `sys_notice`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_notice` (
  `notice_id` int(4) NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` varchar(50) NOT NULL COMMENT '公告标题',
  `notice_type` char(1) NOT NULL COMMENT '公告类型（1通知 2公告）',
  `notice_content` longblob COMMENT '公告内容',
  `status` char(1) DEFAULT '0' COMMENT '公告状态（0正常 1关闭）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`notice_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='通知公告表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_notice`
--

LOCK TABLES `sys_notice` WRITE;
/*!40000 ALTER TABLE `sys_notice` DISABLE KEYS */;
/*!40000 ALTER TABLE `sys_notice` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_oper_log`
--

DROP TABLE IF EXISTS `sys_oper_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_oper_log` (
  `oper_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `title` varchar(50) DEFAULT '' COMMENT '模块标题',
  `business_type` int(2) DEFAULT '0' COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` varchar(200) DEFAULT '' COMMENT '方法名称',
  `request_method` varchar(10) DEFAULT '' COMMENT '请求方式',
  `operator_type` int(1) DEFAULT '0' COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `oper_name` varchar(50) DEFAULT '' COMMENT '操作人员',
  `dept_name` varchar(50) DEFAULT '' COMMENT '部门名称',
  `oper_url` varchar(255) DEFAULT '' COMMENT '请求URL',
  `oper_ip` varchar(128) DEFAULT '' COMMENT '主机地址',
  `oper_location` varchar(255) DEFAULT '' COMMENT '操作地点',
  `oper_param` varchar(2000) DEFAULT '' COMMENT '请求参数',
  `json_result` varchar(2000) DEFAULT '' COMMENT '返回参数',
  `status` int(1) DEFAULT '0' COMMENT '操作状态（0正常 1异常）',
  `error_msg` varchar(2000) DEFAULT '' COMMENT '错误消息',
  `oper_time` datetime DEFAULT NULL COMMENT '操作时间',
  `cost_time` bigint(20) DEFAULT '0' COMMENT '消耗时间',
  PRIMARY KEY (`oper_id`) USING BTREE,
  KEY `idx_sys_oper_log_bt` (`business_type`) USING BTREE,
  KEY `idx_sys_oper_log_s` (`status`) USING BTREE,
  KEY `idx_sys_oper_log_ot` (`oper_time`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=361 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='操作日志记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_oper_log`
--

LOCK TABLES `sys_oper_log` WRITE;
/*!40000 ALTER TABLE `sys_oper_log` DISABLE KEYS */;
INSERT INTO `sys_oper_log` VALUES (321,'用户管理',3,'com.ruoyi.web.controller.system.SysUserController.remove()','DELETE',1,'admin','研发部门','/system/user/3','127.0.0.1','内网IP','{}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-03-29 16:30:52',86),(322,'用户管理',1,'com.ruoyi.web.controller.system.SysUserController.add()','POST',1,'admin','研发部门','/system/user','127.0.0.1','内网IP','{\"admin\":false,\"createBy\":\"admin\",\"nickName\":\"温州弗迪电池有限公司\",\"params\":{},\"postIds\":[],\"roleIds\":[],\"status\":\"0\",\"userId\":4,\"userName\":\"温州弗迪电池有限公司\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-03-29 16:31:50',281),(323,'平台配置',1,'com.ruoyi.basic.controller.HwPlatformConfigController.add()','POST',1,'admin','研发部门','/basic/config','127.0.0.1','内网IP','{\"content\":\"{\\\"tpOpenId\\\":\\\"gm1504c49ukaoo2a19adut0vxyspe91s\\\",\\\"enterprise\\\":\\\"温州弗迪电池有限公司\\\",\\\"bciName\\\":\\\"温州弗迪电池有限公司\\\",\\\"tpwUserName\\\":\\\"WZfd2024\\\",\\\"bciOpenId\\\":\\\"tjmggjnnlvd326ziuz5wsr6zjq06b2f5\\\"}\",\"createBy\":\"admin\",\"createTime\":\"2025-03-29 16:32:47\",\"defFlag\":\"温州弗迪电池有限公司\",\"flag\":\"浙江\",\"id\":5,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-03-29 16:32:47\",\"userId\":\"1,4\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-03-29 16:32:47',119),(324,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"1\",\"containerSize\":\"1\",\"containerType\":\"0\",\"createBy\":\"\",\"dangerFeature\":\"T,In\",\"dangerSituation\":\"\",\"dangerous\":\"乙醇、石墨、导电剂、粘合剂等\",\"emergencyMeasure\":\"有害成分\",\"flag\":\"浙江\",\"id\":44,\"ledgerId\":\"2025055\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"主要成分\",\"name\":\"沾染危化品的废弃物\",\"params\":{},\"pattern\":\"SS\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554956,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025055,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"900-041-49\\\",\\\"wpdName\\\":\\\"沾染危化品的废弃物\\\",\\\"wpdHarmful\\\":\\\"乙醇、石墨、导电剂、粘合剂等\\\",\\\"wpdFeature\\\":\\\"T,In\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-03-29 16:33:40\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-03-29 16:33:40',47),(325,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-03-29 16:33:56\",\"id\":11,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-03-29 16:33:56\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":227,\"wasteSourceName\":\"检测车间\",\"weight\":0.0}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-03-29 16:33:56\",\"id\":11,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-03-29 16:33:56\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":227,\"wasteSourceName\":\"检测车间\",\"weight\":0.0}}',0,NULL,'2025-03-29 16:33:58',1133),(326,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-03-29 16:35:50\",\"id\":12,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-03-29 16:35:50\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":228,\"wasteSourceName\":\"叠装车间\",\"weight\":0.0}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-03-29 16:35:50\",\"id\":12,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-03-29 16:35:50\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":228,\"wasteSourceName\":\"叠装车间\",\"weight\":0.0}}',0,NULL,'2025-03-29 16:35:51',1119),(327,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-04-02 15:50:25\",\"id\":13,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-02 15:50:25\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.009}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-04-02 15:50:25\",\"id\":13,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-02 15:50:25\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.009}}',0,NULL,'2025-04-02 15:50:26',1379),(328,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"bigNo\":\"HW06\",\"containerMaterial\":\"2\",\"containerSize\":\"4\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"T,I\",\"dangerSituation\":\"\",\"dangerous\":\"废电解液\",\"emergencyMeasure\":\"废电解液\",\"flag\":\"浙江\",\"id\":34,\"ledgerId\":\"2025047\",\"littleNo\":\"900-404-06\",\"mainComponents\":\"废电解液\",\"name\":\"废电解液\",\"params\":{},\"pattern\":\"G\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554946,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025047,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW06\\\",\\\"wpdScode\\\":\\\"900-404-06\\\",\\\"wpdName\\\":\\\"废电解液\\\",\\\"wpdHarmful\\\":\\\"废电解液\\\",\\\"wpdFeature\\\":\\\"T,I\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-03 13:22:01\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-04-03 13:22:01',16),(329,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW06\",\"containerMaterial\":\"2\",\"containerSize\":\"4\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"T,I\",\"dangerSituation\":\"\",\"dangerous\":\"废电解液\",\"emergencyMeasure\":\"废电解液\",\"flag\":\"浙江\",\"id\":34,\"ledgerId\":\"2025047\",\"littleNo\":\"900-404-06\",\"mainComponents\":\"废电解液\",\"name\":\"废电解液\",\"params\":{},\"pattern\":\"G\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554946,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025047,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW06\\\",\\\"wpdScode\\\":\\\"900-404-06\\\",\\\"wpdName\\\":\\\"废电解液\\\",\\\"wpdHarmful\\\":\\\"废电解液\\\",\\\"wpdFeature\\\":\\\"T,I\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-03 13:22:07\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-04-03 13:22:07',23),(330,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"bigNo\":\"HW49\",\"containerMaterial\":\"2\",\"containerSize\":\"4\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"In,T\",\"dangerSituation\":\"\",\"dangerous\":\"残留有机物\",\"emergencyMeasure\":\"残留有机物\",\"flag\":\"浙江\",\"id\":39,\"ledgerId\":\"2025046\",\"littleNo\":\"772-006-49\",\"mainComponents\":\"残留有机物\",\"name\":\"蒸馏残渣\",\"params\":{},\"pattern\":\"L\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554951,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025046,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"772-006-49\\\",\\\"wpdName\\\":\\\"蒸馏残渣\\\",\\\"wpdHarmful\\\":\\\"残留有机物\\\",\\\"wpdFeature\\\":\\\"In,T\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-03 13:25:24\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-04-03 13:25:25',16),(331,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"bigNo\":\"HW49\",\"containerMaterial\":\"9\",\"containerSize\":\"3\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"T,In\",\"dangerSituation\":\"\",\"dangerous\":\"化学品沾染\",\"emergencyMeasure\":\"化学品沾染等\",\"flag\":\"浙江\",\"id\":41,\"ledgerId\":\"2025053\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"化学品\",\"name\":\"废周转桶\",\"params\":{},\"pattern\":\"S\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554953,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025053,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"900-041-49\\\",\\\"wpdName\\\":\\\"废周转桶\\\",\\\"wpdHarmful\\\":\\\"化学品沾染\\\",\\\"wpdFeature\\\":\\\"T,In\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-03 13:27:56\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-04-03 13:27:56',17),(332,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"1\",\"containerSize\":\"1\",\"containerType\":\"0\",\"createBy\":\"\",\"dangerFeature\":\"T,In\",\"dangerSituation\":\"\",\"dangerous\":\"乙醇、石墨、导电剂、粘合剂等\",\"emergencyMeasure\":\"石墨,乙醇,导电剂,粘合剂等\",\"flag\":\"浙江\",\"id\":44,\"ledgerId\":\"2025055\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"石墨,乙醇,导电剂,粘合剂等\",\"name\":\"沾染危化品的废弃物\",\"params\":{},\"pattern\":\"SS\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554956,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025055,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"900-041-49\\\",\\\"wpdName\\\":\\\"沾染危化品的废弃物\\\",\\\"wpdHarmful\\\":\\\"乙醇、石墨、导电剂、粘合剂等\\\",\\\"wpdFeature\\\":\\\"T,In\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-05 16:36:18\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-04-05 16:36:18',20),(333,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"1\",\"containerSize\":\"1\",\"containerType\":\"0\",\"createBy\":\"\",\"dangerFeature\":\"T,In\",\"dangerSituation\":\"\",\"dangerous\":\"乙醇、石墨、导电剂、粘合剂等\",\"emergencyMeasure\":\"石墨,乙醇,导电剂,粘合剂等\",\"flag\":\"浙江\",\"id\":44,\"ledgerId\":\"2025055\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"石墨,乙醇,导电剂,粘合剂等\",\"name\":\"沾染危化品的废弃物\",\"params\":{},\"pattern\":\"SS\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554956,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025055,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"900-041-49\\\",\\\"wpdName\\\":\\\"沾染危化品的废弃物\\\",\\\"wpdHarmful\\\":\\\"乙醇、石墨、导电剂、粘合剂等\\\",\\\"wpdFeature\\\":\\\"T,In\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-05 16:37:18\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-04-05 16:37:18',19),(334,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"1\",\"containerSize\":\"1\",\"containerType\":\"0\",\"createBy\":\"\",\"dangerFeature\":\"T,In\",\"dangerSituation\":\"\",\"dangerous\":\"乙醇、石墨、导电剂、粘合剂等\",\"emergencyMeasure\":\"石墨,乙醇,导电剂,粘合剂等\",\"flag\":\"浙江\",\"id\":44,\"ledgerId\":\"2025055\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"石墨,乙醇,导电剂,粘合剂等\",\"name\":\"沾染危化品的废弃物\",\"params\":{},\"pattern\":\"SS\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554956,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025055,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"900-041-49\\\",\\\"wpdName\\\":\\\"沾染危化品的废弃物\\\",\\\"wpdHarmful\\\":\\\"乙醇、石墨、导电剂、粘合剂等\\\",\\\"wpdFeature\\\":\\\"T,In\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-05 16:37:39\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-04-05 16:37:39',17),(335,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW06\",\"containerMaterial\":\"2\",\"containerSize\":\"4\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"T,I\",\"dangerSituation\":\"\",\"dangerous\":\"废电解液\",\"emergencyMeasure\":\"废电解液\",\"flag\":\"浙江\",\"id\":34,\"ledgerId\":\"2025047\",\"littleNo\":\"900-404-06\",\"mainComponents\":\"废电解液\",\"name\":\"废电解液\",\"params\":{},\"pattern\":\"L\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554946,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025047,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW06\\\",\\\"wpdScode\\\":\\\"900-404-06\\\",\\\"wpdName\\\":\\\"废电解液\\\",\\\"wpdHarmful\\\":\\\"废电解液\\\",\\\"wpdFeature\\\":\\\"T,I\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-22 18:07:48\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-04-22 18:07:48',82),(336,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"bigNo\":\"HW08\",\"containerMaterial\":\"1\",\"containerSize\":\"3\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"T,I\",\"dangerSituation\":\"\",\"dangerous\":\"废矿物油\",\"emergencyMeasure\":\"废矿物油\",\"flag\":\"浙江\",\"id\":37,\"ledgerId\":\"2025049\",\"littleNo\":\"900-249-08\",\"mainComponents\":\"废矿物油\",\"name\":\"废润滑油,废机油\",\"params\":{},\"pattern\":\"L\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554949,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025049,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW08\\\",\\\"wpdScode\\\":\\\"900-249-08\\\",\\\"wpdName\\\":\\\"废润滑油,废机油\\\",\\\"wpdHarmful\\\":\\\"废矿物油\\\",\\\"wpdFeature\\\":\\\"T,I\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-22 18:39:16\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-04-22 18:39:16',19),(337,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW08\",\"containerMaterial\":\"1\",\"containerSize\":\"9\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"T,I\",\"dangerSituation\":\"\",\"dangerous\":\"废矿物油\",\"emergencyMeasure\":\"废矿物油\",\"flag\":\"浙江\",\"id\":37,\"ledgerId\":\"2025049\",\"littleNo\":\"900-249-08\",\"mainComponents\":\"废矿物油\",\"name\":\"废润滑油,废机油\",\"params\":{},\"pattern\":\"L\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554949,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025049,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW08\\\",\\\"wpdScode\\\":\\\"900-249-08\\\",\\\"wpdName\\\":\\\"废润滑油,废机油\\\",\\\"wpdHarmful\\\":\\\"废矿物油\\\",\\\"wpdFeature\\\":\\\"T,I\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-22 18:39:29\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-04-22 18:39:29',16),(338,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-04-26 14:24:18\",\"id\":14,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-26 14:24:18\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":227,\"wasteSourceName\":\"检测车间\",\"weight\":0.0}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-04-26 14:24:18\",\"id\":14,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-04-26 14:24:18\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":227,\"wasteSourceName\":\"检测车间\",\"weight\":0.0}}',0,NULL,'2025-04-26 14:24:23',5202),(339,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-11 13:28:03\",\"id\":15,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-11 13:28:03\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":227,\"wasteSourceName\":\"检测车间\",\"weight\":0.018}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-11 13:28:03\",\"id\":15,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-11 13:28:03\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":227,\"wasteSourceName\":\"检测车间\",\"weight\":0.018}}',0,NULL,'2025-07-11 13:28:07',3877),(340,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-18 09:53:42\",\"id\":16,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-18 09:53:42\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.253}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-18 09:53:42\",\"id\":16,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-18 09:53:42\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.253}}',0,NULL,'2025-07-18 09:53:46',3726),(341,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"2\",\"containerSize\":\"1\",\"containerType\":\"1\",\"createBy\":\"\",\"dangerFeature\":\"T,In\",\"dangerSituation\":\"\",\"dangerous\":\"乙醇、石墨、导电剂、粘合剂等\",\"emergencyMeasure\":\"石墨,乙醇,导电剂,粘合剂等\",\"flag\":\"浙江\",\"id\":44,\"ledgerId\":\"2025055\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"石墨,乙醇,导电剂,粘合剂等\",\"name\":\"沾染危化品的废弃物\",\"params\":{},\"pattern\":\"SS\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554956,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025055,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"900-041-49\\\",\\\"wpdName\\\":\\\"沾染危化品的废弃物\\\",\\\"wpdHarmful\\\":\\\"乙醇、石墨、导电剂、粘合剂等\\\",\\\"wpdFeature\\\":\\\"T,In\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-19 19:51:13\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-07-19 19:51:13',89),(342,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"2\",\"containerSize\":\"1\",\"containerType\":\"1\",\"createBy\":\"\",\"dangerFeature\":\"T,In\",\"dangerSituation\":\"\",\"dangerous\":\"乙醇、石墨、导电剂、粘合剂等\",\"emergencyMeasure\":\"石墨,乙醇,导电剂,粘合剂等\",\"flag\":\"浙江\",\"id\":44,\"ledgerId\":\"2025055\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"石墨,乙醇,导电剂,粘合剂等\",\"name\":\"沾染危化品的废弃物\",\"params\":{},\"pattern\":\"S\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554956,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025055,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"900-041-49\\\",\\\"wpdName\\\":\\\"沾染危化品的废弃物\\\",\\\"wpdHarmful\\\":\\\"乙醇、石墨、导电剂、粘合剂等\\\",\\\"wpdFeature\\\":\\\"T,In\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 09:58:03\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-07-23 09:58:03',97),(343,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW06\",\"containerMaterial\":\"2\",\"containerSize\":\"4\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"T,I\",\"dangerSituation\":\"\",\"dangerous\":\"废电解液\",\"emergencyMeasure\":\"废电解液\",\"flag\":\"浙江\",\"id\":34,\"ledgerId\":\"2025047\",\"littleNo\":\"900-404-06\",\"mainComponents\":\"废电解液\",\"name\":\"废电解液\",\"params\":{},\"pattern\":\"L\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554946,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025047,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW06\\\",\\\"wpdScode\\\":\\\"900-404-06\\\",\\\"wpdName\\\":\\\"废电解液\\\",\\\"wpdHarmful\\\":\\\"废电解液\\\",\\\"wpdFeature\\\":\\\"T,I\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 09:58:46\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-07-23 09:58:46',17),(344,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"bigNo\":\"HW49\",\"containerMaterial\":\"2\",\"containerSize\":\"4\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"In,T\",\"dangerSituation\":\"\",\"dangerous\":\"残留有机物\",\"emergencyMeasure\":\"残留有机物\",\"flag\":\"浙江\",\"id\":39,\"ledgerId\":\"2025046\",\"littleNo\":\"772-006-49\",\"mainComponents\":\"残留有机物\",\"name\":\"蒸馏残渣\",\"params\":{},\"pattern\":\"L\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554951,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025046,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"772-006-49\\\",\\\"wpdName\\\":\\\"蒸馏残渣\\\",\\\"wpdHarmful\\\":\\\"残留有机物\\\",\\\"wpdFeature\\\":\\\"In,T\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 09:58:56\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-07-23 09:58:56',17),(345,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"9\",\"containerSize\":\"3\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"T,In\",\"dangerSituation\":\"\",\"dangerous\":\"化学品沾染\",\"emergencyMeasure\":\"化学品沾染等\",\"flag\":\"浙江\",\"id\":41,\"ledgerId\":\"2025053\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"化学品\",\"name\":\"废周转桶\",\"params\":{},\"pattern\":\"S\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554953,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025053,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"900-041-49\\\",\\\"wpdName\\\":\\\"废周转桶\\\",\\\"wpdHarmful\\\":\\\"化学品沾染\\\",\\\"wpdFeature\\\":\\\"T,In\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 09:59:25\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-07-23 09:59:26',15),(346,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:35:35\",\"id\":17,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:35:35\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.153}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:35:35\",\"id\":17,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:35:35\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.153}}',0,NULL,'2025-07-23 14:35:35',287),(347,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:36:05\",\"id\":18,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:36:05\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.153}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:36:05\",\"id\":18,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:36:05\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.153}}',0,NULL,'2025-07-23 14:36:10',5209),(348,'入库记录',3,'com.ruoyi.business.controller.WarehouseRecordController.remove()','DELETE',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/17','127.0.0.1','内网IP','{}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-07-23 14:37:19',26),(349,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:39:00\",\"id\":19,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:39:00\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.176}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:39:00\",\"id\":19,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:39:00\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.176}}',0,NULL,'2025-07-23 14:39:03',3036),(350,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:41:37\",\"id\":20,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:41:37\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.134}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:41:37\",\"id\":20,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:41:37\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.134}}',0,NULL,'2025-07-23 14:41:40',3127),(351,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:44:06\",\"id\":21,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:44:06\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.108}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:44:06\",\"id\":21,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:44:06\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.108}}',0,NULL,'2025-07-23 14:44:09',2870),(352,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:46:44\",\"id\":22,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:46:44\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.156}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:46:44\",\"id\":22,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:46:44\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.156}}',0,NULL,'2025-07-23 14:46:47',3168),(353,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:48:50\",\"id\":23,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:48:50\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.08}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:48:50\",\"id\":23,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:48:50\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.08}}',0,NULL,'2025-07-23 14:48:54',3937),(354,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:52:23\",\"id\":24,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:52:23\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.157}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:52:23\",\"id\":24,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:52:23\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.157}}',0,NULL,'2025-07-23 14:52:27',3272),(355,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:56:39\",\"id\":25,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:56:39\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.113}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:56:39\",\"id\":25,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:56:39\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.113}}',0,NULL,'2025-07-23 14:56:42',3076),(356,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:58:16\",\"id\":26,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:58:16\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.135}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-23 14:58:16\",\"id\":26,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 14:58:16\",\"wasteId\":44,\"wasteName\":\"沾染危化品的废弃物\",\"wasteSourceId\":231,\"wasteSourceName\":\"制片车间\",\"weight\":0.135}}',0,NULL,'2025-07-23 14:58:20',3057),(357,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"2\",\"containerSize\":\"3\",\"containerType\":\"1\",\"createBy\":\"\",\"dangerFeature\":\"T,In\",\"dangerSituation\":\"\",\"dangerous\":\"乙醇、石墨、导电剂、粘合剂等\",\"emergencyMeasure\":\"石墨,乙醇,导电剂,粘合剂等\",\"flag\":\"浙江\",\"id\":44,\"ledgerId\":\"2025055\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"石墨,乙醇,导电剂,粘合剂等\",\"name\":\"沾染危化品的废弃物\",\"params\":{},\"pattern\":\"S\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554956,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025055,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"900-041-49\\\",\\\"wpdName\\\":\\\"沾染危化品的废弃物\\\",\\\"wpdHarmful\\\":\\\"乙醇、石墨、导电剂、粘合剂等\\\",\\\"wpdFeature\\\":\\\"T,In\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 15:59:58\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-07-23 15:59:59',106),(358,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'温州弗迪电池有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"9\",\"containerSize\":\"3\",\"containerType\":\"1\",\"createBy\":\"\",\"dangerFeature\":\"T,In\",\"dangerSituation\":\"\",\"dangerous\":\"乙醇、石墨、导电剂、粘合剂等\",\"emergencyMeasure\":\"石墨,乙醇,导电剂,粘合剂等\",\"flag\":\"浙江\",\"id\":44,\"ledgerId\":\"2025055\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"石墨,乙醇,导电剂,粘合剂等\",\"name\":\"沾染危化品的废弃物\",\"params\":{},\"pattern\":\"S\",\"planId\":\"652443\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3554956,\\\"wpiId\\\":652443,\\\"wlpgId\\\":2025055,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"900-041-49\\\",\\\"wpdName\\\":\\\"沾染危化品的废弃物\\\",\\\"wpdHarmful\\\":\\\"乙醇、石墨、导电剂、粘合剂等\\\",\\\"wpdFeature\\\":\\\"T,In\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-23 16:00:17\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-07-23 16:00:17',49),(359,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-24 08:49:13\",\"id\":27,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-24 08:49:13\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"叠装车间\",\"weight\":1.231}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-24 08:49:13\",\"id\":27,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-24 08:49:13\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"叠装车间\",\"weight\":1.231}}',0,NULL,'2025-07-24 08:49:18',5101),(360,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'温州弗迪电池有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-24 08:55:38\",\"id\":28,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-24 08:55:38\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":230,\"wasteSourceName\":\"叠装车间\",\"weight\":1.126}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"温州弗迪电池有限公司\",\"createTime\":\"2025-07-24 08:55:38\",\"id\":28,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危险废物贮存场\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"温州弗迪电池有限公司\",\"updateTime\":\"2025-07-24 08:55:38\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":230,\"wasteSourceName\":\"叠装车间\",\"weight\":1.126}}',0,NULL,'2025-07-24 08:55:41',3368);
/*!40000 ALTER TABLE `sys_oper_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_post`
--

DROP TABLE IF EXISTS `sys_post`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_post` (
  `post_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
  `post_code` varchar(64) NOT NULL COMMENT '岗位编码',
  `post_name` varchar(50) NOT NULL COMMENT '岗位名称',
  `post_sort` int(4) NOT NULL COMMENT '显示顺序',
  `status` char(1) NOT NULL COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`post_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='岗位信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_post`
--

LOCK TABLES `sys_post` WRITE;
/*!40000 ALTER TABLE `sys_post` DISABLE KEYS */;
INSERT INTO `sys_post` VALUES (1,'ceo','董事长',1,'0','admin','2024-09-22 12:35:15','',NULL,''),(2,'se','项目经理',2,'0','admin','2024-09-22 12:35:15','',NULL,''),(3,'hr','人力资源',3,'0','admin','2024-09-22 12:35:15','',NULL,''),(4,'user','普通员工',4,'0','admin','2024-09-22 12:35:15','',NULL,'');
/*!40000 ALTER TABLE `sys_post` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_role`
--

DROP TABLE IF EXISTS `sys_role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_role` (
  `role_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(30) NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) NOT NULL COMMENT '角色权限字符串',
  `role_sort` int(4) NOT NULL COMMENT '显示顺序',
  `data_scope` char(1) DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `menu_check_strictly` tinyint(1) DEFAULT '1' COMMENT '菜单树选择项是否关联显示',
  `dept_check_strictly` tinyint(1) DEFAULT '1' COMMENT '部门树选择项是否关联显示',
  `status` char(1) NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='角色信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_role`
--

LOCK TABLES `sys_role` WRITE;
/*!40000 ALTER TABLE `sys_role` DISABLE KEYS */;
INSERT INTO `sys_role` VALUES (1,'超级管理员','admin',1,'1',1,1,'0','0','admin','2024-09-22 12:35:15','',NULL,'超级管理员'),(2,'普通角色','common',2,'2',1,1,'0','0','admin','2024-09-22 12:35:15','',NULL,'普通角色');
/*!40000 ALTER TABLE `sys_role` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_role_dept`
--

DROP TABLE IF EXISTS `sys_role_dept`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_role_dept` (
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `dept_id` bigint(20) NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`,`dept_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='角色和部门关联表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_role_dept`
--

LOCK TABLES `sys_role_dept` WRITE;
/*!40000 ALTER TABLE `sys_role_dept` DISABLE KEYS */;
INSERT INTO `sys_role_dept` VALUES (2,100),(2,101),(2,105);
/*!40000 ALTER TABLE `sys_role_dept` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_role_menu`
--

DROP TABLE IF EXISTS `sys_role_menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_role_menu` (
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `menu_id` bigint(20) NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`,`menu_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='角色和菜单关联表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_role_menu`
--

LOCK TABLES `sys_role_menu` WRITE;
/*!40000 ALTER TABLE `sys_role_menu` DISABLE KEYS */;
INSERT INTO `sys_role_menu` VALUES (2,1),(2,2),(2,3),(2,4),(2,100),(2,101),(2,102),(2,103),(2,104),(2,105),(2,106),(2,107),(2,108),(2,109),(2,110),(2,111),(2,112),(2,113),(2,114),(2,115),(2,116),(2,117),(2,500),(2,501),(2,1000),(2,1001),(2,1002),(2,1003),(2,1004),(2,1005),(2,1006),(2,1007),(2,1008),(2,1009),(2,1010),(2,1011),(2,1012),(2,1013),(2,1014),(2,1015),(2,1016),(2,1017),(2,1018),(2,1019),(2,1020),(2,1021),(2,1022),(2,1023),(2,1024),(2,1025),(2,1026),(2,1027),(2,1028),(2,1029),(2,1030),(2,1031),(2,1032),(2,1033),(2,1034),(2,1035),(2,1036),(2,1037),(2,1038),(2,1039),(2,1040),(2,1041),(2,1042),(2,1043),(2,1044),(2,1045),(2,1046),(2,1047),(2,1048),(2,1049),(2,1050),(2,1051),(2,1052),(2,1053),(2,1054),(2,1055),(2,1056),(2,1057),(2,1058),(2,1059),(2,1060);
/*!40000 ALTER TABLE `sys_role_menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_tenant`
--

DROP TABLE IF EXISTS `sys_tenant`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_tenant` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '租户编号',
  `tenant_name` varchar(64) NOT NULL COMMENT '租户名称',
  `jdbc_url` varchar(512) NOT NULL COMMENT '数据库链接',
  `jdbc_username` varchar(64) NOT NULL COMMENT '数据库用户名',
  `jdbc_password` varchar(64) NOT NULL COMMENT '数据库密码',
  `expire_date` datetime NOT NULL COMMENT '过期时间',
  `status` varchar(64) NOT NULL COMMENT '状态',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `tenant_name` (`tenant_name`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='租户信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_tenant`
--

LOCK TABLES `sys_tenant` WRITE;
/*!40000 ALTER TABLE `sys_tenant` DISABLE KEYS */;
/*!40000 ALTER TABLE `sys_tenant` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_user`
--

DROP TABLE IF EXISTS `sys_user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_user` (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `wx_open_id` varchar(32) DEFAULT NULL COMMENT '微信公众平台唯一标识',
  `dept_id` bigint(20) DEFAULT NULL COMMENT '部门ID',
  `user_name` varchar(30) NOT NULL COMMENT '用户账号',
  `nick_name` varchar(30) NOT NULL COMMENT '用户昵称',
  `user_type` varchar(2) DEFAULT '00' COMMENT '用户类型（00系统用户）',
  `email` varchar(50) DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) DEFAULT '' COMMENT '手机号码',
  `sex` char(1) DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(256) DEFAULT '' COMMENT '头像地址',
  `password` varchar(100) DEFAULT '' COMMENT '密码',
  `status` char(1) DEFAULT '0' COMMENT '帐号状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` varchar(128) DEFAULT '' COMMENT '最后登录IP',
  `login_date` datetime DEFAULT NULL COMMENT '最后登录时间',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='用户信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_user`
--

LOCK TABLES `sys_user` WRITE;
/*!40000 ALTER TABLE `sys_user` DISABLE KEYS */;
INSERT INTO `sys_user` VALUES (1,NULL,103,'admin','管理员','00','peng_hongru@163.com','15888888888','1','','$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2','0','0','127.0.0.1','2025-03-29 16:30:43','admin','2024-09-22 12:35:15','','2025-03-29 16:30:43','管理员'),(2,NULL,105,'test','测试员','00','peng_hongru@163.com','15666666666','1','','$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2','0','0','127.0.0.1','2024-09-22 12:35:15','admin','2024-09-22 12:35:15','',NULL,'测试员'),(3,NULL,NULL,'无为弗迪电池有限公司','无为弗迪电池有限公司','00','','15555486112','0','','$2a$10$yeH9qst25qefgnLAyOvQeODe7p19Smn0cYs8PkNozT5fFansmOfre','0','2','127.0.0.1','2025-01-07 14:20:33','admin','2024-12-20 11:45:28','admin','2025-01-07 14:20:32',NULL),(4,NULL,NULL,'温州弗迪电池有限公司','温州弗迪电池有限公司','00','','','0','','$2a$10$SlDDghpUZ2jvy2z7/eTRLOEHX72Ccqn5ynTK7dkGWaLhi9l9TuDg2','0','0','127.0.0.1','2025-07-22 13:15:22','admin','2025-03-29 16:31:50','','2025-07-22 13:15:22',NULL);
/*!40000 ALTER TABLE `sys_user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_user_post`
--

DROP TABLE IF EXISTS `sys_user_post`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_user_post` (
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `post_id` bigint(20) NOT NULL COMMENT '岗位ID',
  PRIMARY KEY (`user_id`,`post_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='用户与岗位关联表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_user_post`
--

LOCK TABLES `sys_user_post` WRITE;
/*!40000 ALTER TABLE `sys_user_post` DISABLE KEYS */;
INSERT INTO `sys_user_post` VALUES (1,1),(2,2);
/*!40000 ALTER TABLE `sys_user_post` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_user_role`
--

DROP TABLE IF EXISTS `sys_user_role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_user_role` (
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`,`role_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='用户和角色关联表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_user_role`
--

LOCK TABLES `sys_user_role` WRITE;
/*!40000 ALTER TABLE `sys_user_role` DISABLE KEYS */;
INSERT INTO `sys_user_role` VALUES (1,1),(2,2);
/*!40000 ALTER TABLE `sys_user_role` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-07-24 17:11:21
