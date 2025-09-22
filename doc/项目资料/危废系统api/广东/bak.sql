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
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='平台配置表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hw_platform_config`
--

LOCK TABLES `hw_platform_config` WRITE;
/*!40000 ALTER TABLE `hw_platform_config` DISABLE KEYS */;
INSERT INTO `hw_platform_config` VALUES (5,'4','广东','{\"enterprise\":\"汕尾比亚迪电子有限公司\",\"token\":\"fde10c82a361fafdc9f6ee74ca77bbdb\",\"key\":\"SWZ00002\",\"ckjbr\":\"柯衍标\",\"ysjbr\":\"柯衍标\",\"zcjbr\":\"柯衍标\"}','汕尾比亚迪电子有限公司','admin','2025-08-22 14:51:57','admin','2025-08-22 15:45:45'),(6,'1,5','广东','{\"enterprise\":\"汕尾比亚迪实业有限公司\",\"ckjbr\":\"柯衍标\",\"ysjbr\":\"柯衍标\",\"zcjbr\":\"柯衍标\",\"token\":\"371dc6aacd2efa4d71e974831dbe1c80\",\"key\":\"SWZ00001\"}','汕尾比亚迪实业有限公司','admin','2025-08-25 08:58:02','admin','2025-08-25 08:58:02');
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
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='贮存表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hw_storage`
--

LOCK TABLES `hw_storage` WRITE;
/*!40000 ALTER TABLE `hw_storage` DISABLE KEYS */;
INSERT INTO `hw_storage` VALUES (3,5,'','危废仓','','','','TS001','','','','','700','','','广东','{\"scssmc\":\"危废仓\",\"scssbh\":\"TS001\",\"scnl\":\"700\",\"lyczfsxl\":\"\"}','',NULL,'',NULL),(4,6,'','危废仓','','','','TS001','','','','','700','S02-贮存仓库','','广东','{\"scssmc\":\"危废仓\",\"scssbh\":\"TS001\",\"scnl\":\"700\",\"lyczfsxl\":\"S02-贮存仓库\"}','',NULL,'',NULL);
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
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='入库记录表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hw_warehouse_record`
--

LOCK TABLES `hw_warehouse_record` WRITE;
/*!40000 ALTER TABLE `hw_warehouse_record` DISABLE KEYS */;
INSERT INTO `hw_warehouse_record` VALUES (21,6,81,'废沾染物',4,'危废仓',0,'-','2025-08-25 09:05:03','3','0','1','吨',0.13,'{\"ewmwb\":\"GF797E7B73797E7B727B7E7B7E7F7F7B7B7B7B7B794B\",\"rkpch\":\"HWRK2025082509050626DWQGRN1X\",\"rkBasicSid\":\"1756083906193OBD5F1R6\",\"szsbm\":\"91441500MA4UNCRK5Q00090004149202508250001\",\"cspch\":\"HWCS20250825090503971HN17NRO\",\"rkWasteSid\":\"1756083906685X16GLV1A\",\"sid\":\"17560839044356ENJJR4S\"}',NULL,0,NULL,'汕尾比亚迪实业有限公司','2025-08-25 09:05:04','汕尾比亚迪实业有限公司','2025-08-25 09:05:04');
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
) ENGINE=InnoDB AUTO_INCREMENT=84 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='危废表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hw_waste`
--

