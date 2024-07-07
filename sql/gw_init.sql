-- ----------------------------
-- 1、收支明细表
-- ----------------------------
drop table if exists gw_io_detail;
create table gw_io_detail
(
    io_detail_id    bigint(20)  not null auto_increment comment '收支明细id',
    province_id     bigint(20)  not null comment '省id',
    province_name   varchar(64) not null comment '省名',
    area_id         bigint(20)  not null comment '区域id',
    area_name       varchar(64) not null comment '区域名称',
    store_id        bigint(20)  not null comment '门店id',
    store_name      varchar(64) not null comment '门店名称',
    type            varchar(4)   default '' comment '收支类型',
    content         varchar(64)  default '' comment '明细',
    record_date     datetime comment '收支日期',
    amount          double       default 0.0 comment '金额',
    append          longtext comment '凭证/发票',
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
    deposit_id    bigint(20)  not null auto_increment comment '押金id',
    province_id   bigint(20)  not null comment '省id',
    province_name varchar(64) not null comment '省名',
    area_id       bigint(20)  not null comment '区域id',
    area_name     varchar(64) not null comment '区域名称',
    store_id      bigint(20)  not null comment '门店id',
    store_name    varchar(64) not null comment '门店名称',
    type          varchar(4)   default '' comment '收支类型',
    content       varchar(64)  default '' comment '明细',
    record_date   datetime comment '收支日期',
    amount        double       default 0.0 comment '金额',
    append        longtext comment '凭证/发票',
    report_person varchar(64)  default '' comment '报单人',
    audit         varchar(4)   default '' comment '审核状态',
    remark        varchar(256) default '' comment '备注',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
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
    province_id          bigint(20)  not null comment '省id',
    province_name        varchar(64) not null comment '省名',
    area_id              bigint(20)  not null comment '区域id',
    area_name            varchar(64) not null comment '区域名称',
    store_id             bigint(20)  not null comment '门店id',
    store_name           varchar(64) not null comment '门店名称',
    record_date          datetime comment '汇总日期',
    increase_count       double       default 0.0 comment '增长数量',
    remark               varchar(256) default '' comment '备注',
    create_by            varchar(64)  default '' comment '创建者',
    create_time          datetime comment '创建时间',
    update_by            varchar(64)  default '' comment '更新者',
    update_time          datetime comment '更新时间',
    primary key (customer_increase_id)
) engine = innodb
  auto_increment = 200 comment = '会员增长表';
