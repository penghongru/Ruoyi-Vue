-- ----------------------------
-- 6、出库记录表
-- ----------------------------
drop table if exists hw_outbound_record;
create table hw_outbound_record
(
    id                bigint(20)  not null auto_increment comment '编号',
    waste_id          bigint(20)  not null comment '危废编号',
    waste_name        varchar(64) not null comment '危废名称',
    storage_id        bigint(20)  not null comment '贮存设备编号',
    storage_name      varchar(64) not null comment '贮存设备名称',
    waste_source_id   bigint(20)  not null comment '产废源编号',
    waste_source_name varchar(64) not null comment '产废源名称',
    generate_date     datetime    not null comment '产生时间',
    print_type        varchar(64) not null comment '标签打印配置',
    type              varchar(64) not null comment '入库类型: 0-立即入库;1-稍后入库',
    unit              varchar(64) not null comment '单位',
    weight            double      not null comment '重量',
    deal_method       varchar(64) not null comment '处置方式',
    outbound_target   varchar(2048) default '' comment '出库去向信息',
    create_by         varchar(64)   default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)   default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '出库记录表';

-- ----------------------------
-- 5、入库记录表
-- ----------------------------
drop table if exists hw_warehouse_record;
create table hw_warehouse_record
(
    id                bigint(20)  not null auto_increment comment '编号',
    waste_id          bigint(20)  not null comment '危废编号',
    waste_name        varchar(64) not null comment '危废名称',
    storage_id        bigint(20)  not null comment '贮存设备编号',
    storage_name      varchar(64) not null comment '贮存设备名称',
    waste_source_id   bigint(20)  not null comment '产废源编号',
    waste_source_name varchar(64) not null comment '产废源名称',
    generate_date     datetime    not null comment '产生时间',
    print_type        varchar(64) not null comment '标签打印配置',
    type              varchar(64) not null comment '入库类型: 0-立即入库;1-稍后入库',
    status            varchar(64) not null comment '状态',
    unit              varchar(64) not null comment '单位',
    weight            double      not null comment '重量',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '入库记录表';

-- ----------------------------
-- 4、产废源表
-- ----------------------------
drop table if exists hw_waste_source;
create table hw_waste_source
(
    id            bigint(20) not null auto_increment comment '编号',
    name          varchar(64)  default '' comment '名称',
    flag          varchar(64)  default '' comment '平台标识',
    platform_info varchar(512) default '' comment '平台数据',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '产废源表';

-- ----------------------------
-- 3、贮存表
-- ----------------------------
drop table if exists hw_storage;
create table hw_storage
(
    id            bigint(20) not null auto_increment comment '编号',
    name          varchar(64)  default '' comment '名称',
    flag          varchar(64)  default '' comment '平台标识',
    platform_info varchar(512) default '' comment '平台数据',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '贮存表';

-- ----------------------------
-- 2、危废表
-- ----------------------------
drop table if exists hw_waste;
create table hw_waste
(
    id            bigint(20) not null auto_increment comment '编号',
    name          varchar(64)  default '' comment '名称',
    no            varchar(64)  default '' comment '编码',
    tag           varchar(64)  default '' comment '标签',
    flag          varchar(64)  default '' comment '平台标识',
    platform_info varchar(512) default '' comment '平台数据',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '危废表';

-- ----------------------------
-- 1、平台配置表
-- ----------------------------
drop table if exists hw_platform_config;
create table hw_platform_config
(
    id          bigint(20) not null auto_increment comment '编号',
    flag        varchar(64)   default '' comment '平台标识',
    content     varchar(2048) default '' comment '平台配置信息',
    def_flag    varchar(64)   default '' comment '默认平台, 当前使用平台',
    create_by   varchar(64)   default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)   default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '平台配置表';