LOCK TABLES `hw_waste` WRITE;
/*!40000 ALTER TABLE `hw_waste` DISABLE KEYS */;
INSERT INTO `hw_waste` VALUES (34,5,'','含油污泥','HW08','251-003-08','石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）','毒性','','','半固态','废矿物油与含矿物油废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"半固态\",\"fwxxmc\":\"含油污泥\",\"year\":\"2025\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）\",\"yhwz\":\"油\",\"remark\":\"\",\"id\":\"1747642076109EOEOGMW4\",\"bzfs\":\"桶装\",\"fwxldm\":\"251-003-08\"}',NULL,'',NULL,'',NULL),(35,5,'','含油废液','HW08','900-249-08','其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物','毒性,易燃性','','','液态','废矿物油与含矿物油废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"含油废液\",\"year\":\"2025\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"yhwz\":\"废油\",\"remark\":\"\",\"id\":\"1747642076141OYJXQ24D\",\"bzfs\":\"桶装\",\"fwxldm\":\"900-249-08\"}',NULL,'',NULL,'',NULL),(36,5,'','废矿物油','HW08','900-249-08','其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物','毒性,易燃性','','','液态','废矿物油与含矿物油废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"废矿物油\",\"year\":\"2025\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"yhwz\":\"油\",\"remark\":\"\",\"id\":\"1747642076175IY91KCCB\",\"bzfs\":\"桶装\",\"fwxldm\":\"900-249-08\"}',NULL,'',NULL,'',NULL),(37,5,'','废切削液','HW09','900-006-09','使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液','毒性','','','液态','油/水、烃/水混合物或乳化液','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"废切削液\",\"year\":\"2025\",\"fwdlmc\":\"油/水、烃/水混合物或乳化液\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW09\",\"fwxlmc\":\"使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液\",\"yhwz\":\"废脱模剂\",\"remark\":\"\",\"id\":\"1747642076245LUYK66DZ\",\"bzfs\":\"槽车\",\"fwxldm\":\"900-006-09\"}',NULL,'',NULL,'',NULL),(38,5,'','废水处理污泥','HW17','336-064-17','金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）','毒性,腐蚀性','','','固态','表面处理废物','','\\','','\\','\\','\\',NULL,'1','9','4','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废水处理污泥\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"yhwz\":\"油\",\"remark\":\"\",\"id\":\"17476420763357BMEEVGJ\",\"bzfs\":\"袋装\",\"fwxldm\":\"336-064-17\"}','Y','',NULL,'汕尾比亚迪电子有限公司','2025-08-22 15:34:16'),(39,5,'','清池污泥','HW17','336-064-17','金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）','毒性,腐蚀性','','','固态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"清池污泥\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"yhwz\":\"油漆，机油\",\"remark\":\"\",\"id\":\"1747642076378C8JQA1T6\",\"bzfs\":\"袋装\",\"fwxldm\":\"336-064-17\"}',NULL,'',NULL,'',NULL),(40,5,'','酸洗废水','HW17','336-064-17','金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）','毒性,腐蚀性','','','液态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"酸洗废水\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"yhwz\":\"氟离子\",\"remark\":\"\",\"id\":\"17476420764033XJU7LFR\",\"bzfs\":\"桶装\",\"fwxldm\":\"336-064-17\"}',NULL,'',NULL,'',NULL),(41,5,'','废灯管','HW29','900-023-29','生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥','毒性','','','固态','含汞废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废灯管\",\"year\":\"2025\",\"fwdlmc\":\"含汞废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW29\",\"fwxlmc\":\"生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥\",\"yhwz\":\"汞\",\"remark\":\"\",\"id\":\"1747642076445NUBGH67X\",\"bzfs\":\"箱装\",\"fwxldm\":\"900-023-29\"}',NULL,'',NULL,'',NULL),(42,5,'','废含油杂物','HW49','900-041-49','含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质','毒性,感染性','','','固态','其他废物','','/','','/','/','/',NULL,'9','9','9','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废含油杂物\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"yhwz\":\"油漆，机油\",\"remark\":\"\",\"id\":\"1747642076502PAGP59Y9\",\"bzfs\":\"桶装\",\"fwxldm\":\"900-041-49\"}','N','',NULL,'汕尾比亚迪电子有限公司','2025-08-22 15:07:44'),(43,5,'','废有机溶剂','HW06','900-404-06','工业生产中作为清洗剂、萃取剂、溶剂或者反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或者多种上述溶剂的混合/调和溶剂','毒性,易燃性,反应性','','','液态','废有机溶剂与含有机溶剂废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂\",\"year\":\"2025\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或者反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或者多种上述溶剂的混合/调和溶剂\",\"yhwz\":\"废洗枪水、油漆\",\"remark\":\"\",\"id\":\"17476420765367XJP4X5I\",\"bzfs\":\"桶装\",\"fwxldm\":\"900-404-06\"}',NULL,'',NULL,'',NULL),(44,5,'','废油漆渣','HW12','900-252-12','使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中过喷漆雾湿法捕集产生的漆渣、以及喷涂工位和管道清理过程产生的落地漆渣','毒性,易燃性','','','固态','染料、涂料废物','','\\','','\\','\\','\\',NULL,'2','9','3','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆渣\",\"year\":\"2025\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中过喷漆雾湿法捕集产生的漆渣、以及喷涂工位和管道清理过程产生的落地漆渣\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"1747642076560U4QCD4PK\",\"bzfs\":\"桶装\",\"fwxldm\":\"900-252-12\"}','Y','',NULL,'汕尾比亚迪电子有限公司','2025-08-22 15:13:00'),(45,5,'','报废油漆','HW12','900-252-12','使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中过喷漆雾湿法捕集产生的漆渣、以及喷涂工位和管道清理过程产生的落地漆渣','毒性,易燃性','','','半固态','染料、涂料废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"半固态\",\"fwxxmc\":\"报废油漆\",\"year\":\"2025\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中过喷漆雾湿法捕集产生的漆渣、以及喷涂工位和管道清理过程产生的落地漆渣\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"1747642076594LPLO9K8U\",\"bzfs\":\"密封\",\"fwxldm\":\"900-252-12\"}',NULL,'',NULL,'',NULL),(46,5,'','废过滤棉','HW49','900-041-49','含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质','毒性,感染性','','','固态','其他废物','','/','','/','/','/',NULL,'1','9','4','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废过滤棉\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"1747642076613BR3S76BF\",\"bzfs\":\"密封\",\"fwxldm\":\"900-041-49\"}','Y','',NULL,'汕尾比亚迪电子有限公司','2025-08-22 15:03:43'),(47,5,'','废包装桶','HW49','900-041-49','含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质','毒性,感染性','','','固态','其他废物','','\\','','\\','\\','\\',NULL,'9','9','4','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废包装桶\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"yhwz\":\"有机溶剂\",\"remark\":\"\",\"id\":\"17476420766252NOEAVNS\",\"bzfs\":\"密封\",\"fwxldm\":\"900-041-49\"}','Y','',NULL,'汕尾比亚迪电子有限公司','2025-08-22 15:31:29'),(48,5,'','废活性炭','HW49','900-039-49','烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）','毒性','','','固态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废活性炭\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）\",\"yhwz\":\"活性炭\",\"remark\":\"\",\"id\":\"1747642076639VH22NBB7\",\"bzfs\":\"密封\",\"fwxldm\":\"900-039-49\"}',NULL,'',NULL,'',NULL),(49,5,'','废油漆空桶','HW49','900-041-49','含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质','毒性,感染性','','','固态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆空桶\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"1747642076654AU3CUGQL\",\"bzfs\":\"箱装\",\"fwxldm\":\"900-041-49\"}',NULL,'',NULL,'',NULL),(50,5,'','废沾染物','HW49','900-041-49','含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质','毒性,感染性','','','固态','其他废物','','\\','','\\','\\','\\',NULL,'1','9','4','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废沾染物\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"17476420766746KJGN613\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-041-49\"}','Y','',NULL,'汕尾比亚迪电子有限公司','2025-08-22 15:13:36'),(51,5,'','废有机溶剂（废洗枪水）','HW06','900-402-06','工业生产中作为清洗剂、萃取剂、溶剂或者反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或者多种上述溶剂的混合/调和溶剂','毒性,易燃性,反应性','','','液态','废有机溶剂与含有机溶剂废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂（废洗枪水）\",\"year\":\"2025\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或者反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或者多种上述溶剂的混合/调和溶剂\",\"yhwz\":\"废洗枪水、油漆\",\"remark\":\"\",\"id\":\"1747642076695P7GBEUMN\",\"bzfs\":\"桶装\",\"fwxldm\":\"900-402-06\"}',NULL,'',NULL,'',NULL),(52,5,'','报废化学品','HW49','900-047-49','生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等','毒性,腐蚀性,易燃性,反应性,感染性','','','固态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"报废化学品\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,腐蚀性,易燃性,反应性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"17476420767291Q1G0VHO\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-047-49\"}',NULL,'',NULL,'',NULL),(53,5,'','清洗废液','HW17','336-064-17','金属或者塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）','毒性,腐蚀性','','','液态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"清洗废液\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或者塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"yhwz\":\"氟\",\"remark\":\"\",\"id\":\"1747642076751D9FP7FK6\",\"bzfs\":\"桶装\",\"fwxldm\":\"336-064-17\"}',NULL,'',NULL,'',NULL),(54,6,'','废洗枪水','HW06','900-402-06','工业生产中作为清洗剂、萃取剂、溶剂或者反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或者多种上述溶剂的混合/调和溶剂','毒性,易燃性,反应性','','','液态','废有机溶剂与含有机溶剂废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"废洗枪水\",\"year\":\"2025\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或者反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或者多种上述溶剂的混合/调和溶剂\",\"yhwz\":\"洗枪水\",\"remark\":\"\",\"id\":\"1748331987396INV6GYAI\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-402-06\"}',NULL,'',NULL,'',NULL),(55,6,'','废电解液','HW06','900-404-06','工业生产中作为清洗剂、萃取剂、溶剂或者反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或者多种上述溶剂的混合/调和溶剂','毒性,易燃性,腐蚀性','','','液态','废有机溶剂与含有机溶剂废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"废电解液\",\"year\":\"2025\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,腐蚀性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或者反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或者多种上述溶剂的混合/调和溶剂\",\"yhwz\":\"溶剂\",\"remark\":\"\",\"id\":\"1748331987407ECBM6EHX\",\"bzfs\":\"桶装\",\"fwxldm\":\"900-404-06\"}',NULL,'',NULL,'',NULL),(56,6,'','含油废液','HW08','900-249-08','其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物','毒性,易燃性','','','液态','废矿物油与含矿物油废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"含油废液\",\"year\":\"2025\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"yhwz\":\"油\",\"remark\":\"\",\"id\":\"1748331987418RMAIH01S\",\"bzfs\":\"桶装\",\"fwxldm\":\"900-249-08\"}',NULL,'',NULL,'',NULL),(57,6,'','含油污泥','HW08','251-003-08','石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）','毒性','','','半固态','废矿物油与含矿物油废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"半固态\",\"fwxxmc\":\"含油污泥\",\"year\":\"2025\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）\",\"yhwz\":\"油\",\"remark\":\"\",\"id\":\"17483319874304BVTYZWV\",\"bzfs\":\"桶装\",\"fwxldm\":\"251-003-08\"}',NULL,'',NULL,'',NULL),(58,6,'','废矿物油','HW08','900-249-08','其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物','毒性,易燃性','','','液态','废矿物油与含矿物油废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"废矿物油\",\"year\":\"2025\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"yhwz\":\"机油\",\"remark\":\"\",\"id\":\"1748331987442WCLHOKKX\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-249-08\"}',NULL,'',NULL,'',NULL),(59,6,'','废切削液','HW09','900-006-09','使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液','毒性','','','液态','油/水、烃/水混合物或乳化液','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"废切削液\",\"year\":\"2025\",\"fwdlmc\":\"油/水、烃/水混合物或乳化液\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW09\",\"fwxlmc\":\"使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液\",\"yhwz\":\"油\",\"remark\":\"\",\"id\":\"1748331987460IJ0MLXJF\",\"bzfs\":\"桶装\",\"fwxldm\":\"900-006-09\"}',NULL,'',NULL,'',NULL),(60,6,'','废油漆渣','HW12','900-252-12','使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中过喷漆雾湿法捕集产生的漆渣、以及喷涂工位和管道清理过程产生的落地漆渣','毒性,易燃性','','','固态','染料、涂料废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆渣\",\"year\":\"2025\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中过喷漆雾湿法捕集产生的漆渣、以及喷涂工位和管道清理过程产生的落地漆渣\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"17483319874770YFIZ3OJ\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-252-12\"}',NULL,'',NULL,'',NULL),(61,6,'','报废树脂','HW13','900-014-13','废弃的粘合剂和密封剂（不包括水基型和热熔型粘合剂和密封剂）','毒性','','','固态','有机树脂类废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"报废树脂\",\"year\":\"2025\",\"fwdlmc\":\"有机树脂类废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW13\",\"fwxlmc\":\"废弃的粘合剂和密封剂（不包括水基型和热熔型粘合剂和密封剂）\",\"yhwz\":\"树脂\",\"remark\":\"\",\"id\":\"17483319874906228SO37\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-014-13\"}',NULL,'',NULL,'',NULL),(62,6,'','废水处理污泥（电镀）','HW17','336-054-17','使用镍和电镀化学品进行镀镍产生的废槽液、槽渣和废水处理污泥','毒性','','','固态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废水处理污泥（电镀）\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"使用镍和电镀化学品进行镀镍产生的废槽液、槽渣和废水处理污泥\",\"yhwz\":\"镍\",\"remark\":\"\",\"id\":\"1748331987503EY65K1CL\",\"bzfs\":\"袋装\",\"fwxldm\":\"336-054-17\"}',NULL,'',NULL,'',NULL),(63,6,'','表面处理废液','HW17','336-055-17','使用镀镍液进行镀镍产生的废槽液、槽渣和废水处理污泥','毒性','','','液态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"表面处理废液\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"使用镀镍液进行镀镍产生的废槽液、槽渣和废水处理污泥\",\"yhwz\":\"化学镍\",\"remark\":\"\",\"id\":\"1748331987520F3IG32DO\",\"bzfs\":\"桶装\",\"fwxldm\":\"336-055-17\"}',NULL,'',NULL,'',NULL),(64,6,'','表面处理废物','HW17','336-058-17','使用镀铜液进行化学镀铜产生的废槽液、槽渣和废水处理污泥','毒性','','','液态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"表面处理废物\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"使用镀铜液进行化学镀铜产生的废槽液、槽渣和废水处理污泥\",\"yhwz\":\"铜\",\"remark\":\"\",\"id\":\"17483319875340L5B7KJC\",\"bzfs\":\"桶装\",\"fwxldm\":\"336-058-17\"}',NULL,'',NULL,'',NULL),(65,6,'','废水处理污泥','HW17','336-064-17','金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）','毒性,腐蚀性','','','半固态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"半固态\",\"fwxxmc\":\"废水处理污泥\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"yhwz\":\"废水处理站污泥\",\"remark\":\"\",\"id\":\"1748331987544Q0WTNAET\",\"bzfs\":\"袋装\",\"fwxldm\":\"336-064-17\"}',NULL,'',NULL,'',NULL),(66,6,'','表面处理废液','HW17','336-064-17','金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）','毒性,腐蚀性','','','液态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"表面处理废液\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"yhwz\":\"氟离子\",\"remark\":\"\",\"id\":\"1748331987559J15OMME8\",\"bzfs\":\"桶装\",\"fwxldm\":\"336-064-17\"}',NULL,'',NULL,'',NULL),(67,6,'','酸洗废水','HW17','336-064-17','金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）','毒性,腐蚀性','','','液态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"酸洗废水\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"yhwz\":\"硝酸\",\"remark\":\"\",\"id\":\"1748331987570SFGWP41P\",\"bzfs\":\"桶装\",\"fwxldm\":\"336-064-17\"}',NULL,'',NULL,'',NULL),(68,6,'','废活性炭','HW49','900-039-49','烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）','毒性','','','固态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废活性炭\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）\",\"yhwz\":\"活性炭\",\"remark\":\"\",\"id\":\"1748331987581EEBH9VTI\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-039-49\"}',NULL,'',NULL,'',NULL),(69,6,'','废包装桶','HW49','900-041-49','含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质','毒性,感染性','','','固态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废包装桶\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"yhwz\":\"油漆、树脂、有机溶剂\",\"remark\":\"\",\"id\":\"1748331987592UFPHIZ3K\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-041-49\"}',NULL,'',NULL,'',NULL),(70,6,'','废含油杂物','HW49','900-041-49','含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质','毒性,感染性','','','固态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废含油杂物\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"1748331987602XEKNLU8R\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-041-49\"}',NULL,'',NULL,'',NULL),(71,6,'','废过滤棉','HW49','900-041-49','含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质','毒性,感染性','','','固态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废过滤棉\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"1748331987612R9KP418N\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-041-49\"}',NULL,'',NULL,'',NULL),(72,6,'','废油漆空桶','HW49','900-041-49','含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质','毒性,感染性','','','固态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆空桶\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"1748331987624HNW29H3Q\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-041-49\"}',NULL,'',NULL,'',NULL),(73,6,'','废水检测废液','HW49','900-047-49','生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等','毒性,腐蚀性,易燃性,反应性,感染性','','','液态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"废水检测废液\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,腐蚀性,易燃性,反应性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等\",\"yhwz\":\"重金属\",\"remark\":\"\",\"id\":\"1748331987635UXWN25QV\",\"bzfs\":\"桶装\",\"fwxldm\":\"900-047-49\"}',NULL,'',NULL,'',NULL),(74,6,'','报废危险化学品','HW49','900-047-49','生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等','毒性,腐蚀性,易燃性,反应性,感染性','','','半固态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"半固态\",\"fwxxmc\":\"报废危险化学品\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,腐蚀性,易燃性,反应性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"17483319876456U91FTO7\",\"bzfs\":\"密封\",\"fwxldm\":\"900-047-49\"}',NULL,'',NULL,'',NULL),(75,6,'','报废线路板','HW49','900-045-49','废电路板（包括已拆除或未拆除元器件的废弃电路板），及废电路板拆解过程产生的废弃CPU、显卡、声卡、内存、含电解液的电容器、含金等贵金属的连接件','毒性','','','固态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"报废线路板\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"废电路板（包括已拆除或未拆除元器件的废弃电路板），及废电路板拆解过程产生的废弃CPU、显卡、声卡、内存、含电解液的电容器、含金等贵金属的连接件\",\"yhwz\":\"重金属\",\"remark\":\"\",\"id\":\"1748331987655E8WLTCL7\",\"bzfs\":\"箱装\",\"fwxldm\":\"900-045-49\"}',NULL,'',NULL,'',NULL),(76,6,'','无铜边框料','HW49','900-045-49','废电路板（包括已拆除或未拆除元器件的废弃电路板），及废电路板拆解过程产生的废弃CPU、显卡、声卡、内存、含电解液的电容器、含金等贵金属的连接件','毒性','','','固态','其他废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"无铜边框料\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"废电路板（包括已拆除或未拆除元器件的废弃电路板），及废电路板拆解过程产生的废弃CPU、显卡、声卡、内存、含电解液的电容器、含金等贵金属的连接件\",\"yhwz\":\"重金属\",\"remark\":\"\",\"id\":\"1748331987667ST4CRNP5\",\"bzfs\":\"箱装\",\"fwxldm\":\"900-045-49\"}',NULL,'',NULL,'',NULL),(77,6,'','表面处理废物','HW17','336-064-17','金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）','毒性,腐蚀性','','','半固态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"半固态\",\"fwxxmc\":\"表面处理废物\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"yhwz\":\"氟离子\",\"remark\":\"\",\"id\":\"1748331987677QN7IM4FA\",\"bzfs\":\"袋装\",\"fwxldm\":\"336-064-17\"}',NULL,'',NULL,'',NULL),(78,6,'','化学镍废液','HW17','336-055-17','使用镀镍液进行镀镍产生的废槽液、槽渣和废水处理污泥','毒性','','','液态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"化学镍废液\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"使用镀镍液进行镀镍产生的废槽液、槽渣和废水处理污泥\",\"yhwz\":\"化学镍\",\"remark\":\"\",\"id\":\"17483319876887Q4LRO6E\",\"bzfs\":\"桶装\",\"fwxldm\":\"336-055-17\"}',NULL,'',NULL,'',NULL),(79,6,'','含铜废液','HW17','336-058-17','使用镀铜液进行化学镀铜产生的废槽液、槽渣和废水处理污泥','毒性','','','液态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"含铜废液\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"使用镀铜液进行化学镀铜产生的废槽液、槽渣和废水处理污泥\",\"yhwz\":\"铜离子\",\"remark\":\"\",\"id\":\"1748331987702STG4A8RV\",\"bzfs\":\"桶装\",\"fwxldm\":\"336-058-17\"}',NULL,'',NULL,'',NULL),(80,6,'','含氟废液','HW17','336-064-17','金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）','毒性,腐蚀性','','','液态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"含氟废液\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"yhwz\":\"氟离子\",\"remark\":\"\",\"id\":\"1748331987714WHCJWO9L\",\"bzfs\":\"桶装\",\"fwxldm\":\"336-064-17\"}',NULL,'',NULL,'',NULL),(81,6,'','废沾染物','HW49','900-041-49','含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质','毒性,感染性','','','固态','其他废物','','/','','/','/','/',NULL,'1','9','9','广东','{\"fwxz\":\"固态\",\"fwxxmc\":\"废沾染物\",\"year\":\"2025\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"yhwz\":\"油漆\",\"remark\":\"\",\"id\":\"1748331987727STHR3HE4\",\"bzfs\":\"袋装\",\"fwxldm\":\"900-041-49\"}','Y','',NULL,'汕尾比亚迪实业有限公司','2025-08-25 09:03:48'),(82,6,'','银蚀刻液','HW17','336-064-17','金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）','毒性,腐蚀性','','','液态','表面处理废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"银蚀刻液\",\"year\":\"2025\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"yhwz\":\"银、铜\",\"remark\":\"\",\"id\":\"1748331987737LVH0HK2S\",\"bzfs\":\"槽车\",\"fwxldm\":\"336-064-17\"}',NULL,'',NULL,'',NULL),(83,6,'','含铜废液','HW22','398-051-22','铜板蚀刻过程中产生的废蚀刻液和废水处理污泥','毒性,腐蚀性','','','液态','含铜废物','','','','',NULL,NULL,NULL,'','','','广东','{\"fwxz\":\"液态\",\"fwxxmc\":\"含铜废液\",\"year\":\"2025\",\"fwdlmc\":\"含铜废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW22\",\"fwxlmc\":\"铜板蚀刻过程中产生的废蚀刻液和废水处理污泥\",\"yhwz\":\"铜\",\"remark\":\"\",\"id\":\"1748331987749XMBE0WZ0\",\"bzfs\":\"桶装\",\"fwxldm\":\"398-051-22\"}',NULL,'',NULL,'',NULL);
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
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='产废源表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hw_waste_source`
--

