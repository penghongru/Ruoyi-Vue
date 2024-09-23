-- ----------------------------
-- 7、平台配置表
-- ----------------------------
drop table if exists hw_platform_config;
create table hw_platform_config
(
    id          bigint(20) not null auto_increment comment '编号',
    flag        varchar(64)   default '' comment '平台标识',
    content     varchar(2048) default '' comment '平台配置信息',
    create_by   varchar(64)   default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)   default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '平台配置表';

-- ----------------------------
-- 6、转移记录表
-- ----------------------------
drop table if exists hw_transfer_record;
create table hw_transfer_record
(
    id                bigint(20) not null auto_increment comment '编号',
    storage_report_id bigint(20) not null comment '入库记录id',
    action_by         varchar(64)   default '' comment '操作人',
    action_time       datetime comment '操作时间',
    extra             varchar(1024) default '' comment '拓展信息',
    create_by         varchar(64)   default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)   default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '转移记录表';

-- ----------------------------
-- 5、产生源表
-- ----------------------------
drop table if exists hw_generate_source;
create table hw_generate_source
(
    id          bigint(20) not null auto_increment comment '编号',
    name        varchar(64)   default '' comment '名称',
    extra       varchar(1024) default '' comment '拓展信息',
    create_by   varchar(64)   default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)   default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '产生源表';

-- ----------------------------
-- 4、贮存点表
-- ----------------------------
drop table if exists hw_storehouse;
create table hw_storehouse
(
    id          bigint(20) not null auto_increment comment '编号',
    name        varchar(64)   default '' comment '名称',
    extra       varchar(1024) default '' comment '拓展信息',
    create_by   varchar(64)   default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)   default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '贮存点表';

-- ----------------------------
-- 3、入库记录表
-- ----------------------------
drop table if exists hw_storage_record;
create table hw_storage_record
(
    id                    bigint(20)   not null auto_increment comment '编号',
    identify_code         varchar(512) not null default '' comment '数字识别码',
    type                  varchar(64)           default '' comment '入库记录类型',
    print_flag            varchar(64)           default '' comment '打印状态',
    transfer_flag         varchar(64)           default '' comment '转移状态',
    batch_no              varchar(64)           default '' comment '批次号',
    storage_date          datetime comment '入库时间',
    add_date              datetime comment '添加时间',
    generate_source_id    bigint(20)   not null comment '产生源点id',
    generate_source_name  varchar(64)           default '' comment '产生源点名称',
    waste_id              bigint(20)   not null comment '编号',
    waste_name            varchar(64)           default '' comment '名称',
    serial_no             varchar(64)           default '' comment '危废代码',
    hazardous_ingredients varchar(512)          default '' comment '危害成分',
    hazardous_form        varchar(64)           default '' comment '危废形态',
    main_ingredients      varchar(64)           default '' comment '主要成分',
    precautions           varchar(64)           default '' comment '注意事项',
    hazardous_identity    varchar(512)          default '' comment '危险特性',
    unit                  varchar(64)           default '' comment '单位',
    container_type        varchar(64)           default '' comment '容器类型',
    container_material    varchar(64)           default '' comment '容器材质',
    container_capacity    varchar(64)           default '' comment '容器容量',
    count                 double                default 0.0 comment '数量',
    extra                 varchar(1024)         default '' comment '拓展信息',
    create_by             varchar(64)           default '' comment '创建者',
    create_time           datetime comment '创建时间',
    update_by             varchar(64)           default '' comment '更新者',
    update_time           datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '入库记录表';

-- ----------------------------
-- 2、称重上报表
-- ----------------------------
drop table if exists hw_weight_report;
create table hw_weight_report
(
    id                    bigint(20) not null auto_increment comment '编号',
    generate_date         datetime      default now() comment '产生时间',
    remark                varchar(512) comment '备注',
    storehouse_id         bigint(20) not null comment '贮存点id',
    storehouse_name       varchar(64)   default '' comment '贮存的名称',
    waste_id              bigint(20) not null comment '编号',
    waste_name            varchar(64)   default '' comment '名称',
    serial_no             varchar(64)   default '' comment '危废代码',
    hazardous_ingredients varchar(512)  default '' comment '危害成分',
    hazardous_form        varchar(64)   default '' comment '危废形态',
    main_ingredients      varchar(64)   default '' comment '主要成分',
    precautions           varchar(64)   default '' comment '注意事项',
    hazardous_identity    varchar(512)  default '' comment '危险特性',
    unit                  varchar(64)   default '' comment '单位',
    container_type        varchar(64)   default '' comment '容器类型',
    container_material    varchar(64)   default '' comment '容器材质',
    container_capacity    varchar(64)   default '' comment '容器容量',
    count                 double        default 0.0 comment '数量',
    extra                 varchar(1024) default '' comment '拓展信息',
    create_by             varchar(64)   default '' comment '创建者',
    create_time           datetime comment '创建时间',
    update_by             varchar(64)   default '' comment '更新者',
    update_time           datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '称重上报表';

-- ----------------------------
-- 1、危废表
-- ----------------------------
drop table if exists hw_waste;
create table hw_waste
(
    id                    bigint(20) not null auto_increment comment '编号',
    name                  varchar(64)   default '' comment '名称',
    serial_no             varchar(64)   default '' comment '危废代码',
    hazardous_ingredients varchar(512)  default '' comment '危害成分',
    hazardous_form        varchar(64)   default '' comment '危废形态',
    main_ingredients      varchar(64)   default '' comment '主要成分',
    precautions           varchar(64)   default '' comment '注意事项',
    hazardous_identity    varchar(512)  default '' comment '危险特性',
    unit                  varchar(64)   default '' comment '单位',
    container_type        varchar(64)   default '' comment '容器类型',
    container_material    varchar(64)   default '' comment '容器材质',
    container_capacity    varchar(64)   default '' comment '容器容量',
    extra                 varchar(1024) default '' comment '拓展信息',
    create_by             varchar(64)   default '' comment '创建者',
    create_time           datetime comment '创建时间',
    update_by             varchar(64)   default '' comment '更新者',
    update_time           datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1 comment = '危废表';
