-- ----------------------------
-- 1、收支明细表
-- ----------------------------
drop table if exists gw_io_detail;
create table gw_io_detail
(
    io_detail_id    bigint(20)  not null auto_increment comment '收支明细id',
    province_name   varchar(64) not null comment '省名',
    area_name       varchar(64) not null comment '区域名称',
    store_name      varchar(64) not null comment '门店名称',
    type            varchar(4)   default '' comment '收支类型',
    content         varchar(64)  default '' comment '明细',
    record_date     datetime comment '收支日期',
    amount          double       default 0.0 comment '金额',
    append          longtext comment '凭证/发票',
    dept varchar(4) default '' comment '部门',
    audit           varchar(4)   default '' comment '审核状态',
    province_manage varchar(64)  default '' comment '省总经理',
    remark          varchar(256) default '' comment '备注',
    create_by       varchar(64)  default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64)  default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (io_detail_id)
) engine = innodb
  auto_increment = 200 comment = '收支明细表';

-- ----------------------------
-- 2、押金表
-- ----------------------------
drop table if exists gw_deposit;
create table gw_deposit
(
    deposit_id      bigint(20)  not null auto_increment comment '押金id',
    province_name   varchar(64) not null comment '省名',
    area_name       varchar(64) not null comment '区域名称',
    store_name      varchar(64) not null comment '门店名称',
    type            varchar(4)   default '' comment '收支类型',
    content         varchar(64)  default '' comment '明细',
    record_date     datetime comment '收支日期',
    amount          double       default 0.0 comment '金额',
    append          longtext comment '凭证/发票',
    report_person   varchar(64)  default '' comment '报单人',
    audit           varchar(4)   default '' comment '审核状态',
    province_manage varchar(64)  default '' comment '省总经理',
    remark          varchar(256) default '' comment '备注',
    create_by       varchar(64)  default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64)  default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (deposit_id)
) engine = innodb
  auto_increment = 200 comment = '押金表';
-- ----------------------------
-- 3、会员增长表
-- ----------------------------
drop table if exists gw_customer_increase;
create table gw_customer_increase
(
    customer_increase_id bigint(20)  not null auto_increment comment '会员增长id',
    province_name        varchar(64) not null comment '省名',
    area_name            varchar(64) not null comment '区域名称',
    store_name           varchar(64) not null comment '门店名称',
    record_date          datetime comment '汇总日期',
    increase_count       double       default 0.0 comment '增长数量',
    audit           varchar(4)  default '' comment '审核状态',
    province_manage varchar(64) default '' comment '省总经理',
    remark               varchar(256) default '' comment '备注',
    create_by            varchar(64)  default '' comment '创建者',
    create_time          datetime comment '创建时间',
    update_by            varchar(64)  default '' comment '更新者',
    update_time          datetime comment '更新时间',
    primary key (customer_increase_id)
) engine = innodb
  auto_increment = 200 comment = '会员增长表';
-- ----------------------------
-- 4、出入库表
-- ----------------------------
drop table if exists gw_storage;
create table gw_storage
(
    storage_id          bigint(20)  not null auto_increment comment '仓储id',
    province_name       varchar(64) not null comment '省名',
    area_name           varchar(64) not null comment '区域名称',
    store_name          varchar(64) not null comment '门店名称',
    product_name        varchar(64) not null comment '物品名称',
    storage_date        datetime    not null comment '日期',
    barreled_1_storage  double       default 0.0 comment '5L*4桶装',
    barreled_2_storage  double       default 0.0 comment '12升装',
    barreled_3_storage  double       default 0.0 comment '15升装',
    barreled_4_storage  double       default 0.0 comment '18.9升装',
    barreled_1_outbound double       default 0.0 comment '5L*4桶装',
    barreled_2_outbound double       default 0.0 comment '12升装',
    barreled_3_outbound double       default 0.0 comment '15升装',
    barreled_4_outbound double       default 0.0 comment '18.9升装',
    bottled_storage  double     default 0.0 comment '小瓶水(箱)',
    tray_storage     double     default 0.0 comment '托盘(个)',
    bottled_outbound double     default 0.0 comment '小瓶水(箱)',
    tray_outbound    double     default 0.0 comment '托盘(个)',
    audit            varchar(4) default '' comment '审核状态',
    remark              varchar(256) default '' comment '备注',
    create_by           varchar(64)  default '' comment '创建者',
    create_time         datetime comment '创建时间',
    update_by           varchar(64)  default '' comment '更新者',
    update_time         datetime comment '更新时间',
    primary key (storage_id)
) engine = innodb
  auto_increment = 200 comment = '出入库表';
