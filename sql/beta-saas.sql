drop table if exists bs_customer_info_config;
create table bs_customer_info_config
(
    id                 bigint(20) auto_increment comment '编号',
    code               varchar(64) unique comment '碳排放配置编号',
    customer_id        bigint(20) comment '客户编号',
    customer_name      varchar(64) comment '客户名称',
    agent_id           bigint(20) comment '代理商编号',
    agent_name         varchar(64) comment '代理商名称',
    system_name        varchar(128) comment '系统名称',
    logo               varchar(256) comment 'logo',
    energy_use_stand   decimal(10, 2) comment '能耗标准',
    metrial_cost_stand decimal(10, 2) comment '材料成本标准',
    del_flag           char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime    default current_timestamp comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '客户信息配置表';

drop table if exists bs_device_alarm;
create table bs_device_alarm
(
    id                  bigint(20) auto_increment comment '编号',
    product_id          bigint(20) comment '产品编号',
    product_property_id bigint(20) comment '产品属性编号',
    device_id           bigint(20) comment '设备编号',
    code                varchar(64) comment '属性编号',
    name                varchar(64) comment '属性名称',
    unit                varchar(64) comment '属性单位',
    max                 int comment '最大值',
    min                 int comment '最小值',
    icon                varchar(256) comment '属性图标',
    gro                 varchar(64) comment '属性分组',
    type                varchar(64) comment '属性类型',
    alarm_1             varchar(64) comment '1级报警值',
    alarm_2             varchar(64) comment '2级报警值',
    alarm_3             varchar(64) comment '3级报警值',
    error_flag          char(1)     default '0' comment '报警标识',
    del_flag            char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '设备告警表';


drop table if exists bs_electricity_cost;
create table bs_electricity_cost
(
    id            bigint(20) auto_increment comment '编号',
    code          varchar(64) unique comment '记录编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    agent_id      bigint(20) comment '代理商编号',
    agent_name    varchar(64) comment '代理商名称',
    value         decimal(10, 2) comment '电耗',
    record_day    datetime comment '记录时间',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '电耗表';

drop table if exists bs_water_cost;
create table bs_water_cost
(
    id            bigint(20) auto_increment comment '编号',
    code          varchar(64) unique comment '记录编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    agent_id      bigint(20) comment '代理商编号',
    agent_name    varchar(64) comment '代理商名称',
    value         decimal(10, 2) comment '水耗',
    record_day    datetime comment '记录时间',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '水耗表';

drop table if exists bs_production_device;
create table bs_production_device
(
    id                  bigint(20) auto_increment comment '编号',
    code                varchar(64) unique comment '生产设备编号',
    customer_id         bigint(20) comment '客户编号',
    customer_name       varchar(64) comment '客户名称',
    agent_id            bigint(20) comment '代理商编号',
    agent_name          varchar(64) comment '代理商名称',
    name                varchar(64)  default '' comment '生成设备名称',
    description         varchar(256) default '' comment '功能描述',
    install_date        datetime comment '安装时间',
    affect_device_count int          default 0 comment '影响设备数',
    del_flag            char(1)      default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64)  default '' comment '创建者',
    create_time         datetime     default current_timestamp comment '创建时间',
    update_by           varchar(64)  default '' comment '更新者',
    update_time         datetime     default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '生产设备表';

drop table if exists bs_index_configuration;
create table bs_index_configuration
(
    id            bigint(20) auto_increment comment '编号',
    code          varchar(64) unique comment '首页组态配置编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    agent_id      bigint(20) comment '代理商编号',
    agent_name    varchar(64) comment '代理商名称',
    metadata      json comment '组态配置内容',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '首页组态配置表';

drop table if exists bs_device_stop_record;
create table bs_device_stop_record
(
    id            bigint(20) auto_increment comment '编号',
    code          varchar(64) unique comment '设备停机记录编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    agent_id      bigint(20) comment '代理商编号',
    agent_name    varchar(64) comment '代理商名称',
    device_id     bigint(20) comment '设备编号',
    link_count    int         default 1 comment '关联影响设备数',
    start_time    datetime comment '停机开始时间',
    end_time      datetime comment '停机结束时间',
    record_time   datetime comment '记录时间',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '设备停机记录表';

drop table if exists bs_carbon_emission;
create table bs_carbon_emission
(
    id            bigint(20) auto_increment comment '编号',
    code          varchar(64) unique comment '碳排放配置编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    agent_id      bigint(20) comment '代理商编号',
    agent_name    varchar(64) comment '代理商名称',
    cal_value     decimal(10, 2) default 0.374 comment '碳排放计算比例',
    del_flag      char(1)        default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64)    default '' comment '创建者',
    create_time   datetime       default current_timestamp comment '创建时间',
    update_by     varchar(64)    default '' comment '更新者',
    update_time   datetime       default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '碳排放配置表';

create table bs_material_config
(
    id            bigint auto_increment comment '编号'
        primary key,
    code          varchar(64)                           null comment '物料配置编号',
    customer_id   bigint                                null comment '客户编号',
    customer_name varchar(64)                           null comment '客户名称',
    agent_id      bigint                                null comment '代理商编号',
    agent_name    varchar(64)                           null comment '代理商名称',
    name          varchar(64)                           null comment '物料名称',
    spec          varchar(64)                           null comment '物料规格',
    price         decimal(10, 2)                        null comment '物料价格',
    del_flag      char        default '0'               null comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default ''                null comment '创建者',
    create_time   datetime    default CURRENT_TIMESTAMP null comment '创建时间',
    update_by     varchar(64) default ''                null comment '更新者',
    update_time   datetime    default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间',
    constraint code
        unique (code)
)
    comment '物料配置表';

drop table if exists bs_material_cost_record;
create table bs_material_cost_record
(
    id            bigint(20) auto_increment comment '编号',
    code          varchar(64) unique comment '电费配置编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    agent_id      bigint(20) comment '代理商编号',
    agent_name    varchar(64) comment '代理商名称',
    name          varchar(64) comment '物料名称',
    price         decimal(10, 2) comment '物料价格',
    count         int comment '损耗数量',
    reason        varchar(128) comment '损耗原因',
    day           datetime comment '日期',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '物料损耗表';

drop table if exists bs_water_fee;
create table bs_water_fee
(
    id            bigint(20) auto_increment comment '编号',
    code          varchar(64) unique comment '电费配置编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    agent_id      bigint(20) comment '代理商编号',
    agent_name    varchar(64) comment '代理商名称',
    value         decimal(10, 2) comment '水费价格',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '水费配置表';

drop table if exists bs_electricity_tariff;
create table bs_electricity_tariff
(
    id            bigint(20) auto_increment comment '编号',
    code          varchar(64) unique comment '电费配置编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    agent_id      bigint(20) comment '代理商编号',
    agent_name    varchar(64) comment '代理商名称',
    value         decimal(10, 2) comment '电费价格',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '电费配置表';

drop table if exists bs_production_record;
create table bs_production_record
(
    id               bigint(20) auto_increment comment '编号',
    code             varchar(64) unique comment '产值记录编号',
    customer_id      bigint(20) comment '客户编号',
    customer_name    varchar(64) comment '客户名称',
    agent_id         bigint(20) comment '代理商编号',
    agent_name       varchar(64) comment '代理商名称',
    production_value decimal(10, 2) comment '产值',
    record_day       datetime comment '日期',
    approval_status  varchar(64) comment '审批状态',
    del_flag         char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by        varchar(64) default '' comment '创建者',
    create_time      datetime    default current_timestamp comment '创建时间',
    update_by        varchar(64) default '' comment '更新者',
    update_time      datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '产值记录表';

drop table if exists bs_device_alert;
create table bs_device_alert
(
    id          bigint(20) auto_increment comment '编号',
    code        varchar(64) unique comment '报警编号',
    name        varchar(64) comment '报警名称',
    device_id   bigint(20) comment '设备编号',
    device_name varchar(64) comment '设备名称',
    alert_no    varchar(64) comment '报警编号',
    alert_type  varchar(64) comment '报警类型',
    alert_desc  varchar(64) comment '报警描述',
    alert_level varchar(64) comment '报警等级',
    alert_time  datetime comment '报警时间',
    del_flag    char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime    default current_timestamp comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '设备报警记录表';

drop table if exists bs_material;
create table bs_material
(
    id          bigint(20) auto_increment comment '编号',
    code        varchar(64) comment '素材编号-自动生成',
    name        varchar(64) comment '素材名称',
    img         varchar(64) comment '素材路径',
    status      varchar(64) comment '状态',
    del_flag    char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime    default current_timestamp comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '组态素材表';

drop table if exists bs_customer_configuration;
create table bs_customer_configuration
(
    id                   bigint(20) auto_increment comment '编号',
    code                 varchar(64) comment '组态编号',
    name                 varchar(64) comment '组态名称',
    device_customer_id   bigint(20) comment '设备客户编号',
    device_customer_name varchar(64) comment '设备客户名称',
    agent_id             bigint(20) comment '代理商编号',
    agent_name           varchar(64) comment '代理商名称',
    background_img       varchar(256) comment '背景图',
    metadata             json comment '组态配置数据',
    status               varchar(64) comment '状态',
    del_flag             char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by            varchar(64) default '' comment '创建者',
    create_time          datetime    default current_timestamp comment '创建时间',
    update_by            varchar(64) default '' comment '更新者',
    update_time          datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '客户组态表';

drop table if exists bs_device_data;
create table bs_device_data
(
    id            bigint(20) auto_increment comment '编号',
    gateway_id    bigint(20) comment '网关编号',
    gateway_code  varchar(64) comment '网关编码',
    gateway_name  varchar(64) comment '网关名称',
    device_id     bigint(20) comment '设备编号',
    device_code   varchar(64) comment '设备编码',
    device_name   varchar(64) comment '设备名称',
    hardware_id   bigint(20) comment '硬件编号',
    hardware_code varchar(64) comment '硬件编码',
    hardware_name varchar(64) comment '硬件名称',
    property_id   bigint(20) comment '属性编号',
    property_code varchar(64) comment '属性编码',
    property_name varchar(64) comment '属性名称',
    property_unit varchar(64) comment '属性单位',
    value         varchar(64) comment '属性值',
    origin_value  varchar(64) comment '初始数据',
    batch_no      varchar(64) comment '批次号',
    load_date     datetime default current_timestamp comment '上报时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '设备上报数据表';

drop table if exists bs_statistic_air_compress;
create table bs_statistic_air_compress
(
    id                bigint(20) auto_increment comment '编号',
    statistic_date    datetime comment '统计日期',
    agent_id          bigint(20) comment '代理商编号',
    agent_name        varchar(64) comment '代理商名称',
    customer_id       bigint(20) comment '客户编号',
    customer_name     varchar(64) comment '客户名称',
    device_id         bigint(20) comment '设备编号',
    device_name       varchar(64) comment '设备名称',
    pdp_max           decimal(10, 2) comment 'PDP露点峰值',
    pdp_min           decimal(10, 2) comment 'PDP露点低值',
    pdp_avg           decimal(10, 2) comment 'PDP露点平均值',
    flow_max          decimal(10, 2) comment '流量峰值',
    flow_min          decimal(10, 2) comment '最小流量低值',
    flow_avg          decimal(10, 2) comment '流量平均值',
    flow_total        decimal(10, 2) comment '流量总量',
    power_max         decimal(10, 2) comment '用电量峰值',
    power_min         decimal(10, 2) comment '用电量低值',
    power_avg         decimal(10, 2) comment '用电量平均值',
    power_total       decimal(10, 2) comment '用电总量',
    in_air_temp_max   decimal(10, 2) comment '进气温度峰值',
    in_air_temp_min   decimal(10, 2) comment '进气温度低值',
    in_air_temp_avg   decimal(10, 2) comment '进气温度平均值',
    work_pressure     decimal(10, 2) comment '工作压力',
    work_pressure_max decimal(10, 2) comment '工作压力峰值',
    work_pressure_min decimal(10, 2) comment '工作压力低值',
    work_pressure_avg decimal(10, 2) comment '工作压力平均值',
    del_flag          char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime    default current_timestamp comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '压缩空气能耗及质量统计表';

drop table if exists bs_statistic_device_status;
create table bs_statistic_device_status
(
    id             bigint(20) auto_increment comment '编号',
    statistic_date datetime comment '统计日期',
    agent_id       bigint(20) comment '代理商编号',
    agent_name     varchar(64) comment '代理商名称',
    customer_id    bigint(20) comment '客户编号',
    customer_name  varchar(64) comment '客户名称',
    device_id      bigint(20) comment '设备编号',
    device_name    varchar(64) comment '设备名称',
    gas_use        decimal(10, 2) comment '用气量',
    power_use      decimal(10, 2) comment '用电量',
    running_time   decimal(10, 2) comment '运行时长',
    idle_time      decimal(10, 2) comment '空闲时长',
    fault_time     decimal(10, 2) comment '故障时长',
    offline_time   decimal(10, 2) comment '离线时长',
    temp_1_time    decimal(10, 2) comment '温度-80℃到-70℃时长',
    temp_2_time    decimal(10, 2) comment '温度-70℃到-40℃时长',
    temp_3_time    decimal(10, 2) comment '温度-40℃到-20℃时长',
    temp_4_time    decimal(10, 2) comment '温度-20℃到0℃时长',
    temp_5_time    decimal(10, 2) comment '温度0℃到10℃时长',
    temp_6_time    decimal(10, 2) comment '温度大于10℃时长',
    del_flag       char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by      varchar(64) default '' comment '创建者',
    create_time    datetime    default current_timestamp comment '创建时间',
    update_by      varchar(64) default '' comment '更新者',
    update_time    datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '设备状态统计表';

drop table if exists bs_statistic_sales_trend;
create table bs_statistic_sales_trend
(
    id                bigint(20) auto_increment comment '编号',
    code              varchar(64) comment '销售单号',
    device_id         bigint(20) comment '设备编号',
    device_name       varchar(64) comment '设备名称',
    device_model      varchar(64) comment '设备型号',
    device_address    varchar(64) comment '设备地址',
    sales_type        varchar(64) comment '销售类型',
    sales_id          bigint(20) comment '销售人员编号',
    sales_name        varchar(64) comment '销售人员名称',
    sales_amount      decimal(10, 2) comment '销售金额',
    device_charger    varchar(64) comment '设备负责人',
    sales_date        datetime comment '销售时间',
    agent_id          bigint(20) comment '代理商编号',
    agent_name        varchar(64) comment '代理商名称',
    customer_id       bigint(20) comment '客户编号',
    customer_name     varchar(64) comment '客户名称',
    root_company_name varchar(64) comment '总公司名称',
    industry_type     varchar(64) comment '行业类型',
    del_flag          char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime    default current_timestamp comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '销售趋势统计表';

drop table if exists bs_sequence_apply;
create table bs_sequence_apply
(
    id            bigint(20) auto_increment comment '编号',
    code          varchar(64) comment '申请单号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    device_id     bigint(20) comment '设备编号',
    device_name   varchar(64) comment '设备名称',
    identify_code varchar(64) comment '识别号',
    sequence_code varchar(64) comment '序列号',
    status        varchar(64) comment '状态',
    reply_date    datetime comment '回复时间',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '序列申请表';

drop table if exists bs_feedback;
create table bs_feedback
(
    id            bigint(20) auto_increment comment '编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    type          varchar(64) comment '反馈类型',
    content       text comment '反馈内容',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '反馈表';

drop table if exists bs_fault_bill;
create table bs_fault_bill
(
    id            bigint(20) auto_increment comment '编号',
    device_id     bigint(20) comment '设备编号',
    device_name   varchar(64) comment '设备名称',
    agent_id      bigint(20) comment '代理商编号',
    agent_name    varchar(64) comment '代理商名称',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    project_id    bigint(20) comment '项目编号',
    project_name  varchar(64) comment '项目名称',
    description   varchar(256) comment '故障描述',
    status        varchar(64) comment '故障状态',
    start_time    datetime comment '故障开始时间',
    end_time      datetime comment '故障结束时间',
    duration      bigint(20) comment '故障持续时间',
    type          varchar(64) comment '故障类型',
    fault_img     varchar(256) comment '故障图片',
    fix_id        bigint(20) comment '维修单编号',
    fix_code      varchar(64) comment '维修单号',
    fix_type      varchar(64) comment '维修类型',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '故障表';

drop table if exists bs_part_request_bill;
create table bs_part_request_bill
(
    id                bigint(20) auto_increment comment '编号',
    code              varchar(64) comment '配件申请单号',
    fault_bill_id     bigint(20) comment '故障单编号',
    fault_bill_code   varchar(64) comment '故障单号',
    repair_bill_id    bigint(20) comment '维修单编号',
    repair_bill_code  varchar(64) comment '维修单号',
    project_id        bigint(20) comment '项目编号',
    project_name      varchar(64) comment '项目名称',
    device_id         bigint(20) comment '设备编号',
    device_name       varchar(64) comment '设备名称',
    agent_id          bigint(20) comment '代理商编号',
    agent_name        varchar(64) comment '代理商名称',
    customer_id       bigint(20) comment '客户编号',
    customer_name     varchar(64) comment '客户名称',
    customer_contract varchar(64) comment '客户联系人',
    customer_phone    varchar(64) comment '客户联系电话',
    part_status       varchar(64) comment '配件状态',
    request_date      datetime comment '申请时间',
    dispatch_date     datetime comment '发货时间',
    arrive_date       datetime comment '到货时间',
    del_flag          char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime    default current_timestamp comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '配件申请表';


drop table if exists bs_maintenance_consume;
create table bs_maintenance_consume
(
    id                bigint(20) auto_increment comment '编号',
    fault_bill_id     bigint(20) comment '故障单编号',
    fault_bill_code   varchar(64) comment '故障单号',
    repair_bill_id    bigint(20) comment '维修单编号',
    repair_bill_code  varchar(64) comment '维修单号',
    project_id        bigint(20) comment '项目编号',
    project_name      varchar(64) comment '项目名称',
    device_id         bigint(20) comment '设备编号',
    device_name       varchar(64) comment '设备名称',
    agent_id          bigint(20) comment '代理商编号',
    agent_name        varchar(64) comment '代理商名称',
    customer_id       bigint(20) comment '客户编号',
    customer_name     varchar(64) comment '客户名称',
    customer_contract varchar(64) comment '客户联系人',
    customer_phone    varchar(64) comment '客户联系电话',
    repair_date       datetime comment '报修时间',
    part_code         varchar(64) comment '配件编号',
    part_name         varchar(64) comment '配件名称',
    part_num          varchar(64) comment '配件数量',
    part_amount       decimal(10, 2) comment '配件金额',
    del_flag          char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime    default current_timestamp comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '维保耗材表';

drop table if exists bs_repair_bill;
create table bs_repair_bill
(
    id                       bigint(20) auto_increment comment '编号',
    fault_bill_id            bigint(20) comment '故障单编号',
    fault_bill_code          varchar(64) comment '故障单号',
    code                     varchar(64) comment '维修单号',
    bill_type                varchar(64) comment '维修单类型',
    repair_type              varchar(64) comment '维修类型',
    device_id                bigint(20) comment '设备编号',
    device_name              varchar(64) comment '设备名称',
    agent_id                 bigint(20) comment '代理商编号',
    agent_name               varchar(64) comment '代理商名称',
    customer_id              bigint(20) comment '客户编号',
    customer_name            varchar(64) comment '客户名称',
    customer_contract        varchar(64) comment '客户联系人',
    customer_contract_phone  varchar(64) comment '客户联系人电话',
    project_id               bigint(20) comment '项目编号',
    project_name             varchar(64) comment '项目名称',
    dispatch_approval_status varchar(64) comment '派工审核状态',
    part_approval_status     varchar(64) comment '配件审核状态',
    repair_status            varchar(64) comment '维修状态',
    repair_amount            double      default 0.0 comment '维修金额',
    repair_engineer_id       bigint(20) comment '维修工程师编号',
    repair_engineer_name     varchar(64) comment '维修工程师名称',
    repair_engineer_contract varchar(64) comment '维修工程师联系方式',
    is_shelf_life            char(1)     default '0' comment '是否保质期内',
    is_charge                char(1)     default '0' comment '是否收费',
    is_postpone_payment      char(1)     default '0' comment '是否延期付款',
    is_change_part           char(1)     default '0' comment '是否更换配件',
    fault_type               varchar(64) comment '故障类型',
    fault_description        varchar(256) comment '故障描述',
    fault_img                varchar(256) comment '故障图片',
    solve_method             varchar(64) comment '解决方案',
    solve_img                varchar(256) comment '解决图片',
    report_time              datetime comment '报修时间',
    repair_time              datetime comment '维修时间',
    require_arrive_time      datetime comment '要求到达时间',
    dispatch_time            datetime comment '派工时间',
    receive_time             datetime comment '接单时间',
    finish_time              datetime comment '完成时间',
    check_time               datetime comment '验收时间',
    check_rate               double      default 0.0 comment '验收评分',
    check_description        varchar(256) comment '验收描述',
    check_img                varchar(256) comment '验收书',
    check_sign_img           varchar(256) comment '验收签名',
    payment_log              json comment '付款信息',
    operation_log            json comment '操作日志',
    del_flag                 char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by                varchar(64) default '' comment '创建者',
    create_time              datetime    default current_timestamp comment '创建时间',
    update_by                varchar(64) default '' comment '更新者',
    update_time              datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '维修单表';

drop table if exists bs_device;
create table bs_device
(
    id                  bigint(20) auto_increment comment '编号',
    code                varchar(64) unique comment '设备编号',
    name                varchar(64) comment '设备名称',
    display_name        varchar(64) default '' comment '显示名称',
    nameplate           varchar(64) default '' comment '铭牌型号',
    root_company_name   varchar(64) default '' comment '总公司名称',
    model               varchar(64) comment '设备型号',
    hardware_id         bigint(20) comment '硬件编号',
    hardware_name       varchar(64) comment '硬件名称',
    gateway_id          bigint(20) comment '网关编号',
    gateway_name        varchar(64) comment '网关名称',
    customer_id         bigint(20) comment '客户编号',
    customer_name       varchar(64) comment '客户名称',
    industry            varchar(64) default '' comment '行业',
    agent_id            bigint(20) comment '代理商编号',
    agent_name          varchar(64) comment '代理商名称',
    project_id          bigint(20) comment '项目编号',
    project_name        varchar(64) comment '项目名称',
    charger_name        varchar(64) comment '负责人名称',
    charger_phone       varchar(64) comment '负责人电话',
    description         varchar(256) comment '设备描述',
    cmd_code            varchar(64) comment '485编号',
    replace_date        datetime comment '更换日期',
    replace_company     varchar(64) comment '更换单位',
    replacer_name       varchar(64) comment '更换人',
    replacer_phone      varchar(64) comment '更换人电话',
    device_img          varchar(256) comment '设备图片',
    rate_flow           varchar(64) comment '额定流量',
    area_data           varchar(256) comment '省市区',
    coordinate          varchar(256) comment '坐标',
    detail_address      varchar(256) comment '详细地址',
    sales_id            bigint(20) comment '销售员编号',
    sales_name          varchar(64) comment '销售员名称',
    sales_phone         varchar(64) comment '销售员电话',
    sales_order_code    varchar(64) comment '销售订单编号',
    sales_type          varchar(64) comment '销售类型',
    read_date           datetime comment '读取日期',
    active_date         datetime comment '激活日期',
    sales_date          datetime comment '销售日期',
    authorize_user      varchar(512) comment '授权用户',
    status              varchar(64) comment '状态',
    is_test             char(1)     default '0' comment '是否测试',
    is_alarm            char(1)     default '0' comment '是否报警',
    is_maintain         char(1)     default '0' comment '是否保养中',
    is_fix              char(1)     default '0' comment '是否维修中',
    is_pressure_point   char(1)     default '0' comment '是否显示压力露点',
    is_pressure_diff    char(1)     default '0' comment '是否显示压差',
    is_gas_regenerate   char(1)     default '0' comment '是否显示再生气耗',
    is_total_power_cost char(1)     default '0' comment '是否总耗统计',
    is_total_flow       char(1)     default '0' comment '是否总流量统计',
    is_air_power_cost   char(1)     default '0' comment '是否空压机电耗统计',
    is_dryer_flow       char(1)     default '0' comment '是否干燥机电耗统计',
    electricity_type    varchar(64) comment '用电类型',
    del_flag            char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '设备表';

drop table if exists bs_gateway;
create table bs_gateway
(
    id               bigint(20) auto_increment comment '编号',
    code             varchar(64) unique comment '网关编号',
    name             varchar(64) comment '网关名称',
    customer_id      bigint(20) comment '客户编号',
    customer_name    varchar(64) comment '客户名称',
    agent_id         bigint(20) comment '代理商编号',
    agent_name       varchar(64) comment '代理商名称',
    project_id       bigint(20) comment '项目编号',
    project_name     varchar(64) comment '项目名称',
    is_test          char(1)     default '0' comment '是否测试',
    read_interval    int comment '读取间隔(s)',
    description      varchar(256) comment '网关描述',
    gateway_img      varchar(256) comment '网关图片',
    area_data        varchar(256) comment '省市区',
    coordinate       varchar(256) comment '坐标',
    street           varchar(256) comment '街道',
    community        varchar(256) comment '社区',
    end_community    varchar(256) comment '小区',
    detail_address   varchar(256) comment '详细地址',
    ccid             varchar(64) comment 'CCID',
    sign_strength    varchar(64) comment '信号强度',
    gateway_status   varchar(64) comment '网关状态',
    card_number      int comment '物联网卡号',
    combo            varchar(64) comment '物联网卡套餐',
    used_traffic     varchar(64) comment '已用流量',
    card_open_date   datetime comment '物联网卡开卡时间',
    card_expire_date datetime comment '物联网卡到期时间',
    card_status      varchar(64) comment '物联网卡状态',
    del_flag         char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by        varchar(64) default '' comment '创建者',
    create_time      datetime    default current_timestamp comment '创建时间',
    update_by        varchar(64) default '' comment '更新者',
    update_time      datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '网关表';

drop table if exists bs_gateway_device;
create table bs_gateway_device
(
    id            bigint(20) auto_increment comment '编号',
    gateway_id    bigint(20) comment '网关编号',
    subnet_coed   varchar(64) comment '子网关编号',
    code          varchar(64) comment '设备编号',
    name          varchar(64) comment '设备名称',
    cmd_code      varchar(64) comment '485编号',
    hardware_id   bigint(20) comment '硬件编号',
    hardware_name varchar(64) comment '硬件名称',
    model_id      bigint(20) comment '型号编号',
    model_name    varchar(64) comment '型号名称',
    is_test       char(1)     default '0' comment '是否测试',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '网关设备表';


drop table if exists bs_hardware;
create table bs_hardware
(
    id           bigint(20) auto_increment comment '编号',
    code         varchar(64) unique comment '硬件编号',
    name         varchar(64) comment '硬件名称',
    product_id   bigint(20) comment '产品编号',
    product_name varchar(64) comment '产品名称',
    factory_id   bigint(20) comment '厂商编号',
    factory_name varchar(64) comment '厂商名称',
    description  varchar(256) comment '硬件描述',
    hardware_img varchar(256) comment '硬件图片',
    online_img   varchar(256) comment '在线图片',
    offline_img  varchar(256) comment '离线图片',
    alarm_img    varchar(256) comment '报警图片',
    running_img  varchar(256) comment '运行图片',
    read_command varchar(256) comment '读取命令',
    check_method varchar(256) comment '校验方式',
    del_flag     char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by    varchar(64) default '' comment '创建者',
    create_time  datetime    default current_timestamp comment '创建时间',
    update_by    varchar(64) default '' comment '更新者',
    update_time  datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '硬件表';

drop table if exists bs_hardware_property;
create table bs_hardware_property
(
    id            bigint(20) auto_increment comment '编号',
    hardware_id   bigint(20) comment '硬件编号',
    code          varchar(64) unique comment '属性编号',
    name          varchar(64) comment '属性名称',
    unit          varchar(64) comment '属性单位',
    instruct_num  varchar(64) comment '指令序号',
    read_location int comment '读取位置',
    read_length   int comment '读取长度',
    expand_factor double comment '扩大系数',
    is_little_end char(1)     default '0' comment '是否小端',
    type          varchar(64) comment '数据类型',
    serial_number int comment '数据序号',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '硬件属性表';

drop table if exists bs_product;
create table bs_product
(
    id          bigint(20) auto_increment comment '编号',
    code        varchar(64) comment '产品编号',
    name        varchar(64) comment '产品名称',
    flag        varchar(64) comment '产品标识',
    description varchar(256) comment '产品描述',
    product_img varchar(256) comment '产品图片',
    online_img  varchar(256) comment '在线图片',
    offline_img varchar(256) comment '离线图片',
    alarm_img   varchar(256) comment '报警图片',
    running_img varchar(256) comment '运行图片',
    del_flag    char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime    default current_timestamp comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '产品表';

drop table if exists bs_product_property;
create table bs_product_property
(
    id            bigint(20) auto_increment comment '编号',
    product_id    bigint(20) comment '产品编号',
    code          varchar(64) comment '属性编号',
    name          varchar(64) comment '属性名称',
    unit          varchar(64) comment '属性单位',
    max           int comment '最大值',
    min           int comment '最小值',
    icon          varchar(256) comment '属性图标',
    gro           varchar(64) comment '属性分组',
    type          varchar(64) comment '属性类型',
    is_accumulate char(1)     default '0' comment '是否累计',
    is_show       char(1)     default '0' comment '是否显示',
    is_chart      char(1)     default '0' comment '是否图表',
    is_setter     char(1)     default '0' comment '是否设置值',
    is_group      char(1)     default '0' comment '是否组态显示',
    is_alarm      char(1)     default '0' comment '是否报警',
    alarm_1       varchar(64) comment '1级报警值',
    alarm_2       varchar(64) comment '2级报警值',
    alarm_3       varchar(64) comment '3级报警值',
    error_flag    char(1)     default '0' comment '报警标识',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '产品属性表';

drop table if exists bs_product_model;
create table bs_product_model
(
    id          bigint(20) auto_increment comment '编号',
    product_id  bigint(20) comment '产品编号',
    code        varchar(64) comment '设备型号',
    name        varchar(64) comment '型号名称',
    description varchar(256) comment '型号描述',
    type        varchar(64) comment '型号类型',
    del_flag    char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime    default current_timestamp comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '产品型号表';

drop table if exists bs_product_fit;
create table bs_product_fit
(
    id          bigint(20) auto_increment comment '编号',
    product_id  bigint(20) comment '产品编号',
    code        varchar(64) comment '配件编号',
    name        varchar(64) comment '配件名称',
    price       decimal(10, 2) comment '配件价格',
    del_flag    char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime    default current_timestamp comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '产品配件表';

drop table if exists bs_product_alarm;
create table bs_product_alarm
(
    id          bigint(20) auto_increment comment '编号',
    product_id  bigint(20) comment '产品编号',
    code        varchar(64) comment '报警编号',
    name        varchar(64) comment '报警名称',
    alarm_1     varchar(64) comment '1级报警值',
    alarm_2     varchar(64) comment '2级报警值',
    alarm_3     varchar(64) comment '3级报警值',
    del_flag    char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime    default current_timestamp comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '产品报警表';


drop table if exists bs_product_monitor;
create table bs_product_monitor
(
    id                bigint(20) auto_increment comment '编号',
    customer_id       bigint(20) comment '客户编号',
    customer_name     varchar(64) comment '客户名称',
    production_date   datetime comment '生产日期',
    product_id        bigint(20) comment '产品编号',
    product_name      varchar(64) comment '产品名称',
    product_unit      varchar(64) comment '产品单位',
    qualified_count   int comment '合格数量',
    unqualified_count int comment '不合格数量',
    del_flag          char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime    default current_timestamp comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '生产管理表';

drop table if exists bs_revisit_bill;
create table bs_revisit_bill
(
    id            bigint(20) auto_increment comment '编号',
    code          varchar(64) comment '回访巡检保养编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64) comment '客户名称',
    visitor_id    bigint(20) comment '回访人编号',
    visitor_name  varchar(64) comment '回访人名称',
    contact       varchar(64) comment '联系方式',
    type          varchar(64) comment '回访/巡检',
    visit_method  varchar(64) comment '回访方式',
    visit_date    datetime comment '回访时间',
    description   varchar(256) comment '回访描述',
    customer_rate double comment '客户评价',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '回访巡检保养表';


drop table if exists bs_approval_order;
create table bs_approval_order
(
    id                           bigint(20) auto_increment comment '编号',
    approval_id                  bigint(20) comment '审批配置编号',
    approval_name                varchar(64) comment '审批配置名称',
    code                         varchar(64) comment '审核单编号',
    content                      varchar(256) comment '审批内容',
    data                         varchar(512) default '' comment '审批数据',
    status                       varchar(64) comment '审批状态',
    applier_id                   bigint(20) comment '申请人编号',
    applier_name                 varchar(64) comment '申请人名称',
    apply_time                   datetime comment '申请时间',
    current_process_id           bigint(20) comment '当前审批流程编号',
    current_process_name         varchar(64) comment '当前审批流程名称',
    current_approval_people_id   bigint(20) comment '当前审批人员编号',
    current_approval_people_name varchar(64) comment '当前审批人员名称',
    pre_approval_count           int          default 0 comment '待审批人数',
    del_flag                     char(1)      default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by                    varchar(64)  default '' comment '创建者',
    create_time                  datetime     default current_timestamp comment '创建时间',
    update_by                    varchar(64)  default '' comment '更新者',
    update_time                  datetime     default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '审批单表';

drop table if exists bs_approval_order_process;
create table bs_approval_order_process
(
    id                   bigint(20) auto_increment comment '编号',
    approval_order_id    bigint(20) comment '审批单编号',
    step_id              bigint(20) comment '审批步骤编号',
    name                 varchar(64) comment '步骤名称',
    amount               varchar(64) comment '审批金额',
    approval_people_id   bigint(20) comment '审批人员编号',
    approval_people_name varchar(64) comment '审批人员名称',
    status               varchar(64) comment '审批状态',
    approval_date        datetime    default current_timestamp comment '审批时间',
    del_flag             char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by            varchar(64) default '' comment '创建者',
    create_time          datetime    default current_timestamp comment '创建时间',
    update_by            varchar(64) default '' comment '更新者',
    update_time          datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '审批单流程表';

drop table if exists bs_approval;
create table bs_approval
(
    id          bigint(20) auto_increment comment '编号',
    code        varchar(64) comment '审批编号',
    name        varchar(64) comment '审批名称',
    del_flag    char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime    default current_timestamp comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '审批配置表';

drop table if exists bs_approval_step;
create table bs_approval_step
(
    id                   bigint(20) auto_increment comment '编号',
    approval_id          bigint(20) comment '审批配置编号',
    name                 varchar(64) comment '步骤名称',
    amount               varchar(64) comment '审批金额',
    approval_people_id   bigint(20) comment '审批人员编号',
    approval_people_name varchar(64) comment '审批人员名称',
    sort_weight          int         default 0 comment '排序',
    del_flag             char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by            varchar(64) default '' comment '创建者',
    create_time          datetime    default current_timestamp comment '创建时间',
    update_by            varchar(64) default '' comment '更新者',
    update_time          datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '审批配置步骤表';



drop table if exists bs_knowledge;
create table bs_knowledge
(
    id          bigint(20) auto_increment comment '编号',
    name        varchar(64) comment '文件名称',
    type        varchar(64) comment '文件类型',
    file_path   varchar(64) comment '文件路径',
    description varchar(64) default '' comment '描述',
    del_flag    char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime    default current_timestamp comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '知识库表';


drop table if exists bs_sales;
create table bs_sales
(
    id                 bigint(20) auto_increment comment '编号',
    user_id            bigint(20) comment '用户编号',
    user_name          varchar(64) default '' comment '员工账号',
    nick_name          varchar(64) default '' comment '员工名称',
    role_id            bigint(20) comment '角色编号',
    role_name          varchar(64) default '' comment '角色名称',
    dept_id            bigint(20) comment '部门编号',
    dept_name          varchar(64) default '' comment '部门名称',
    agent_count        int         default 0 comment '代理商数量',
    customer_count     int         default 0 comment '客户数量',
    air_compress_count int         default 0 comment '空压机数量',
    dry_compress_count int         default 0 comment '干燥机数量',
    ext_count          int         default 0 comment '其他设备数量',
    wx_public_id       varchar(64) default '' comment '公众号id',
    address            varchar(64) default '' comment '居住地址',
    del_flag           char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime    default current_timestamp comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '销售人员表';

drop table if exists bs_engineer_repair;
create table bs_engineer_repair
(
    id           bigint(20) auto_increment comment '编号',
    user_id      bigint(20) comment '用户编号',
    user_name    varchar(64) default '' comment '登陆账号',
    nick_name    varchar(64) default '' comment '用户名称',
    role_id      bigint(20) comment '角色编号',
    role_name    varchar(64) default '' comment '角色名称',
    dept_id      bigint(20) comment '部门编号',
    dept_name    varchar(64) default '' comment '部门名称',
    wx_public_id varchar(64) default '' comment '公众号id',
    age          int         default 0 comment '年龄',
    gender       char(1)     default '0' comment '性别',
    contract     varchar(64) default '' comment '联系方式',
    address      varchar(64) default '' comment '居住地址',
    del_flag     char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by    varchar(64) default '' comment '创建者',
    create_time  datetime    default current_timestamp comment '创建时间',
    update_by    varchar(64) default '' comment '更新者',
    update_time  datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '维修工程师表';

drop table if exists bs_end_customer;
create table bs_end_customer
(
    id                 bigint(20) auto_increment comment '编号',
    code               varchar(64) default '' comment '终端客户编码',
    name               varchar(64) default '' comment '终端客户名称',
    dept_id            bigint(20) comment '部门编号',
    dept_name          varchar(64) default '' comment '部门名称',
    user_id            bigint(20) comment '用户编号',
    user_name          varchar(64) default '' comment '用户名称',
    charger_id         bigint(20) comment '负责人编号',
    charger_name       varchar(64) default '' comment '负责人名称',
    phone              varchar(64) default '' comment '联系电话',
    air_compress_count int(11)     default 0 comment '空压机数量',
    dry_compress_count int(11)     default 0 comment '干燥机数量',
    ext_count          int(11)     default 0 comment '其他件数量',
    agent_id           bigint(20) comment '代理商编号',
    agent_name         varchar(64) default '' comment '代理商名称',
    sales_id           bigint(20) comment '销售人员编号',
    sales_name         varchar(64) default '' comment '销售人员名称',
    industry           varchar(64) default '' comment '行业',
    address            varchar(64) default '' comment '联系地址',
    description        varchar(64) default '' comment '描述',
    level              varchar(64) default '' comment '级别',
    flag               varchar(64) default '' comment '客户标识',
    material_img       varchar(64) default '' comment '组态图片',
    material_link      varchar(64) default '' comment '组态链接',
    coordinate         varchar(64) default '' comment '坐标',
    del_flag           char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime    default current_timestamp comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '终端客户表';

drop table if exists bs_agent;
create table bs_agent
(
    id                 bigint(20) auto_increment comment '编号',
    code               varchar(64) default '' comment '代理商编码',
    name               varchar(64) default '' comment '代理商名称',
    dept_id            bigint(20) comment '部门编号',
    dept_name          varchar(64) default '' comment '部门名称',
    user_id            bigint(20) comment '用户编号',
    user_name          varchar(64) default '' comment '用户名称',
    charger_id         bigint(20) comment '负责人编号',
    charger_name       varchar(64) default '' comment '负责人名称',
    customer_count     int(11)     default 0 comment '客户数量',
    air_compress_count int(11)     default 0 comment '压缩空气数量',
    dry_compress_count int(11)     default 0 comment '干燥机数量',
    ext_count          int(11)     default 0 comment '其他件数量',
    sales_id           bigint(20) comment '销售人员编号',
    sales_name         varchar(64) default '' comment '销售人员名称',
    phone              varchar(64) default '' comment '联系电话',
    address            varchar(64) default '' comment '联系地址',
    description        varchar(64) default '' comment '描述',
    area_type          varchar(64) default '' comment '运行数据省市区',
    air_compress_ratio varchar(64) default '' comment '压缩空气名称',
    coordinate         varchar(64) default '' comment '坐标',
    del_flag           char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime    default current_timestamp comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '代理商表';