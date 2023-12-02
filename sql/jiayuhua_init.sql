-- ----------------------------
-- 1、送货区域表
-- ----------------------------
drop table if exists jiayuhua_delivery_area;
create table jiayuhua_delivery_area
(
    id          bigint(20)   not null auto_increment comment '主键id',
    name        varchar(128) not null default '' comment '名称',
    create_by   varchar(64)  not null default '' comment '创建者',
    create_time datetime     not null default current_timestamp comment '创建时间',
    update_by   varchar(64)  not null default '' comment '更新者',
    update_time datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '送货区域表';

-- ----------------------------
-- 初始化-送货区域表
-- ----------------------------
insert into jiayuhua_delivery_area (name, create_by, update_by)
values ('广东东莞', 'admin', 'admin');

-- ----------------------------
-- 2、品名表
-- ----------------------------
drop table if exists jiayuhua_product_name;
create table jiayuhua_product_name
(
    id          bigint(20)   not null auto_increment comment '主键id',
    name        varchar(128) not null default '' comment '品名',
    unit        varchar(128) not null default '' comment '单位',
    create_by   varchar(64)  not null default '' comment '创建者',
    create_time datetime     not null default current_timestamp comment '创建时间',
    update_by   varchar(64)  not null default '' comment '更新者',
    update_time datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '品名表';

-- ----------------------------
-- 初始化-品名表
-- ----------------------------
insert into jiayuhua_product_name (name, unit, create_by, update_by)
values ('花生', '斤', 'admin', 'admin'),
       ('玉米', '个', 'admin', 'admin'),
       ('葵花籽', '吨', 'admin', 'admin');
-- ----------------------------
-- 3、销售区域表
-- ----------------------------
drop table if exists jiayuhua_sales_area;
create table jiayuhua_sales_area
(
    id             bigint(20)   not null auto_increment comment '主键id',
    port_name      varchar(128) not null default '' comment '港口名称',
    address        varchar(255) not null default '' comment '地址',
    principal      bigint(20)   not null comment '负责人ID',
    principal_name varchar(255) not null comment '负责人名称',
    create_by      varchar(64)  not null default '' comment '创建者',
    create_time    datetime     not null default current_timestamp comment '创建时间',
    update_by      varchar(64)  not null default '' comment '更新者',
    update_time    datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '销售区域表';

-- ----------------------------
-- 初始化-销售区域表
-- ----------------------------
insert into jiayuhua_sales_area (port_name, address, principal, principal_name, create_by, update_by)
VALUES ('天津港', '天津市北辰区', 1, 'admin', 'admin', 'admin'),
       ('惠州港', '惠州市大亚湾', 1, 'admin', 'admin', 'admin'),
       ('上海港', '上海市普陀区', 1, 'admin', 'admin', 'admin');
-- ----------------------------
-- 4、运输车队表
-- ----------------------------
drop table if exists jiayuhua_transport_fleet;
create table jiayuhua_transport_fleet
(
    id                            bigint(20)   not null auto_increment comment '主键id',
    unit_name                     varchar(255) not null default '' comment '单位名称',
    tax_id                        varchar(128)          default '' comment '税号',
    unified_social_credit_code    varchar(128) comment '统一社会信用代码',
    registered_address            varchar(255) comment '注册地址',
    registered_capital            varchar(32) comment '注册资金',
    payee_name                    varchar(64) comment '收款人',
    payment_account               varchar(128) comment '收款账号',
    bank_name                     varchar(255) comment '开户行',
    contact_person                varchar(64) comment '联系人',
    contact_number                varchar(32) comment '联电话',
    responsible                   bigint(20)   not null comment '责任人ID',
    responsible_name              varchar(255) not null comment '责任人',
    reconciliation_contact        varchar(64) comment '对账联系人',
    reconciliation_contact_number varchar(32) comment '对账联系电话',
    receiving_email               varchar(128) comment '收件邮箱',
    appendix_1                    varchar(255) comment '附件1',
    appendix_2                    varchar(255) comment '附件2',
    appendix_3                    varchar(255) comment '附件3',
    billing_address               varchar(255) comment '开票地址',
    billing_phone                 varchar(32) comment '开票电话',
    fax                           varchar(64) comment '传真',
    area                          varchar(8) comment '区域',
    create_by                     varchar(64)  not null default '' comment '创建者',
    create_time                   datetime     not null default current_timestamp comment '创建时间',
    update_by                     varchar(64)  not null default '' comment '更新者',
    update_time                   datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '运输车队表';

-- ----------------------------
-- 初始化-运输车队表
-- ----------------------------
insert into jiayuhua_transport_fleet (unit_name, tax_id, unified_social_credit_code, registered_address,
                                      registered_capital,
                                      payee_name, payment_account, bank_name, contact_person, contact_number,
                                      responsible,
                                      responsible_name, reconciliation_contact, reconciliation_contact_number,
                                      receiving_email,
                                      billing_address, billing_phone, fax, area, create_by, update_by)
VALUES ('锦州嘉鑫华货物代理有限公司',
        '91210700MA0TTGTXXP',
        '91210700MA0TTGTXXP',
        '辽宁省锦州经济技术开发区滨海花园17-31号',
        '100万',
        '锦州嘉鑫华货物代理有限公司',
        '410100645305262',
        '锦州银行股份有限公司天桥支行',
        '张文凯',
        '15204150995',
        '1',
        '管理员',
        '张文凯',
        '15204150995',
        '',
        '',
        '',
        '',
        '北方',
        '管理员',
        '管理员');

-- ----------------------------
-- 5、港口表
-- ----------------------------
drop table if exists jiayuhua_port;
create table jiayuhua_port
(
    id                            bigint(20)   not null auto_increment comment '主键id',
    port_name                     varchar(255) not null default '' comment '港口名称',
    tax_id                        varchar(128)          default '' comment '税号',
    unified_social_credit_code    varchar(128) comment '统一社会信用代码',
    registered_address            varchar(255) comment '注册地址',
    registered_capital            varchar(32) comment '注册资金',
    payee_name                    varchar(64) comment '收款人',
    payment_account               varchar(128) comment '收款账号',
    bank_name                     varchar(255) comment '开户行',
    contact_person                varchar(64) comment '联系人',
    contact_number                varchar(32) comment '联电话',
    responsible                   bigint(20)   not null comment '责任人ID',
    responsible_name              varchar(255) not null comment '责任人',
    reconciliation_contact        varchar(64) comment '对账联系人',
    reconciliation_contact_number varchar(32) comment '对账联系电话',
    receiving_email               varchar(128) comment '收件邮箱',
    appendix_1                    varchar(255) comment '附件1',
    appendix_2                    varchar(255) comment '附件2',
    appendix_3                    varchar(255) comment '附件3',
    billing_address               varchar(255) comment '开票地址',
    billing_phone                 varchar(32) comment '开票电话',
    fax                           varchar(64) comment '传真',
    port_type                     varchar(16) comment '港口类型',
    remark                        varchar(255) comment '备注',
    create_by                     varchar(64)  not null default '' comment '创建者',
    create_time                   datetime     not null default current_timestamp comment '创建时间',
    update_by                     varchar(64)  not null default '' comment '更新者',
    update_time                   datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '港口表';

-- ----------------------------
-- 初始化-港口表
-- ----------------------------
insert into jiayuhua_port (port_name, tax_id, unified_social_credit_code, registered_address,
                           registered_capital,
                           payee_name, payment_account, bank_name, contact_person, contact_number,
                           responsible,
                           responsible_name, reconciliation_contact, reconciliation_contact_number,
                           receiving_email,
                           billing_address, billing_phone, fax, port_type, create_by, update_by)
VALUES ('锦州港', '', '', '', '', '', '', '', '', '', '1', '管理员', '', '', '', '', '', '', '启运港', '管理员',
        '管理员'),
       ('花都巴江', '', '', '', '', '', '', '', '', '', '1', '管理员', '', '', '', '', '', '', '目的港', '管理员',
        '管理员');

-- ----------------------------
-- 6、船务公司表
-- ----------------------------
drop table if exists jiayuhua_shipping_company;
create table jiayuhua_shipping_company
(
    id                            bigint(20)   not null auto_increment comment '主键id',
    unit_name                     varchar(255) not null default '' comment '公司名称',
    start_port                    bigint(20)   not null comment '起始港口id',
    start_port_name               varchar(255) not null default '' comment '起始港口',
    registered_address            varchar(255) comment '注册地址',
    registered_capital            varchar(32) comment '注册资金',
    payee_name                    varchar(64) comment '收款人',
    payment_account               varchar(128) comment '收款账号',
    bank_name                     varchar(255) comment '开户行',
    contact_person                varchar(64) comment '联系人',
    contact_number                varchar(32) comment '联电话',
    billing_information           varchar(32) comment '开票信息',
    responsible                   bigint(20)   not null comment '责任人ID',
    responsible_name              varchar(255) not null comment '责任人',
    reconciliation_contact        varchar(64) comment '对账联系人',
    reconciliation_contact_number varchar(32) comment '对账联系电话',
    receiving_email               varchar(128) comment '收件邮箱',
    appendix_1                    varchar(255) comment '附件1',
    appendix_2                    varchar(255) comment '附件2',
    appendix_3                    varchar(255) comment '附件3',
    create_by                     varchar(64)  not null default '' comment '创建者',
    create_time                   datetime     not null default current_timestamp comment '创建时间',
    update_by                     varchar(64)  not null default '' comment '更新者',
    update_time                   datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '船务公司表';

-- ----------------------------
-- 初始化-船务公司表
-- ----------------------------
insert into jiayuhua_shipping_company (unit_name, start_port, start_port_name, registered_address,
                                       registered_capital,
                                       payee_name, payment_account, bank_name, contact_person, contact_number,
                                       billing_information, responsible,
                                       responsible_name, reconciliation_contact, reconciliation_contact_number,
                                       receiving_email, create_by, update_by)
VALUES ('广州侨益嘉华供应链服务有限公司', '1000000', '锦州港', '', '', '', '', '', 'aa', '13060695000', '', '1',
        '管理员', '', '', '', '管理员',
        '管理员'),
       ('锦州安通', '1000000', '锦州港', '', '', '', '', '', 'bb', '13060695000', '', '1', '管理员', '', '', '',
        '管理员',
        '管理员');

-- ----------------------------
-- 7、供应商表
-- ----------------------------
drop table if exists jiayuhua_supplier;
create table jiayuhua_supplier
(
    id                               bigint(20)   not null auto_increment comment '主键id',
    unit_name                        varchar(255) not null default '' comment '单位名称',
    tax_id                           varchar(128)          default '' comment '税号',
    unified_social_credit_code       varchar(128) comment '统一社会信用代码',
    registered_address               varchar(255) comment '注册地址',
    registered_capital               varchar(32) comment '注册资金',
    payee_name                       varchar(64) comment '收款人',
    payment_account                  varchar(128) comment '收款账号',
    bank_name                        varchar(255) comment '开户行',
    contact_person                   varchar(64) comment '业务联系人',
    contact_number                   varchar(32) comment '业务联电话',
    responsible                      bigint(20)   not null comment '责任人ID',
    responsible_name                 varchar(255) not null comment '我司责任人',
    reconciliation_contact           varchar(64) comment '对账联系人',
    reconciliation_contact_number    varchar(32) comment '对账联系电话',
    receiving_email                  varchar(128) comment '电子邮箱',
    fax                              varchar(64) comment '传真电话',
    billing_info                     varchar(255) comment '开票信息',
    billing_phone                    varchar(32) comment '开票电话',
    business_license_expiration_date timestamp comment '营业执照到期时间',
    power_of_attorney_expires        timestamp comment '委托书到期时间',
    appendix_1                       varchar(255) comment '附件1',
    appendix_2                       varchar(255) comment '附件2',
    appendix_3                       varchar(255) comment '附件3',
    remark                           varchar(255) comment '备注',
    create_by                        varchar(64)  not null default '' comment '创建者',
    create_time                      datetime     not null default current_timestamp comment '创建时间',
    update_by                        varchar(64)  not null default '' comment '更新者',
    update_time                      datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '供应商表';

-- ----------------------------
-- 初始化-运输车队表
-- ----------------------------
insert into jiayuhua_supplier (unit_name, tax_id, unified_social_credit_code, registered_address, registered_capital,
                               payee_name, payment_account, bank_name, contact_person, contact_number, responsible,
                               responsible_name, reconciliation_contact, reconciliation_contact_number, receiving_email,
                               fax, billing_info, billing_phone,
                               remark, create_by, update_by)
VALUES ('黑山县志楠粮贸商行', '912107260762859704', '912107260762859704', '黑山县新立屯镇二街第0002959号', '50万',
        '黑山县志楠粮贸商行',
        '0708009109248056835', '中国工商银行黑山县支行', '黄光明', '13841882073', '1', '管理员', '朱研', '15940652380',
        '', '', '',
        '', '', '管理员', '管理员'),
       ('黑山县汇昌粮食贸易有限公司', '91210726318654944B', '91210726318654944B', '黑山县镇安乡马屯村', '500万',
        '黑山县汇昌粮食贸易有限公司',
        '06557901040026052', '中国农业银行股份有限公司黑山县支行', '张洪博', '13941632626', '1', '管理员', '刘娜',
        '13188117915',
        '', '', '',
        '', '', '管理员', '管理员');


-- ----------------------------
-- 8、供应商拜访记录表
-- ----------------------------
drop table if exists jiayuhua_supplier_visit_record;
create table jiayuhua_supplier_visit_record
(
    id            bigint(20)   not null auto_increment comment '主键id',
    supplier_id   bigint(20)   not null comment '供应商ID',
    supplier_name varchar(255) not null default '' comment '供应商名称',
    visit_date    timestamp comment '拜访日期',
    status        varchar(16) comment '状态',
    content       blob comment '内容',
    remark        varchar(255) comment '备注',
    create_by     varchar(64)  not null default '' comment '创建者',
    create_time   datetime     not null default current_timestamp comment '创建时间',
    update_by     varchar(64)  not null default '' comment '更新者',
    update_time   datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '供应商拜访记录表';

-- ----------------------------
-- 9、销售客户表
-- ----------------------------
drop table if exists jiayuhua_sales_customer;
create table jiayuhua_sales_customer
(
    id                               bigint(20)   not null auto_increment comment '主键id',
    unit_name                        varchar(255) not null default '' comment '单位名称',
    tax_id                           varchar(128)          default '' comment '税号',
    unified_social_credit_code       varchar(128) comment '统一社会信用代码',
    registered_address               varchar(255) comment '注册地址',
    registered_capital               varchar(32) comment '注册资金',
    payee_name                       varchar(64) comment '收款人',
    payment_account                  varchar(128) comment '收款账号',
    bank_name                        varchar(255) comment '开户行',
    contact_person                   varchar(64) comment '业务联系人',
    contact_number                   varchar(32) comment '业务联电话',
    shipping_address                 varchar(255) comment '客户收货地址',
    responsible                      bigint(20)   not null comment '责任人ID',
    responsible_name                 varchar(255) not null comment '我司责任人',
    reconciliation_contact           varchar(64) comment '对账联系人',
    reconciliation_contact_number    varchar(32) comment '对账联系电话',
    receiving_email                  varchar(128) comment '电子邮箱',
    billing_info                     varchar(255) comment '开票信息',
    fax                              varchar(64) comment '传真电话',
    sales_area                       bigint(20) comment '销售区域ID',
    sales_area_name                  varchar(128) comment '销售区域',
    delivery_area                    bigint(20) comment '送货区域ID',
    delivery_area_name               varchar(128) comment '送货区域',
    port_to_door_freight_rate        varchar(64) comment '港口到门运价',
    account_period                   varchar(128) comment '账期',
    business_license_expiration_date timestamp comment '营业执照到期时间',
    power_of_attorney_expires        timestamp comment '委托书到期时间',
    line_of_credit                   varchar(64) comment '授信额度',
    appendix_1                       varchar(255) comment '附件1',
    appendix_2                       varchar(255) comment '附件2',
    appendix_3                       varchar(255) comment '附件3',
    remark                           varchar(255) comment '备注',
    create_by                        varchar(64)  not null default '' comment '创建者',
    create_time                      datetime     not null default current_timestamp comment '创建时间',
    update_by                        varchar(64)  not null default '' comment '更新者',
    update_time                      datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '销售客户表';

-- ----------------------------
-- 初始化-销售客户表
-- ----------------------------

-- ----------------------------
-- 10、销售客户拜访记录表
-- ----------------------------
drop table if exists jiayuhua_sales_customer_visit_record;
create table jiayuhua_sales_customer_visit_record
(
    id                  bigint(20)   not null auto_increment comment '主键id',
    sales_customer_id   bigint(20)   not null comment '销售客户ID',
    sales_customer_name varchar(255) not null default '' comment '销售客户名称',
    visit_date          timestamp comment '拜访日期',
    status              varchar(16) comment '状态',
    content             blob comment '内容',
    remark              varchar(255) comment '备注',
    create_by           varchar(64)  not null default '' comment '创建者',
    create_time         datetime     not null default current_timestamp comment '创建时间',
    update_by           varchar(64)  not null default '' comment '更新者',
    update_time         datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '销售客户拜访记录表';

-- ----------------------------
-- 11、融资公司表
-- ----------------------------
drop table if exists jiayuhua_financing_company;
create table jiayuhua_financing_company
(
    id                               bigint(20)   not null auto_increment comment '主键id',
    unit_name                        varchar(255) not null default '' comment '单位名称',
    tax_id                           varchar(128)          default '' comment '税号',
    unified_social_credit_code       varchar(128) comment '统一社会信用代码',
    registered_address               varchar(255) comment '注册地址',
    registered_capital               varchar(32) comment '注册资金',
    payee_name                       varchar(64) comment '收款人',
    payment_account                  varchar(128) comment '收款账号',
    bank_name                        varchar(255) comment '开户行',
    contact_person                   varchar(64) comment '业务联系人',
    contact_number                   varchar(32) comment '业务联系电话',
    responsible                      bigint(20)   not null comment '对接负责人ID',
    responsible_name                 varchar(255) not null comment '对接负责人',
    reconciliation_contact           varchar(64) comment '对账联系人',
    reconciliation_contact_number    varchar(32) comment '对账联系电话',
    receiving_email                  varchar(128) comment '邮箱',
    fax                              varchar(64) comment '传真',
    billing_info                     varchar(255) comment '开票信息',
    business_license_expiration_date timestamp comment '营业执照到期时间',
    create_by                        varchar(64)  not null default '' comment '创建者',
    create_time                      datetime     not null default current_timestamp comment '创建时间',
    update_by                        varchar(64)  not null default '' comment '更新者',
    update_time                      datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '融资公司表';

-- ----------------------------
-- 12、仓储单位表
-- ----------------------------
drop table if exists jiayuhua_storage_unit;
create table jiayuhua_storage_unit
(
    id                         bigint(20)   not null auto_increment comment '主键id',
    unit_name                  varchar(255) not null default '' comment '单位名称',
    tax_id                     varchar(128)          default '' comment '税号',
    unified_social_credit_code varchar(128) comment '统一社会信用代码',
    registered_address         varchar(255) comment '注册地址',
    registered_capital         varchar(32) comment '注册资金',
    payee_name                 varchar(64) comment '收款人',
    payment_account            varchar(128) comment '收款账号',
    bank_name                  varchar(255) comment '开户行',
    contact_person             varchar(64) comment '业务联系人',
    contact_number             varchar(32) comment '业务联系电话',
    responsible                bigint(20)   not null comment '对接负责人ID',
    responsible_name           varchar(255) not null comment '对接负责人',
    receiving_email            varchar(128) comment '邮箱',
    address                    varchar(255) comment '地址',
    billing_info               varchar(255) comment '开票信息',
    fax                        varchar(64) comment '传真',
    appendix_1                 varchar(255) comment '附件1',
    appendix_2                 varchar(255) comment '附件2',
    appendix_3                 varchar(255) comment '附件3',
    status                     varchar(32) comment '仓储单位状态',
    remark                     varchar(255) comment '备注',
    create_by                  varchar(64)  not null default '' comment '创建者',
    create_time                datetime     not null default current_timestamp comment '创建时间',
    update_by                  varchar(64)  not null default '' comment '更新者',
    update_time                datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '仓储单位表';

-- ----------------------------
-- 13、港口相关单位表
-- ----------------------------
drop table if exists jiayuhua_port_related_unit;
create table jiayuhua_port_related_unit
(
    id                         bigint(20)   not null auto_increment comment '主键id',
    unit_name                  varchar(255) not null default '' comment '单位名称',
    tax_id                     varchar(128)          default '' comment '税号',
    unified_social_credit_code varchar(128) comment '统一社会信用代码',
    registered_address         varchar(255) comment '注册地址',
    registered_capital         varchar(32) comment '注册资金',
    payee_name                 varchar(64) comment '收款人',
    payment_account            varchar(128) comment '收款账号',
    bank_name                  varchar(255) comment '开户行',
    contact_person             varchar(64) comment '业务联系人',
    contact_number             varchar(32) comment '业务联系电话',
    responsible                bigint(20)   not null comment '对接负责人ID',
    responsible_name           varchar(255) not null comment '对接负责人',
    receiving_email            varchar(128) comment '邮箱',
    address                    varchar(255) comment '地址',
    billing_address            varchar(255) comment '开票地址',
    billing_phone              varchar(255) comment '开票电话',
    fax                        varchar(64) comment '传真',
    appendix_1                 varchar(255) comment '附件1',
    appendix_2                 varchar(255) comment '附件2',
    appendix_3                 varchar(255) comment '附件3',
    charges                    varchar(255) comment '收费标准',
    remark                     varchar(255) comment '备注',
    create_by                  varchar(64)  not null default '' comment '创建者',
    create_time                datetime     not null default current_timestamp comment '创建时间',
    update_by                  varchar(64)  not null default '' comment '更新者',
    update_time                datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '港口相关单位表';

-- ----------------------------
-- 13、采购融资协议表
-- ----------------------------
drop table if exists jiayuhua_purchase_financing_agreement;
create table jiayuhua_purchase_financing_agreement
(
    id                      bigint(20)   not null auto_increment comment '主键id',
    from_no                 varchar(255) not null default '' comment '协议号',
    related_financiers      bigint(20)   not null comment '关联融资方ID',
    related_financiers_name varchar(128)          default '' comment '关联融资方',
    order_expiration_time   datetime comment '融资方付款委托书到期时间',
    agreement_start_date    datetime comment '协议开始日期',
    agreement_end_date      datetime comment '协议截止日期',
    amount                  varchar(32) comment '融资金额',
    interest                varchar(16) comment '利息',
    profit                  varchar(32) comment '利润',
    rent                    varchar(32) comment '租金',
    storage_fee             varchar(32) comment '仓储费',
    fee_1                   varchar(32) comment '费用1',
    fee_2                   varchar(32) comment '费用2',
    create_by               varchar(64)  not null default '' comment '创建者',
    create_time             datetime     not null default current_timestamp comment '创建时间',
    update_by               varchar(64)  not null default '' comment '更新者',
    update_time             datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '采购融资协议表';

-- ----------------------------
-- 14、采购单表
-- ----------------------------
drop table if exists jiayuhua_purchase_form;
create table jiayuhua_purchase_form
(
    id                        bigint(20)   not null auto_increment comment '主键id',
    contract_no               varchar(255) not null default '' comment '合同号',
    purchase_date             timestamp comment '采购时间',
    supplier                  bigint(20) comment '供应商ID',
    supplier_name             varchar(128) comment '供应商',
    supplier_responsible      bigint(20) comment '供应商负责人ID',
    supplier_responsible_name varchar(128) comment '供应商负责人',
    financier_1               varchar(128) comment '融资方1',
    financier_no_1            varchar(128) comment '融资协议1',
    financier_2               varchar(128) comment '融资方2',
    financier_no_2            varchar(128) comment '融资协议2',
    cost                      varchar(64) comment '成本',
    type                      varchar(16) comment '类型',
    remark                    varchar(255) comment '备注',
    create_by                 varchar(64)  not null default '' comment '创建者',
    create_time               datetime     not null default current_timestamp comment '创建时间',
    update_by                 varchar(64)  not null default '' comment '更新者',
    update_time               datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '采购单表';

-- ----------------------------
-- 15、采购单详情表
-- ----------------------------
drop table if exists jiayuhua_purchase_form_detail;
create table jiayuhua_purchase_form_detail
(
    id                  bigint(20)   not null auto_increment comment '主键id',
    contract_no         varchar(255) not null default '' comment '采购单号',
    supplier_id         bigint(20) comment '供应商ID',
    supplier_name       varchar(128) comment '供应商',
    product_id          bigint(20) comment '产品ID',
    product_name        varchar(128) comment '产品',
    unit_price          varchar(32) comment '单价',
    weight              varchar(32) comment '重量',
    settlement_pound    varchar(32) comment '结算磅',
    boxes_num           varchar(32) comment '箱数',
    delivery            varchar(16) comment '是否包到港',
    invoicing           varchar(16) comment '是否开票',
    delivery_start_time datetime comment '交货开始时间',
    delivery_end_time   datetime comment '交货截止时间',
    payment_time        datetime comment '付款时间',
    create_by           varchar(64)  not null default '' comment '创建者',
    create_time         datetime     not null default current_timestamp comment '创建时间',
    update_by           varchar(64)  not null default '' comment '更新者',
    update_time         datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '采购单详情表';

-- ----------------------------
-- 16、采购评分表
-- ----------------------------
drop table if exists jiayuhua_purchase_score;
create table jiayuhua_purchase_score
(
    id                            bigint(20)   not null auto_increment comment '主键id',
    contract_no                   varchar(255) not null default '' comment '采购单号',
    supplier_id                   bigint(20) comment '供应商ID',
    supplier_name                 varchar(128) comment '供应商',
    goods_quality                 varchar(16) comment '货物质量评分',
    packing_equipment             varchar(16) comment '装箱设备评分',
    packing_speed                 varchar(16) comment '装箱速度评分',
    cooperation_loading_personnel varchar(16) comment '装箱人员配合程度评分',
    loading_integrity             varchar(16) comment '装货诚信度评分',
    food_and_accommodation        varchar(16) comment '监装业务人员食宿评分',
    overall_rating                varchar(16) comment '综合评分',
    evaluate                      varchar(255) comment '评价',
    appraiser_id                  bigint(20) comment '评价人ID',
    appraiser_name                varchar(128) comment '评价人',
    create_by                     varchar(64)  not null default '' comment '创建者',
    create_time                   datetime     not null default current_timestamp comment '创建时间',
    update_by                     varchar(64)  not null default '' comment '更新者',
    update_time                   datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '采购评分表';