-- ----------------------------
-- 4、公司明细表
-- ----------------------------
drop table if exists gw_company_detail;
create table gw_company_detail
(
    storage_id    bigint(20)  not null auto_increment comment '仓储id',
    province_name varchar(64) not null comment '省名',
    area_name     varchar(64) not null comment '区域名称',
    store_name    varchar(64) not null comment '门店名称',
    type          varchar(4)  not null comment '收支类型',
    storage_date  datetime    not null comment '日期',
    amount        double       default 0.0 comment '金额',
    append        longtext comment '凭证/发票',
    detail        varchar(64)  default '' comment '明细',
    bill          varchar(4)   default '' comment '是否有发票',
    audit         varchar(4)   default '' comment '审核状态',
    remark        varchar(256) default '' comment '备注',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (storage_id)
) engine = innodb
  auto_increment = 200 comment = '公司明细表';
-- ----------------------------
-- 5、工厂明细表
-- ----------------------------
drop table if exists gw_factory_detail;
create table gw_factory_detail
(
    storage_id   bigint(20) not null auto_increment comment '仓储id',
    type         varchar(4) not null comment '收支类型',
    storage_date datetime   not null comment '日期',
    amount       double       default 0.0 comment '金额',
    append       longtext comment '凭证/发票',
    detail       varchar(64)  default '' comment '明细',
    bill         varchar(4)   default '' comment '是否有发票',
    audit        varchar(4)   default '' comment '审核状态',
    remark       varchar(256) default '' comment '备注',
    create_by    varchar(64)  default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64)  default '' comment '更新者',
    update_time  datetime comment '更新时间',
    primary key (storage_id)
) engine = innodb
  auto_increment = 200 comment = '工厂明细表';
-- ----------------------------
-- 6、工厂销售收入台账表
-- ----------------------------
drop table if exists gw_factory_sales_ledger;
create table gw_factory_sales_ledger
(
    id           bigint(20)  not null auto_increment comment '编号',
    product_date datetime    not null comment '生产日期',
    factory_date datetime    not null comment '出厂日期',
    product_name varchar(64) not null comment '产品名称',
    spec         varchar(64) not null comment '规格型号',
    unit         varchar(64) not null comment '单位',
    count        double       default 0.0 comment '数量',
    unit_price   double       default 0.0 comment '单价',
    amount       double       default 0.0 comment '金额',
    ship_dest    varchar(64) not null comment '发货目的地',
    customer_name varchar(64) not null comment '客户名称',
    ship_check   varchar(4)   default '' comment '发货检查',
    remark       varchar(256) default '' comment '备注',
    create_by    varchar(64)  default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64)  default '' comment '更新者',
    update_time  datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '工厂销售收入台账表';
-- ----------------------------
-- 7、工厂销售收入台账收款明细表
-- ----------------------------
drop table if exists gw_factory_sales_ledger_detail;
create table gw_factory_sales_ledger_detail
(
    id             bigint(20) not null auto_increment comment '编号',
    ledger_id      bigint(20) not null comment '台账编号',
    receive_date   datetime   not null comment '收款日期',
    receive_amount double      default 0.0 comment '收款金额',
    create_by      varchar(64) default '' comment '创建者',
    create_time    datetime comment '创建时间',
    update_by      varchar(64) default '' comment '更新者',
    update_time    datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '工厂销售收入台账收款明细表';
-- ----------------------------
-- 8、工厂生产物料出入库记录表
-- ----------------------------
drop table if exists gw_factory_mater_io_record;
create table gw_factory_mater_io_record
(
    id           bigint(20)  not null auto_increment comment '编号',
    product_name varchar(64) not null comment '物料名称',
    io_date      datetime    not null comment '出入库日期',
    belong   varchar(64) not null comment '所属店',
    unit         varchar(64) not null comment '单位',
    income   double default 0.0 comment '提货',
    outgo    double default 0.0 comment '回桶',
    returned double default 0.0 comment '退桶',
    stock    double default 0.0 comment '线上销售',
    value    double default 0.0 comment '线下销售',
    img          varchar(2048) comment '图片',
    audit        varchar(64)  default '' comment '审核状态',
    remark       varchar(256) default '' comment '备注',
    create_by    varchar(64)  default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64)  default '' comment '更新者',
    update_time  datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '工厂生产物料出入库记录表';
