drop table if exists jyh_sea_transport;
create table jyh_sea_transport
(
    id                    bigint(20)  not null auto_increment comment '海运公司编号',
    code                  varchar(64) not null comment '海运公司编码',
    name                  varchar(64) not null comment '海运公司名称',
    business_charger      varchar(64) comment '业务联系人',
    business_phone        varchar(64) comment '业务联系电话',
    entrust_expire_time   datetime    null comment '委托到期时间',
    unit_charger_id       bigint(20) comment '单位负责人编号',
    unit_charger_name     varchar(64) comment '单位负责人姓名',
    appendix              text        null comment '附件',
    receive_name          varchar(64) comment '收款账户名称',
    receive_account       varchar(64) comment '收款账户',
    open_bank             varchar(64) comment '开户银行',
    ledge_person          varchar(64) comment '法人',
    tax_id                varchar(64) comment '税号,统一社会信用代码（或身份证号）',
    register_address      varchar(64) comment '注册地址',
    register_capital      varchar(64) comment '注册资金',
    paid_register_capital varchar(64) comment '实缴资金',
    license_expire_time   datetime    null comment '营业执照过期时间',
    reconcile_connect     varchar(64) comment '对账联系人',
    reconcile_phone       varchar(64) comment '对账联系电话',
    email                 varchar(64) comment '邮箱',
    fax                   varchar(64) comment '传真',
    remark                varchar(255) comment '备注',
    del_flag              char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by             varchar(64) default '' comment '创建者',
    create_time           datetime    default current_timestamp comment '创建时间',
    update_by             varchar(64) default '' comment '更新者',
    update_time           datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '海运公司表';

drop table if exists jyh_sea_transport_fee;
create table jyh_sea_transport_fee
(
    id               bigint(20)  not null auto_increment comment '费用编号',
    sea_transport_id bigint(20)  not null comment '海运公司编号',
    port_name        varchar(64) not null comment '港口名称',
    charge_fee       varchar(64) not null comment '港杂费',
    bill_fee         varchar(64) not null comment '打单费',
    extra_1_fee      varchar(64) not null comment '附加费1',
    extra_2_fee      varchar(64) not null comment '附加费2',
    extra_3_fee      varchar(64) not null comment '附加费3',
    extra_4_fee      varchar(64) not null comment '附加费4',
    remark           varchar(255) comment '备注',
    del_flag         char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by        varchar(64) default '' comment '创建者',
    create_time      datetime    default current_timestamp comment '创建时间',
    update_by        varchar(64) default '' comment '更新者',
    update_time      datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '海运公司启运港固定费用表';

drop table if exists jyh_supplier;
create table jyh_supplier
(
    id                    bigint(20)  not null auto_increment comment '供应商编号',
    code                  varchar(64) not null comment '供应商编码',
    name                  varchar(64) not null comment '供应商名称',
    business_charger      varchar(64) comment '业务联系人',
    business_phone        varchar(64) comment '业务联系电话',
    entrust_expire_time   datetime    null comment '委托到期时间',
    unit_charger_id       bigint(20) comment '单位负责人编号',
    unit_charger_name     varchar(64) comment '单位负责人姓名',
    appendix              text        null comment '附件',
    receive_name          varchar(64) comment '收款账户名称',
    receive_account       varchar(64) comment '收款账户',
    open_bank             varchar(64) comment '开户银行',
    ledge_person          varchar(64) comment '法人',
    tax_id                varchar(64) comment '税号,统一社会信用代码（或身份证号）',
    register_address      varchar(64) comment '注册地址',
    register_capital      varchar(64) comment '注册资金',
    paid_register_capital varchar(64) comment '实缴资金',
    license_expire_time   datetime    null comment '营业执照过期时间',
    reconcile_connect     varchar(64) comment '对账联系人',
    reconcile_phone       varchar(64) comment '对账联系电话',
    email                 varchar(64) comment '邮箱',
    fax                   varchar(64) comment '传真',
    remark                varchar(255) comment '备注',
    del_flag              char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by             varchar(64) default '' comment '创建者',
    create_time           datetime    default current_timestamp comment '创建时间',
    update_by             varchar(64) default '' comment '更新者',
    update_time           datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '供应商表';