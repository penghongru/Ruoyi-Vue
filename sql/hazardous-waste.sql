-- ----------------------------
-- 6、出库记录表
-- ----------------------------
drop table if exists hw_outbound_record;
create table hw_outbound_record
(
    id                bigint(20)  not null auto_increment comment '编号',
    record_id         bigint(20)  not null comment '入库记录id',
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
    generate_date     datetime    not null default now() comment '产生时间',
    print_type        varchar(64) not null comment '标签打印配置',
    type              varchar(64) not null comment '入库类型: 0-立即入库;1-稍后入库',
    status            varchar(64) not null comment '状态',
    unit              varchar(64) not null comment '单位',
    weight            double      not null comment '重量',
    upload_info       varchar(2048) comment '上报信息',
    dept_part_id      varchar(64) comment '台账部门id-浙江平台',
    package_count     int                  default 0 comment '包装数量',
    create_by         varchar(64)          default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)          default '' comment '更新者',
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
    platform_id   varchar(64)  default '' comment '产废设施id-浙江,江西,湖南,安徽平台',
    facility_name varchar(64)  default '' comment '产废设施名称-浙江,江西,湖南,安徽平台',
    facility_code varchar(64)  default '' comment '产废设施编码-浙江,江西,湖南,安徽平台',
    capacity      varchar(64)  default '' comment '生产能力-江西,湖南,安徽平台',
    capacity_unit varchar(64)  default '' comment '计量单位-江西,湖南,安徽平台',
    production    varchar(64)  default '' comment '对应产废环节名称-浙江平台',
    produce_count varchar(64)  default '' comment '本年度预计产量-浙江平台',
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
    id                 bigint(20) not null auto_increment comment '编号',
    platform_id        varchar(64)  default '' comment '贮存标识-浙江,江西,湖南,安徽平台',
    storageName        varchar(64)  default '' comment '设施名称-广东,浙江,江西,湖南,安徽平台',
    storageType        varchar(64)  default '' comment '设施类型-浙江,江西,湖南,安徽平台',
    personLiable       varchar(64)  default '' comment '负责人-江西,湖南,安徽平台',
    telephone          varchar(64)  default '' comment '负责人电话-江西,湖南,安徽平台',
    facilityCode       varchar(64)  default '' comment '设施编码-广东,浙江,江西,湖南,安徽平台',
    capacity           varchar(64)  default '' comment '贮存能力-江西,湖南,安徽平台',
    capacityUnit       varchar(64)  default '' comment '贮存能力单位-江西,湖南,安徽平台',
    size               varchar(64)  default '' comment '设施大小-江西,湖南,安徽平台',
    sizeUnit           varchar(64)  default '' comment '设施大小单位-江西,湖南,安徽平台',
    ability            varchar(64)  default '' comment '能力-广东平台',
    big_deal_method    varchar(64)  default '' comment '处置方式大类-广东平台',
    little_deal_method varchar(64)  default '' comment '处置方式小类-广东平台',
    flag               varchar(64)  default '' comment '平台标识',
    platform_info      varchar(512) default '' comment '平台数据',
    create_by          varchar(64)  default '' comment '创建者',
    create_time        datetime comment '创建时间',
    update_by          varchar(64)  default '' comment '更新者',
    update_time        datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '贮存表';

-- ----------------------------
-- 2、危废表
-- ----------------------------
drop table if exists hw_waste;
create table hw_waste
(
    id                 bigint(20) not null auto_increment comment '编号',
    platform_id        varchar(64)   default '' comment '产废设施id-江西,湖南,安徽平台',
    name               varchar(128)  default '' comment '名称',
    big_no             varchar(128)  default '' comment '大类编码',
    little_no          varchar(128)  default '' comment '小类编码',
    dangerous          varchar(512)  default '' comment '有害物质名称',
    danger_feature     varchar(128)  default '' comment '危险特性',
    plan_id            varchar(128)  default '' comment '计划id-浙江平台',
    ledger_id          varchar(128)  default '' comment '台账汇总id-浙江平台',
    pattern            varchar(128)  default '' comment '物理形态-广东,江西,湖南,安徽平台',
    type               varchar(64)   default '' comment '危废类型-江西,湖南,安徽平台',
    unit               varchar(64)   default '' comment '计量单位-江西,湖南,安徽平台',
    main_components    varchar(64)   default '' comment '主要成分-江西,湖南,安徽平台',
    danger_situation   varchar(64)   default '' comment '危险情况-江西,湖南,安徽平台',
    emergency_measure  varchar(64)   default '' comment '注意事项-江西,湖南,安徽平台',
    container_type     varchar(64)   default '' comment '容器类型-江西,湖南,安徽平台',
    container_material varchar(64)   default '' comment '容器材质-江西,湖南,安徽平台',
    container_size     varchar(64)   default '' comment '容器容量-江西,湖南,安徽平台',
    flag               varchar(64)   default '' comment '平台标识',
    platform_info      varchar(2048) default '' comment '平台数据',
    create_by          varchar(64)   default '' comment '创建者',
    create_time        datetime comment '创建时间',
    update_by          varchar(64)   default '' comment '更新者',
    update_time        datetime comment '更新时间',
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