LOCK TABLES `hw_waste_source` WRITE;
/*!40000 ALTER TABLE `hw_waste_source` DISABLE KEYS */;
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
) ENGINE=InnoDB AUTO_INCREMENT=194 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='系统访问记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_logininfor`
--

LOCK TABLES `sys_logininfor` WRITE;
/*!40000 ALTER TABLE `sys_logininfor` DISABLE KEYS */;
INSERT INTO `sys_logininfor` VALUES (168,'汕尾比亚迪电子有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-22 14:49:17'),(169,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-22 14:49:31'),(170,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-22 14:52:17'),(171,'汕尾比亚迪电子有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-22 14:52:27'),(172,'汕尾比亚迪电子有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-22 15:43:55'),(173,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-22 15:44:07'),(174,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-22 15:45:52'),(175,'汕尾比亚迪电子有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-22 15:46:00'),(176,'汕尾比亚迪电子有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-22 16:34:48'),(177,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','1','用户不存在/密码错误','2025-08-22 16:35:03'),(178,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','1','用户不存在/密码错误','2025-08-22 16:35:17'),(179,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-22 16:35:51'),(180,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-22 16:36:07'),(181,'汕尾比亚迪电子有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-22 16:36:14'),(182,'汕尾比亚迪电子有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-22 16:47:38'),(183,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-22 16:47:47'),(184,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-22 16:48:10'),(185,'汕尾比亚迪电子有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-22 16:48:17'),(186,'汕尾比亚迪电子有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-25 08:55:25'),(187,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-25 08:55:41'),(188,'admin','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-25 08:58:18'),(189,'汕尾比亚迪实业有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-25 08:58:26'),(190,'汕尾比亚迪实业有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-25 09:09:23'),(191,'汕尾比亚迪电子有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-25 09:09:31'),(192,'汕尾比亚迪电子有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','退出成功','2025-08-25 09:23:39'),(193,'汕尾比亚迪实业有限公司','127.0.0.1','内网IP','Chrome 10','Windows 7','0','登录成功','2025-08-25 09:23:49');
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
) ENGINE=InnoDB AUTO_INCREMENT=348 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='操作日志记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_oper_log`
--

LOCK TABLES `sys_oper_log` WRITE;
/*!40000 ALTER TABLE `sys_oper_log` DISABLE KEYS */;
INSERT INTO `sys_oper_log` VALUES (321,'用户管理',3,'com.ruoyi.web.controller.system.SysUserController.remove()','DELETE',1,'admin','研发部门','/system/user/3','127.0.0.1','内网IP','{}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 14:49:47',56),(322,'用户管理',1,'com.ruoyi.web.controller.system.SysUserController.add()','POST',1,'admin','研发部门','/system/user','127.0.0.1','内网IP','{\"admin\":false,\"createBy\":\"admin\",\"nickName\":\"汕尾比亚迪电子有限公司\",\"params\":{},\"postIds\":[],\"roleIds\":[],\"status\":\"0\",\"userId\":4,\"userName\":\"汕尾比亚迪电子有限公司\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 14:50:49',259),(323,'平台配置',1,'com.ruoyi.basic.controller.HwPlatformConfigController.add()','POST',1,'admin','研发部门','/basic/config','127.0.0.1','内网IP','{\"content\":\"{\\\"enterprise\\\":\\\"汕尾比亚迪电子有限公司\\\",\\\"token\\\":\\\"fde10c82a361fafdc9f6ee74ca77bbdb\\\",\\\"key\\\":\\\"SWZ00002\\\"}\",\"createBy\":\"admin\",\"createTime\":\"2025-08-22 14:51:57\",\"defFlag\":\"汕尾比亚迪电子有限公司\",\"flag\":\"广东\",\"id\":5,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-08-22 14:51:57\",\"userId\":\"1,4\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 14:51:57',26),(324,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'汕尾比亚迪电子有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"9\",\"containerSize\":\"9\",\"containerType\":\"9\",\"createBy\":\"\",\"dangerFeature\":\"毒性,感染性\",\"dangerSituation\":\"\",\"dangerous\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"emergencyMeasure\":\"/\",\"flag\":\"广东\",\"id\":42,\"ledgerId\":\"\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"/\",\"name\":\"废含油杂物\",\"params\":{},\"pattern\":\"固态\",\"planId\":\"\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"fwxz\\\":\\\"固态\\\",\\\"fwxxmc\\\":\\\"废含油杂物\\\",\\\"year\\\":\\\"2025\\\",\\\"fwdlmc\\\":\\\"其他废物\\\",\\\"fwtx\\\":\\\"毒性,感染性\\\",\\\"fwdldm\\\":\\\"HW49\\\",\\\"fwxlmc\\\":\\\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\\\",\\\"yhwz\\\":\\\"油漆，机油\\\",\\\"remark\\\":\\\"\\\",\\\"id\\\":\\\"1747642076502PAGP59Y9\\\",\\\"bzfs\\\":\\\"桶装\\\",\\\"fwxldm\\\":\\\"900-041-49\\\"}\",\"productionName\":\"/\",\"productionNo\":\"/\",\"type\":\"其他废物\",\"unit\":\"\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 14:54:02\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 14:54:02',60),(325,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-22 14:59:32\",\"id\":11,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 14:59:32\",\"wasteId\":42,\"wasteName\":\"废含油杂物\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.032}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-22 14:59:32\",\"id\":11,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 14:59:32\",\"wasteId\":42,\"wasteName\":\"废含油杂物\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.032}}',0,NULL,'2025-08-22 14:59:32',113),(326,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'汕尾比亚迪电子有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"9\",\"containerSize\":\"4\",\"containerType\":\"1\",\"createBy\":\"\",\"dangerFeature\":\"毒性,感染性\",\"dangerSituation\":\"\",\"dangerous\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"emergencyMeasure\":\"/\",\"flag\":\"广东\",\"id\":46,\"ledgerId\":\"\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"/\",\"name\":\"废过滤棉\",\"params\":{},\"pattern\":\"固态\",\"planId\":\"\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"fwxz\\\":\\\"固态\\\",\\\"fwxxmc\\\":\\\"废过滤棉\\\",\\\"year\\\":\\\"2025\\\",\\\"fwdlmc\\\":\\\"其他废物\\\",\\\"fwtx\\\":\\\"毒性,感染性\\\",\\\"fwdldm\\\":\\\"HW49\\\",\\\"fwxlmc\\\":\\\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\\\",\\\"yhwz\\\":\\\"油漆\\\",\\\"remark\\\":\\\"\\\",\\\"id\\\":\\\"1747642076613BR3S76BF\\\",\\\"bzfs\\\":\\\"密封\\\",\\\"fwxldm\\\":\\\"900-041-49\\\"}\",\"productionName\":\"/\",\"productionNo\":\"/\",\"type\":\"其他废物\",\"unit\":\"\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 15:03:42\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 15:03:42',21),(327,'入库记录',3,'com.ruoyi.business.controller.WarehouseRecordController.remove()','DELETE',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/11','127.0.0.1','内网IP','{}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 15:06:25',12),(328,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'汕尾比亚迪电子有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"N\",\"bigNo\":\"HW49\",\"containerMaterial\":\"9\",\"containerSize\":\"9\",\"containerType\":\"9\",\"createBy\":\"\",\"dangerFeature\":\"毒性,感染性\",\"dangerSituation\":\"\",\"dangerous\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"emergencyMeasure\":\"/\",\"flag\":\"广东\",\"id\":42,\"ledgerId\":\"\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"/\",\"name\":\"废含油杂物\",\"params\":{},\"pattern\":\"固态\",\"planId\":\"\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"fwxz\\\":\\\"固态\\\",\\\"fwxxmc\\\":\\\"废含油杂物\\\",\\\"year\\\":\\\"2025\\\",\\\"fwdlmc\\\":\\\"其他废物\\\",\\\"fwtx\\\":\\\"毒性,感染性\\\",\\\"fwdldm\\\":\\\"HW49\\\",\\\"fwxlmc\\\":\\\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\\\",\\\"yhwz\\\":\\\"油漆，机油\\\",\\\"remark\\\":\\\"\\\",\\\"id\\\":\\\"1747642076502PAGP59Y9\\\",\\\"bzfs\\\":\\\"桶装\\\",\\\"fwxldm\\\":\\\"900-041-49\\\"}\",\"productionName\":\"/\",\"productionNo\":\"/\",\"type\":\"其他废物\",\"unit\":\"\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 15:07:43\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 15:07:43',15),(329,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'汕尾比亚迪电子有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW12\",\"containerMaterial\":\"9\",\"containerSize\":\"3\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"毒性,易燃性\",\"dangerSituation\":\"\",\"dangerous\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中过喷漆雾湿法捕集产生的漆渣、以及喷涂工位和管道清理过程产生的落地漆渣\",\"emergencyMeasure\":\"\\\\\",\"flag\":\"广东\",\"id\":44,\"ledgerId\":\"\",\"littleNo\":\"900-252-12\",\"mainComponents\":\"\\\\\",\"name\":\"废油漆渣\",\"params\":{},\"pattern\":\"固态\",\"planId\":\"\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"fwxz\\\":\\\"固态\\\",\\\"fwxxmc\\\":\\\"废油漆渣\\\",\\\"year\\\":\\\"2025\\\",\\\"fwdlmc\\\":\\\"染料、涂料废物\\\",\\\"fwtx\\\":\\\"毒性,易燃性\\\",\\\"fwdldm\\\":\\\"HW12\\\",\\\"fwxlmc\\\":\\\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中过喷漆雾湿法捕集产生的漆渣、以及喷涂工位和管道清理过程产生的落地漆渣\\\",\\\"yhwz\\\":\\\"油漆\\\",\\\"remark\\\":\\\"\\\",\\\"id\\\":\\\"1747642076560U4QCD4PK\\\",\\\"bzfs\\\":\\\"桶装\\\",\\\"fwxldm\\\":\\\"900-252-12\\\"}\",\"productionName\":\"\\\\\",\"productionNo\":\"\\\\\",\"type\":\"染料、涂料废物\",\"unit\":\"\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 15:12:59\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 15:12:59',21),(330,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'汕尾比亚迪电子有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"9\",\"containerSize\":\"4\",\"containerType\":\"1\",\"createBy\":\"\",\"dangerFeature\":\"毒性,感染性\",\"dangerSituation\":\"\",\"dangerous\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"emergencyMeasure\":\"\\\\\",\"flag\":\"广东\",\"id\":50,\"ledgerId\":\"\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"\\\\\",\"name\":\"废沾染物\",\"params\":{},\"pattern\":\"固态\",\"planId\":\"\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"fwxz\\\":\\\"固态\\\",\\\"fwxxmc\\\":\\\"废沾染物\\\",\\\"year\\\":\\\"2025\\\",\\\"fwdlmc\\\":\\\"其他废物\\\",\\\"fwtx\\\":\\\"毒性,感染性\\\",\\\"fwdldm\\\":\\\"HW49\\\",\\\"fwxlmc\\\":\\\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\\\",\\\"yhwz\\\":\\\"油漆\\\",\\\"remark\\\":\\\"\\\",\\\"id\\\":\\\"17476420766746KJGN613\\\",\\\"bzfs\\\":\\\"袋装\\\",\\\"fwxldm\\\":\\\"900-041-49\\\"}\",\"productionName\":\"\\\\\",\"productionNo\":\"\\\\\",\"type\":\"其他废物\",\"unit\":\"\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 15:13:36\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 15:13:36',17),(331,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'汕尾比亚迪电子有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"9\",\"containerSize\":\"4\",\"containerType\":\"9\",\"createBy\":\"\",\"dangerFeature\":\"毒性,感染性\",\"dangerSituation\":\"\",\"dangerous\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"emergencyMeasure\":\"\\\\\",\"flag\":\"广东\",\"id\":47,\"ledgerId\":\"\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"\\\\\",\"name\":\"废包装桶\",\"params\":{},\"pattern\":\"固态\",\"planId\":\"\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"fwxz\\\":\\\"固态\\\",\\\"fwxxmc\\\":\\\"废包装桶\\\",\\\"year\\\":\\\"2025\\\",\\\"fwdlmc\\\":\\\"其他废物\\\",\\\"fwtx\\\":\\\"毒性,感染性\\\",\\\"fwdldm\\\":\\\"HW49\\\",\\\"fwxlmc\\\":\\\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\\\",\\\"yhwz\\\":\\\"有机溶剂\\\",\\\"remark\\\":\\\"\\\",\\\"id\\\":\\\"17476420766252NOEAVNS\\\",\\\"bzfs\\\":\\\"密封\\\",\\\"fwxldm\\\":\\\"900-041-49\\\"}\",\"productionName\":\"\\\\\",\"productionNo\":\"\\\\\",\"type\":\"其他废物\",\"unit\":\"\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 15:31:28\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 15:31:28',24),(332,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'汕尾比亚迪电子有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW17\",\"containerMaterial\":\"9\",\"containerSize\":\"4\",\"containerType\":\"1\",\"createBy\":\"\",\"dangerFeature\":\"毒性,腐蚀性\",\"dangerSituation\":\"\",\"dangerous\":\"金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"emergencyMeasure\":\"\\\\\",\"flag\":\"广东\",\"id\":38,\"ledgerId\":\"\",\"littleNo\":\"336-064-17\",\"mainComponents\":\"\\\\\",\"name\":\"废水处理污泥\",\"params\":{},\"pattern\":\"固态\",\"planId\":\"\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"fwxz\\\":\\\"固态\\\",\\\"fwxxmc\\\":\\\"废水处理污泥\\\",\\\"year\\\":\\\"2025\\\",\\\"fwdlmc\\\":\\\"表面处理废物\\\",\\\"fwtx\\\":\\\"毒性,腐蚀性\\\",\\\"fwdldm\\\":\\\"HW17\\\",\\\"fwxlmc\\\":\\\"金属或塑料表面酸（碱）洗、除油、除锈（不包括喷砂除锈）、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\\\",\\\"yhwz\\\":\\\"油\\\",\\\"remark\\\":\\\"\\\",\\\"id\\\":\\\"17476420763357BMEEVGJ\\\",\\\"bzfs\\\":\\\"袋装\\\",\\\"fwxldm\\\":\\\"336-064-17\\\"}\",\"productionName\":\"\\\\\",\"productionNo\":\"\\\\\",\"type\":\"表面处理废物\",\"unit\":\"\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 15:34:15\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 15:34:15',16),(333,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-22 15:37:56\",\"id\":12,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 15:37:56\",\"wasteId\":47,\"wasteName\":\"废包装桶\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}',NULL,1,'平台配置不能为空,请完善平台配置','2025-08-22 15:37:56',87),(334,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-22 15:40:36\",\"id\":13,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 15:40:36\",\"wasteId\":46,\"wasteName\":\"废过滤棉\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}',NULL,1,'平台配置不能为空,请完善平台配置','2025-08-22 15:40:36',87),(335,'平台配置',2,'com.ruoyi.basic.controller.HwPlatformConfigController.edit()','PUT',1,'admin','研发部门','/basic/config','127.0.0.1','内网IP','{\"content\":\"{\\\"enterprise\\\":\\\"汕尾比亚迪电子有限公司\\\",\\\"token\\\":\\\"fde10c82a361fafdc9f6ee74ca77bbdb\\\",\\\"key\\\":\\\"SWZ00002\\\",\\\"ckjbr\\\":\\\"柯衍标\\\",\\\"ysjbr\\\":\\\"柯衍标\\\",\\\"zcjbr\\\":\\\"柯衍标\\\"}\",\"createBy\":\"admin\",\"createTime\":\"2025-08-22 14:51:57\",\"defFlag\":\"汕尾比亚迪电子有限公司\",\"flag\":\"广东\",\"id\":5,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-08-22 15:45:44\",\"userId\":\"1,4\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-22 15:45:44',27),(336,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-22 15:47:45\",\"id\":14,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 15:47:45\",\"wasteId\":46,\"wasteName\":\"废过滤棉\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}',NULL,1,'offset 1, character 缺, line 1, column 2, fastjson-version 2.0.43 缺少zcsslx（贮存设施类型）','2025-08-22 15:47:48',3026),(337,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-22 15:48:34\",\"id\":15,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 15:48:34\",\"wasteId\":46,\"wasteName\":\"废过滤棉\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}',NULL,1,'offset 1, character 缺, line 1, column 2, fastjson-version 2.0.43 缺少zcsslx（贮存设施类型）','2025-08-22 15:48:40',6234),(338,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-22 16:36:37\",\"id\":16,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 16:36:37\",\"wasteId\":46,\"wasteName\":\"废过滤棉\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}',NULL,1,'offset 1, character 缺, line 1, column 2, fastjson-version 2.0.43 缺少zcsslx（贮存设施类型）','2025-08-22 16:36:44',6958),(339,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-22 16:43:10\",\"id\":17,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 16:43:10\",\"wasteId\":46,\"wasteName\":\"废过滤棉\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}',NULL,1,'offset 1, character 缺, line 1, column 2, fastjson-version 2.0.43 缺少zcsslx（贮存设施类型）','2025-08-22 16:43:13',2891),(340,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-22 16:48:36\",\"id\":18,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-22 16:48:36\",\"wasteId\":46,\"wasteName\":\"废过滤棉\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}',NULL,1,'offset 1, character 缺, line 1, column 2, fastjson-version 2.0.43 缺少zcsslx（贮存设施类型）','2025-08-22 16:48:43',7185),(341,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-25 08:43:42\",\"id\":19,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-25 08:43:42\",\"wasteId\":46,\"wasteName\":\"废过滤棉\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-25 08:43:42\",\"id\":19,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-25 08:43:42\",\"wasteId\":46,\"wasteName\":\"废过滤棉\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}}',0,NULL,'2025-08-25 08:43:43',56),(342,'入库记录',3,'com.ruoyi.business.controller.WarehouseRecordController.remove()','DELETE',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/19','127.0.0.1','内网IP','{}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-25 08:43:55',19),(343,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'汕尾比亚迪电子有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"汕尾比亚迪电子有限公司\",\"createTime\":\"2025-08-25 08:48:25\",\"id\":20,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪电子有限公司\",\"updateTime\":\"2025-08-25 08:48:25\",\"wasteId\":46,\"wasteName\":\"废过滤棉\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}',NULL,1,'offset 1, character 缺, line 1, column 2, fastjson-version 2.0.43 缺少zcsslx（贮存设施类型）','2025-08-25 08:48:27',2469),(344,'用户管理',1,'com.ruoyi.web.controller.system.SysUserController.add()','POST',1,'admin','研发部门','/system/user','127.0.0.1','内网IP','{\"admin\":false,\"createBy\":\"admin\",\"nickName\":\"汕尾比亚迪实业有限公司\",\"params\":{},\"postIds\":[],\"roleIds\":[],\"status\":\"0\",\"userId\":5,\"userName\":\"汕尾比亚迪实业有限公司\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-25 08:56:10',259),(345,'平台配置',1,'com.ruoyi.basic.controller.HwPlatformConfigController.add()','POST',1,'admin','研发部门','/basic/config','127.0.0.1','内网IP','{\"content\":\"{\\\"enterprise\\\":\\\"汕尾比亚迪实业有限公司\\\",\\\"ckjbr\\\":\\\"柯衍标\\\",\\\"ysjbr\\\":\\\"柯衍标\\\",\\\"zcjbr\\\":\\\"柯衍标\\\",\\\"token\\\":\\\"371dc6aacd2efa4d71e974831dbe1c80\\\",\\\"key\\\":\\\"SWZ00001\\\"}\",\"createBy\":\"admin\",\"createTime\":\"2025-08-25 08:58:02\",\"defFlag\":\"汕尾比亚迪实业有限公司\",\"flag\":\"广东\",\"id\":6,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-08-25 08:58:02\",\"userId\":\"1,5\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-25 08:58:02',44),(346,'危废',2,'com.ruoyi.business.controller.WasteController.edit()','PUT',1,'汕尾比亚迪实业有限公司',NULL,'/business/waste','127.0.0.1','内网IP','{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"9\",\"containerSize\":\"9\",\"containerType\":\"1\",\"createBy\":\"\",\"dangerFeature\":\"毒性,感染性\",\"dangerSituation\":\"\",\"dangerous\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"emergencyMeasure\":\"/\",\"flag\":\"广东\",\"id\":81,\"ledgerId\":\"\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"/\",\"name\":\"废沾染物\",\"params\":{},\"pattern\":\"固态\",\"planId\":\"\",\"platformConfigId\":6,\"platformId\":\"\",\"platformInfo\":\"{\\\"fwxz\\\":\\\"固态\\\",\\\"fwxxmc\\\":\\\"废沾染物\\\",\\\"year\\\":\\\"2025\\\",\\\"fwdlmc\\\":\\\"其他废物\\\",\\\"fwtx\\\":\\\"毒性,感染性\\\",\\\"fwdldm\\\":\\\"HW49\\\",\\\"fwxlmc\\\":\\\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\\\",\\\"yhwz\\\":\\\"油漆\\\",\\\"remark\\\":\\\"\\\",\\\"id\\\":\\\"1748331987727STHR3HE4\\\",\\\"bzfs\\\":\\\"袋装\\\",\\\"fwxldm\\\":\\\"900-041-49\\\"}\",\"productionName\":\"/\",\"productionNo\":\"/\",\"type\":\"其他废物\",\"unit\":\"\",\"updateBy\":\"汕尾比亚迪实业有限公司\",\"updateTime\":\"2025-08-25 09:03:48\"}','{\"msg\":\"操作成功\",\"code\":200}',0,NULL,'2025-08-25 09:03:48',15),(347,'入库记录',1,'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()','POST',1,'汕尾比亚迪实业有限公司',NULL,'/business/warehouse_record/return','127.0.0.1','内网IP','{\"createBy\":\"汕尾比亚迪实业有限公司\",\"createTime\":\"2025-08-25 09:05:03\",\"id\":21,\"params\":{},\"platformConfigId\":6,\"printType\":\"3\",\"status\":\"1\",\"storageId\":4,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪实业有限公司\",\"updateTime\":\"2025-08-25 09:05:03\",\"wasteId\":81,\"wasteName\":\"废沾染物\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}','{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"汕尾比亚迪实业有限公司\",\"createTime\":\"2025-08-25 09:05:03\",\"id\":21,\"params\":{},\"platformConfigId\":6,\"printType\":\"3\",\"status\":\"1\",\"storageId\":4,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"汕尾比亚迪实业有限公司\",\"updateTime\":\"2025-08-25 09:05:03\",\"wasteId\":81,\"wasteName\":\"废沾染物\",\"wasteSourceId\":0,\"wasteSourceName\":\"-\",\"weight\":0.13}}',0,NULL,'2025-08-25 09:05:07',3408);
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
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC COMMENT='用户信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_user`
--

LOCK TABLES `sys_user` WRITE;
/*!40000 ALTER TABLE `sys_user` DISABLE KEYS */;
INSERT INTO `sys_user` VALUES (1,NULL,103,'admin','管理员','00','peng_hongru@163.com','15888888888','1','','$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2','0','0','127.0.0.1','2025-08-25 08:55:41','admin','2024-09-22 12:35:15','','2025-08-25 08:55:41','管理员'),(2,NULL,105,'test','测试员','00','peng_hongru@163.com','15666666666','1','','$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2','0','0','127.0.0.1','2024-09-22 12:35:15','admin','2024-09-22 12:35:15','',NULL,'测试员'),(3,NULL,NULL,'无为弗迪电池有限公司','无为弗迪电池有限公司','00','','15555486112','0','','$2a$10$yeH9qst25qefgnLAyOvQeODe7p19Smn0cYs8PkNozT5fFansmOfre','0','2','127.0.0.1','2025-01-07 14:20:33','admin','2024-12-20 11:45:28','admin','2025-01-07 14:20:32',NULL),(4,NULL,NULL,'汕尾比亚迪电子有限公司','汕尾比亚迪电子有限公司','00','','','0','','$2a$10$9hEOFY6JFJ0SJK2HM3tjAOxihvcRCLrr1LtgcHjF/oGA2is7m5Xbm','0','0','127.0.0.1','2025-08-25 09:09:31','admin','2025-08-22 14:50:49','','2025-08-25 09:09:31',NULL),(5,NULL,NULL,'汕尾比亚迪实业有限公司','汕尾比亚迪实业有限公司','00','','','0','','$2a$10$WGr7Rlm8GQqlgn8hrUc5gOJV6lzvajzKx3H8m4eK0D8.fayGewfd2','0','0','127.0.0.1','2025-08-25 09:23:50','admin','2025-08-25 08:56:10','','2025-08-25 09:23:49',NULL);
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

-- Dump completed on 2025-08-26  9:22:54
