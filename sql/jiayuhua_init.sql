-- ----------------------------
-- 1、公司表
-- ----------------------------
drop table if exists jiayuhua_company;
create table jiayuhua_company
(
    id                     bigint(20) not null auto_increment comment '主键id',
    name                   varchar(128) default '' comment '名称',
    tax_id                 varchar(128) default '' comment '税号',
    credit_id              varchar(128) default '' comment '信用代码',
    register_address       varchar(255) default '' comment '注册地址',
    register_capital       varchar(64)  default '' comment '注册资金',
    collection_name        varchar(64)  default '' comment '收款人',
    collection_account     varchar(64)  default '' comment '收款账户',
    bank_name              varchar(128) default '' comment '开户行名称',
    business_contract      varchar(64)  default '' comment '业务联系人',
    business_contract_tel  varchar(64)  default '' comment '业务联系电话',
    business_principal     varchar(64)  default '' comment '业务负责人',
    business_principal_tel varchar(64)  default '' comment '业务负责电话',
    statement_contract     varchar(64)  default '' comment '对账联系人',
    statement_tel          varchar(32)  default '' comment '对账联系电话',
    email                  varchar(128) default '' comment '邮箱',
    fax                    varchar(16)  default '' comment '传真',
    invoice_name           varchar(128) default '' comment '开票名称',
    invoice_tax_id         varchar(64)  default '' comment '开票税号',
    invoice_address        varchar(255) default '' comment '开票地址',
    invoice_tel            varchar(32)  default '' comment '开票电话',
    create_by              varchar(64)  default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)  default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '公司表';

-- ----------------------------
-- 2、附件表
-- ----------------------------
drop table if exists jiayuhua_appendix;
create table jiayuhua_appendix
(
    id          bigint(20) not null auto_increment comment '主键id',
    name        varchar(128) default '' comment '文件名称',
    url         varchar(255) default '' comment '路径',
    type        varchar(16)  default '' comment '类型',
    create_by   varchar(64)  default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)  default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '附件表';

-- ----------------------------
-- 3、公司附件关联表
-- ----------------------------
drop table if exists jiayuhua_rel_company_appendix;
create table jiayuhua_rel_company_appendix
(
    company_id  bigint(20) not null comment '公司ID',
    appendix_id bigint(20) not null comment '附件ID',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (company_id, appendix_id)
) engine = innodb
  auto_increment = 1000000 comment = '公司附件关联表';
-- ----------------------------
-- 4、港口表
-- ----------------------------
drop table if exists jiayuhua_port;
create table jiayuhua_port
(
    id                     bigint(20) not null auto_increment comment '主键id',
    name                   varchar(128)        default '' comment '名称',
    tax_id                 varchar(128)        default '' comment '税号',
    credit_id              varchar(128)        default '' comment '信用代码',
    register_address       varchar(255)        default '' comment '注册地址',
    register_capital       varchar(64)         default '' comment '注册资金',
    collection_name        varchar(64)         default '' comment '收款人',
    collection_account     varchar(64)         default '' comment '收款账户',
    bank_name              varchar(128)        default '' comment '开户行名称',
    principal              bigint(20) not null default 0 comment '我司负责人id',
    business_contract      varchar(64)         default '' comment '业务联系人',
    business_contract_tel  varchar(64)         default '' comment '业务联系电话',
    business_principal     varchar(64)         default '' comment '业务负责人',
    business_principal_tel varchar(64)         default '' comment '业务负责电话',
    statement_contract     varchar(64)         default '' comment '对账联系人',
    statement_tel          varchar(32)         default '' comment '对账联系电话',
    email                  varchar(128)        default '' comment '邮箱',
    fax                    varchar(16)         default '' comment '传真',
    invoice_name           varchar(128)        default '' comment '开票名称',
    invoice_tax_id         varchar(64)         default '' comment '开票税号',
    invoice_address        varchar(255)        default '' comment '开票地址',
    invoice_tel            varchar(32)         default '' comment '开票电话',
    belong                 varchar(32)         default '' comment '归属',
    create_by              varchar(64)         default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)         default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 2000000 comment = '港口表';


-- ----------------------------
-- 5、商品表
-- ----------------------------
drop table if exists jiayuhua_product;
create table jiayuhua_product
(
    id          bigint(20) not null auto_increment comment '主键id',
    name        varchar(128) default '' comment '商品名称',
    unit        varchar(32)  default '' comment '单位',
    create_by   varchar(64)  default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)  default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '商品表';

-- ----------------------------
-- 6、船务公司表
-- ----------------------------
drop table if exists jiayuhua_ship_company;
create table jiayuhua_ship_company
(
    id                     bigint(20) not null auto_increment comment '主键id',
    name                   varchar(128)        default '' comment '名称',
    tax_id                 varchar(128)        default '' comment '税号',
    credit_id              varchar(128)        default '' comment '信用代码',
    register_address       varchar(255)        default '' comment '注册地址',
    register_capital       varchar(64)         default '' comment '注册资金',
    collection_name        varchar(64)         default '' comment '收款人',
    collection_account     varchar(64)         default '' comment '收款账户',
    bank_name              varchar(128)        default '' comment '开户行名称',
    principal              bigint(20) not null default 0 comment '我司负责人id',
    port                   bigint(20) not null default 0 comment '港口id',
    business_contract      varchar(64)         default '' comment '业务联系人',
    business_contract_tel  varchar(64)         default '' comment '业务联系电话',
    business_principal     varchar(64)         default '' comment '业务负责人',
    business_principal_tel varchar(64)         default '' comment '业务负责电话',
    statement_contract     varchar(64)         default '' comment '对账联系人',
    statement_tel          varchar(32)         default '' comment '对账联系电话',
    email                  varchar(128)        default '' comment '邮箱',
    fax                    varchar(16)         default '' comment '传真',
    invoice_name           varchar(128)        default '' comment '开票名称',
    invoice_tax_id         varchar(64)         default '' comment '开票税号',
    invoice_address        varchar(255)        default '' comment '开票地址',
    invoice_tel            varchar(32)         default '' comment '开票电话',
    create_by              varchar(64)         default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)         default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 3000000 comment = '船务公司表';

-- ----------------------------
-- 7、车队表
-- ----------------------------
drop table if exists jiayuhua_fleet;
create table jiayuhua_fleet
(
    id                     bigint(20) not null auto_increment comment '主键id',
    name                   varchar(128)        default '' comment '名称',
    tax_id                 varchar(128)        default '' comment '税号',
    credit_id              varchar(128)        default '' comment '信用代码',
    register_address       varchar(255)        default '' comment '注册地址',
    register_capital       varchar(64)         default '' comment '注册资金',
    collection_name        varchar(64)         default '' comment '收款人',
    collection_account     varchar(64)         default '' comment '收款账户',
    bank_name              varchar(128)        default '' comment '开户行名称',
    principal              bigint(20) not null default 0 comment '我司负责人id',
    business_contract      varchar(64)         default '' comment '业务联系人',
    business_contract_tel  varchar(64)         default '' comment '业务联系电话',
    business_principal     varchar(64)         default '' comment '业务负责人',
    business_principal_tel varchar(64)         default '' comment '业务负责电话',
    statement_contract     varchar(64)         default '' comment '对账联系人',
    statement_tel          varchar(32)         default '' comment '对账联系电话',
    email                  varchar(128)        default '' comment '邮箱',
    fax                    varchar(16)         default '' comment '传真',
    invoice_name           varchar(128)        default '' comment '开票名称',
    invoice_tax_id         varchar(64)         default '' comment '开票税号',
    invoice_address        varchar(255)        default '' comment '开票地址',
    invoice_tel            varchar(32)         default '' comment '开票电话',
    belong                 varchar(32)         default '' comment '归属',
    create_by              varchar(64)         default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)         default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 4000000 comment = '车队表';


-- ----------------------------
-- 8、销售区域表
-- ----------------------------
drop table if exists jiayuhua_sales_area;
create table jiayuhua_sales_area
(
    id          bigint(20) not null auto_increment comment '主键id',
    name        varchar(128)        default '' comment '名称',
    principal   bigint(20) not null default 0 comment '我司负责人id',
    port        bigint(20) not null default 0 comment '港口id',
    create_by   varchar(64)         default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)         default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '销售区域表';

-- ----------------------------
-- 9、融资单位表
-- ----------------------------
drop table if exists jiayuhua_finance_unit;
create table jiayuhua_finance_unit
(
    id                     bigint(20) not null auto_increment comment '主键id',
    name                   varchar(128)        default '' comment '名称',
    tax_id                 varchar(128)        default '' comment '税号',
    credit_id              varchar(128)        default '' comment '信用代码',
    register_address       varchar(255)        default '' comment '注册地址',
    register_capital       varchar(64)         default '' comment '注册资金',
    collection_name        varchar(64)         default '' comment '收款人',
    collection_account     varchar(64)         default '' comment '收款账户',
    bank_name              varchar(128)        default '' comment '开户行名称',
    principal              bigint(20) not null default 0 comment '我司负责人id',
    business_contract      varchar(64)         default '' comment '业务联系人',
    business_contract_tel  varchar(64)         default '' comment '业务联系电话',
    business_principal     varchar(64)         default '' comment '业务负责人',
    business_principal_tel varchar(64)         default '' comment '业务负责电话',
    statement_contract     varchar(64)         default '' comment '对账联系人',
    statement_tel          varchar(32)         default '' comment '对账联系电话',
    email                  varchar(128)        default '' comment '邮箱',
    fax                    varchar(16)         default '' comment '传真',
    invoice_name           varchar(128)        default '' comment '开票名称',
    invoice_tax_id         varchar(64)         default '' comment '开票税号',
    invoice_address        varchar(255)        default '' comment '开票地址',
    invoice_tel            varchar(32)         default '' comment '开票电话',
    license_expiry         timestamp           default current_timestamp() comment '执照到期时间',
    create_by              varchar(64)         default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)         default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 5000000 comment = '融资单位表';


-- ----------------------------
-- 10、仓储单位表
-- ----------------------------
drop table if exists jiayuhua_store_unit;
create table jiayuhua_store_unit
(
    id                     bigint(20) not null auto_increment comment '主键id',
    name                   varchar(128)        default '' comment '名称',
    tax_id                 varchar(128)        default '' comment '税号',
    credit_id              varchar(128)        default '' comment '信用代码',
    register_address       varchar(255)        default '' comment '注册地址',
    register_capital       varchar(64)         default '' comment '注册资金',
    collection_name        varchar(64)         default '' comment '收款人',
    collection_account     varchar(64)         default '' comment '收款账户',
    bank_name              varchar(128)        default '' comment '开户行名称',
    principal              bigint(20) not null default 0 comment '我司负责人id',
    business_contract      varchar(64)         default '' comment '业务联系人',
    business_contract_tel  varchar(64)         default '' comment '业务联系电话',
    business_principal     varchar(64)         default '' comment '业务负责人',
    business_principal_tel varchar(64)         default '' comment '业务负责电话',
    statement_contract     varchar(64)         default '' comment '对账联系人',
    statement_tel          varchar(32)         default '' comment '对账联系电话',
    email                  varchar(128)        default '' comment '邮箱',
    fax                    varchar(16)         default '' comment '传真',
    invoice_name           varchar(128)        default '' comment '开票名称',
    invoice_tax_id         varchar(64)         default '' comment '开票税号',
    invoice_address        varchar(255)        default '' comment '开票地址',
    invoice_tel            varchar(32)         default '' comment '开票电话',
    address                varchar(255)        default '' comment '地址',
    property_right         varchar(32)         default '' comment '物权',
    create_by              varchar(64)         default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)         default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 6000000 comment = '仓储单位表';


-- ----------------------------
-- 10、港口相关单位表
-- ----------------------------
drop table if exists jiayuhua_port_related_unit;
create table jiayuhua_port_related_unit
(
    id                     bigint(20) not null auto_increment comment '主键id',
    name                   varchar(128)        default '' comment '名称',
    tax_id                 varchar(128)        default '' comment '税号',
    credit_id              varchar(128)        default '' comment '信用代码',
    register_address       varchar(255)        default '' comment '注册地址',
    register_capital       varchar(64)         default '' comment '注册资金',
    collection_name        varchar(64)         default '' comment '收款人',
    collection_account     varchar(64)         default '' comment '收款账户',
    bank_name              varchar(128)        default '' comment '开户行名称',
    principal              bigint(20) not null default 0 comment '我司负责人id',
    business_contract      varchar(64)         default '' comment '业务联系人',
    business_contract_tel  varchar(64)         default '' comment '业务联系电话',
    business_principal     varchar(64)         default '' comment '业务负责人',
    business_principal_tel varchar(64)         default '' comment '业务负责电话',
    statement_contract     varchar(64)         default '' comment '对账联系人',
    statement_tel          varchar(32)         default '' comment '对账联系电话',
    email                  varchar(128)        default '' comment '邮箱',
    fax                    varchar(16)         default '' comment '传真',
    invoice_name           varchar(128)        default '' comment '开票名称',
    invoice_tax_id         varchar(64)         default '' comment '开票税号',
    invoice_address        varchar(255)        default '' comment '开票地址',
    invoice_tel            varchar(32)         default '' comment '开票电话',
    create_by              varchar(64)         default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)         default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 7000000 comment = '港口相关单位表';


-- ----------------------------
-- 11、港口相关单位费用表
-- ----------------------------
drop table if exists jiayuhua_port_related_unit_fee;
create table jiayuhua_port_related_unit_fee
(
    id          bigint(20) not null auto_increment comment '主键id',
    unit_id     bigint(20) not null comment '港口相关单位id',
    name        varchar(128) default '' comment '名称',
    type        varchar(32)  default '' comment '费用类型',
    fee         varchar(32)  default '' comment '费用',
    create_by   varchar(64)  default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)  default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '港口相关单位费用表';


-- ----------------------------
-- 12、供应商表
-- ----------------------------
drop table if exists jiayuhua_supplier;
create table jiayuhua_supplier
(
    id                     bigint(20) not null auto_increment comment '主键id',
    name                   varchar(128)        default '' comment '名称',
    tax_id                 varchar(128)        default '' comment '税号',
    credit_id              varchar(128)        default '' comment '信用代码',
    register_address       varchar(255)        default '' comment '注册地址',
    register_capital       varchar(64)         default '' comment '注册资金',
    collection_name        varchar(64)         default '' comment '收款人',
    collection_account     varchar(64)         default '' comment '收款账户',
    bank_name              varchar(128)        default '' comment '开户行名称',
    principal              bigint(20) not null default 0 comment '我司负责人id',
    business_contract      varchar(64)         default '' comment '业务联系人',
    business_contract_tel  varchar(64)         default '' comment '业务联系电话',
    business_principal     varchar(64)         default '' comment '业务负责人',
    business_principal_tel varchar(64)         default '' comment '业务负责电话',
    statement_contract     varchar(64)         default '' comment '对账联系人',
    statement_tel          varchar(32)         default '' comment '对账联系电话',
    email                  varchar(128)        default '' comment '邮箱',
    fax                    varchar(16)         default '' comment '传真',
    invoice_name           varchar(128)        default '' comment '开票名称',
    invoice_tax_id         varchar(64)         default '' comment '开票税号',
    invoice_address        varchar(255)        default '' comment '开票地址',
    invoice_tel            varchar(32)         default '' comment '开票电话',
    license_expiry         timestamp           default current_timestamp() comment '执照到期时间',
    entrust_expiry         timestamp           default current_timestamp() comment '委托到期时间',
    create_by              varchar(64)         default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)         default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 8000000 comment = '供应商表';


-- ----------------------------
-- 13、供应商拜访记录表
-- ----------------------------
drop table if exists jiayuhua_supplier_visit_record;
create table jiayuhua_supplier_visit_record
(
    id           bigint(20) not null auto_increment comment '主键id',
    supplier_id  bigint(20) not null comment '供应商id',
    content      varchar(128)        default '' comment '拜访内容',
    status       varchar(32)         default '' comment '状态',
    principal    bigint(20) not null default 0 comment '我司负责人id',
    visit_expiry timestamp           default current_timestamp() comment '拜访时间时间',
    create_by    varchar(64)         default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64)         default '' comment '更新者',
    update_time  datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '供应商拜访记录表';


-- ----------------------------
-- 14、仓储协议表
-- ----------------------------
drop table if exists jiayuhua_store_agreement;
create table jiayuhua_store_agreement
(
    id                   bigint(20) not null auto_increment comment '主键id',
    store_id             bigint(20) not null comment '仓库id',
    agreement_start_date timestamp   default current_timestamp() comment '协议开始时间',
    agreement_end_date   timestamp   default current_timestamp() comment '协议结束时间',
    rent                 varchar(32) default '0' comment '租金',
    free_day             varchar(16) default '0' comment '免堆期',
    over_fee             varchar(32) default '0' comment '超期费',
    over_fee_type        varchar(16) default '' comment '超期费用类型',
    package_fee          varchar(32) default '0' comment '装箱费',
    package_fee_type     varchar(16) default '' comment '装箱费类型',
    trailer_fee          varchar(32) default '0' comment '拖车费',
    weighing_fee         varchar(32) default '0' comment '过磅费',
    weighing_fee_type    varchar(32) default '' comment '过磅费类型',
    create_by            varchar(64) default '' comment '创建者',
    create_time          datetime comment '创建时间',
    update_by            varchar(64) default '' comment '更新者',
    update_time          datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '仓储协议表';

-- ----------------------------
-- 15、融资协议表
-- ----------------------------
drop table if exists jiayuhua_finance_agreement;
create table jiayuhua_finance_agreement
(
    id                    bigint(20)  not null auto_increment comment '主键id',
    protocol_num          varchar(32) not null default '' comment '协议号',
    agreement_num         varchar(32)          default '' comment '合同号',
    finance_company_id    bigint(20)  not null comment '融资公司id',
    payment_order_expires timestamp            default current_timestamp() comment '付款委托到期时间',
    agreement_start_date  timestamp            default current_timestamp() comment '协议开始时间',
    agreement_end_date    timestamp            default current_timestamp() comment '协议结束时间',
    interest              varchar(32)          default '0' comment '利息',
    interest_type         varchar(16)          default '0' comment '利息类型',
    rent                  varchar(32)          default '0' comment '租金',
    rent_type             varchar(16)          default '0' comment '租金类型',
    profit                varchar(32)          default '0' comment '利润',
    profit_type           varchar(16)          default '0' comment '利润类型',
    store                 varchar(32)          default '0' comment '仓储费',
    store_type            varchar(16)          default '0' comment '仓储费用',
    create_by             varchar(64)          default '' comment '创建者',
    create_time           datetime comment '创建时间',
    update_by             varchar(64)          default '' comment '更新者',
    update_time           datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '融资协议表';


-- ----------------------------
-- 16、融资协议拓展费用表
-- ----------------------------
drop table if exists jiayuhua_finance_agreement_ext;
create table jiayuhua_finance_agreement_ext
(
    id           bigint(20) not null auto_increment comment '主键id',
    agreement_id bigint(20) not null comment '融资协议id',
    name         varchar(32) default '' comment '名称',
    type         varchar(16) default '0' comment '类型',
    value        varchar(32) default '0' comment '费用',
    create_by    varchar(64) default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64) default '' comment '更新者',
    update_time  datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '融资协议拓展费用表';
-- ----------------------------
-- 17、采购单表
-- ----------------------------
drop table if exists jiayuhua_purchase_order;
create table jiayuhua_purchase_order
(
    id          bigint(20)  not null auto_increment comment '主键id',
    order_num   varchar(32) not null default '' comment '合同号',
    supplier_id bigint(20)  not null comment '供应商id',
    principal   bigint(20)  not null default 0 comment '我司负责人id',
    type        varchar(16)          default '0' comment '类型',
    remark      varchar(128)         default '' comment '备注',
    create_by   varchar(64)          default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)          default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '采购单表';

-- ----------------------------
-- 18、采购单详情表
-- ----------------------------
drop table if exists jiayuhua_purchase_order_detail;
create table jiayuhua_purchase_order_detail
(
    id                  bigint(20) not null auto_increment comment '主键id',
    order_id            bigint(20) not null comment '采购单id',
    product_id          bigint(20) not null comment '商品id',
    unit_price          varchar(32) default '0' comment '单价',
    count               varchar(32) default '0' comment '数量',
    settle_pound        varchar(16) default '0' comment '结算磅',
    box_count           varchar(16) default '0' comment '箱数',
    delivery            varchar(8)  default '0' comment '包到港',
    invoicing           varchar(8)  default '0' comment '开票',
    delivery_start_date timestamp   default current_timestamp() comment '开始交货时间',
    delivery_end_date   timestamp   default current_timestamp() comment '截止交货时间',
    payment_date        timestamp   default current_timestamp() comment '付款时间',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '采购单详情表';

-- ----------------------------
-- 19、入库表
-- ----------------------------
drop table if exists jiayuhua_store_storage;
create table jiayuhua_store_storage
(
    id                bigint(20) not null auto_increment comment '主键id',
    num               varchar(32)         default '' comment '入库单号',
    store_unit_id     bigint(20) not null comment '仓库id',
    storage_date      datetime            default current_timestamp() comment '入库日期',
    purchase_order_id bigint(20) not null comment '采购单id',
    principal         bigint(20) not null default 0 comment '我司负责人id',
    remark            varchar(255)        default '' comment '备注',
    create_by         varchar(64)         default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)         default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '入库表';

-- ----------------------------
-- 20、入库详情表
-- ----------------------------
drop table if exists jiayuhua_store_storage_detail;
create table jiayuhua_store_storage_detail
(
    id                     bigint(20)  not null auto_increment comment '主键id',
    store_storage_id       bigint(20)  not null comment '入库单id',
    storage_date           datetime             default current_timestamp() comment '入库日期',
    product_id             bigint(20)  not null comment '商品id',
    product_count          varchar(32) not null default '0' comment '商品数量',
    purchase_unit_price    varchar(32) not null default '0' comment '商品采购单价',
    purchase_invoice_price varchar(32) not null default '0' comment '商品开票单价',
    invoice_info           varchar(128)         default '0' comment '开票信息',
    drop_deduction         varchar(32)          default '0' comment '超掉量扣款',
    fleet_id               bigint(20)  not null comment '车队id',
    create_by              varchar(64)          default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)          default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '入库详情表';

-- ----------------------------
-- 21、入库质检表
-- ----------------------------
drop table if exists jiayuhua_store_storage_inspection;
create table jiayuhua_store_storage_inspection
(
    id                   bigint(20) not null auto_increment comment '主键id',
    store_storage_id     bigint(20) not null comment '入库单id',
    inspection_date      datetime            default current_timestamp() comment '检测日期',
    vomit                varchar(32)         default '' comment '呕吐毒素检测',
    gibberella           varchar(32)         default '' comment '赤霉毒素检测',
    gibberella_principal bigint(20) not null default 0 comment '赤霉毒素负责人id',
    remark               varchar(255)        default '' comment '备注',
    create_by            varchar(64)         default '' comment '创建者',
    create_time          datetime comment '创建时间',
    update_by            varchar(64)         default '' comment '更新者',
    update_time          datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '入库质检表';


-- ----------------------------
-- 22、出库表
-- ----------------------------
drop table if exists jiayuhua_store_outbound;
create table jiayuhua_store_outbound
(
    id                bigint(20)  not null auto_increment comment '主键id',
    num               varchar(32)          default '' comment '出库单号',
    store_unit_id     bigint(20)  not null comment '仓库id',
    outbound_date     datetime             default current_timestamp() comment '出库日期',
    purchase_order_id bigint(20)  not null comment '采购单id',
    principal         bigint(20)  not null default 0 comment '我司负责人id',
    outbound_type     varchar(16) not null default '' comment '出库形式',
    remark            varchar(255)         default '' comment '备注',
    create_by         varchar(64)          default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)          default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '出库表';


-- ----------------------------
-- 23、出库详情表
-- ----------------------------
drop table if exists jiayuhua_store_outbound_detail;
create table jiayuhua_store_outbound_detail
(
    id                bigint(20)  not null auto_increment comment '主键id',
    store_outbound_id bigint(20)  not null comment '出库单id',
    store_storage_id  bigint(20)  not null comment '入库单id',
    outbound_date     datetime             default current_timestamp() comment '出库日期',
    product_id        bigint(20)  not null comment '商品id',
    product_count     varchar(32) not null default '0' comment '商品数量',
    create_by         varchar(64)          default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)          default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '出库详情表';


-- ----------------------------
-- 24、出库质检表
-- ----------------------------
drop table if exists jiayuhua_store_outbound_inspection;
create table jiayuhua_store_outbound_inspection
(
    id                   bigint(20) not null auto_increment comment '主键id',
    store_outbound_id    bigint(20) not null comment '出库单id',
    inspection_date      datetime            default current_timestamp() comment '检测日期',
    vomit                varchar(32)         default '' comment '呕吐毒素检测',
    gibberella           varchar(32)         default '' comment '赤霉毒素检测',
    gibberella_principal bigint(20) not null default 0 comment '赤霉毒素负责人id',
    remark               varchar(255)        default '' comment '备注',
    create_by            varchar(64)         default '' comment '创建者',
    create_time          datetime comment '创建时间',
    update_by            varchar(64)         default '' comment '更新者',
    update_time          datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '出库质检表';


-- ----------------------------
-- 25、运输面板表
-- ----------------------------
drop table if exists jiayuhua_transport_panel;
create table jiayuhua_transport_panel
(
    id                bigint(20)  not null auto_increment comment '主键id',
    purchase_order_id bigint(20)  not null comment '采购单id',
    outset_id         bigint(20)  not null comment '起点仓库id',
    destination_type  varchar(16) not null comment '目的地类型',
    destination_id    bigint(20)  not null comment '目的地id',
    product_id        bigint(20)  not null comment '商品',
    productCount      int          default 0 comment '商品数量',
    transport_status  varchar(16)  default '' comment '运输状态',
    belong            varchar(16)  default '' comment '当前归属',
    remark            varchar(255) default '' comment '备注',
    create_by         varchar(64)  default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)  default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '运输面板表';


-- ----------------------------
-- 26、销售客户表
-- ----------------------------
drop table if exists jiayuhua_customer;
create table jiayuhua_customer
(
    id                     bigint(20)  not null auto_increment comment '主键id',
    name                   varchar(128)         default '' comment '名称',
    tax_id                 varchar(128)         default '' comment '税号',
    credit_id              varchar(128)         default '' comment '信用代码',
    register_address       varchar(255)         default '' comment '注册地址',
    register_capital       varchar(64)          default '' comment '注册资金',
    collection_name        varchar(64)          default '' comment '收款人',
    collection_account     varchar(64)          default '' comment '收款账户',
    bank_name              varchar(128)         default '' comment '开户行名称',
    principal              bigint(20)  not null default 0 comment '我司负责人id',
    business_contract      varchar(64)          default '' comment '业务联系人',
    business_contract_tel  varchar(64)          default '' comment '业务联系电话',
    business_principal     varchar(64)          default '' comment '业务负责人',
    business_principal_tel varchar(64)          default '' comment '业务负责电话',
    statement_contract     varchar(64)          default '' comment '对账联系人',
    statement_tel          varchar(32)          default '' comment '对账联系电话',
    email                  varchar(128)         default '' comment '邮箱',
    fax                    varchar(16)          default '' comment '传真',
    invoice_name           varchar(128)         default '' comment '开票名称',
    invoice_tax_id         varchar(64)          default '' comment '开票税号',
    invoice_address        varchar(255)         default '' comment '开票地址',
    invoice_tel            varchar(32)          default '' comment '开票电话',
    account_period         varchar(32)          default '0' comment '账期',
    ship_address           varchar(255)         default '' comment '收货地址',
    ship_port_id           bigint(20)  not null default 0 comment '送货片区港口id',
    credit_line            varchar(16) not null default '0' comment '授信额度',
    license_expiry         timestamp            default current_timestamp() comment '执照到期时间',
    entrust_expiry         timestamp            default current_timestamp() comment '委托到期时间',
    create_by              varchar(64)          default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)          default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 9000000 comment = '销售客户表';


-- ----------------------------
-- 27、销售客户拜访记录表
-- ----------------------------
drop table if exists jiayuhua_customer_visit_record;
create table jiayuhua_customer_visit_record
(
    id           bigint(20) not null auto_increment comment '主键id',
    customer_id  bigint(20) not null comment '销售客户id',
    content      varchar(128)        default '' comment '拜访内容',
    status       varchar(32)         default '' comment '状态',
    principal    bigint(20) not null default 0 comment '我司负责人id',
    visit_expiry timestamp           default current_timestamp() comment '拜访时间时间',
    create_by    varchar(64)         default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64)         default '' comment '更新者',
    update_time  datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '销售客户拜访记录表';

-- ----------------------------
-- 28、采购评分表
-- ----------------------------
drop table if exists jiayuhua_purchase_rate;
create table jiayuhua_purchase_rate
(
    id                        bigint(20) not null auto_increment comment '主键id',
    order_id                  bigint(20) not null comment '采购单id',
    rate_date                 datetime     default current_timestamp() comment '评分日期',
    evaluate                  varchar(255) default '' comment '评价',
    evaluate_user_id          bigint(20)   default 0 comment '评价人id',
    product_quality_rate      float        default 0.0 comment '货物质量评分',
    package_device_rate       float        default 0.0 comment '装箱设备评分',
    package_speed_rate        float        default 0.0 comment '装箱速度评分',
    loader_coordinate_rate    float        default 0.0 comment '装货人员配合程度评分',
    load_credit_rate          float        default 0.0 comment '装货诚信度评分',
    monitor_remuneration_rate float        default 0.0 comment '监装业务人员食宿',
    remark                    varchar(128) default '' comment '备注',
    create_by                 varchar(64)  default '' comment '创建者',
    create_time               datetime comment '创建时间',
    update_by                 varchar(64)  default '' comment '更新者',
    update_time               datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '采购评分表';


-- ----------------------------
-- 29、商船表
-- ----------------------------
drop table if exists jiayuhua_ship;
create table jiayuhua_ship
(
    id          bigint(20) not null auto_increment comment '主键id',
    belongs     bigint(20) not null comment '所属商船公司id',
    remark      varchar(128) default '' comment '备注',
    create_by   varchar(64)  default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)  default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '商船表';

-- ----------------------------
-- 30、商船预定表
-- ----------------------------
drop table if exists jiayuhua_ship_order;
create table jiayuhua_ship_order
(
    id                 bigint(20)  not null auto_increment comment '主键id',
    transport_panel_id bigint(20)  not null comment '运输面板id',
    company_id         bigint(20)  not null comment '商船公司id',
    name               varchar(64)          default '' comment '船名',
    no                 varchar(32)          default '' comment '商船编号',
    ship_num           varchar(32) not null default '' comment '航次',
    start_port_id      bigint(20)  not null comment '启运港',
    target_port_id     bigint(20)  not null comment '目的港',
    principal          bigint(20)  not null default 0 comment '我司负责人id',
    is_proxy           varchar(16)          default '' comment '是否代订',
    remark             varchar(128)         default '' comment '备注',
    create_by          varchar(64)          default '' comment '创建者',
    create_time        datetime comment '创建时间',
    update_by          varchar(64)          default '' comment '更新者',
    update_time        datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '商船预定表';
-- ----------------------------
-- 31、集装箱表
-- ----------------------------
drop table if exists jiayuhua_ship_package;
create table jiayuhua_ship_package
(
    # 集装箱基础信息
    id                    bigint(20) not null auto_increment comment '主键id',
    package_num           varchar(32)  default '' comment '集装箱编号',
    parent_package_id     bigint(20) comment '父箱id',
    product_id            bigint(20) comment '商品id',
    product_count         varchar(16) comment '商品数量',
    weather               varchar(16)  default '' comment '天气',
    package_date          datetime comment '装箱日期',
    package_place_type    varchar(16) comment '装箱点类型',
    package_port_id       bigint(20) comment '装箱港口',
    package_storage_id    bigint(20) comment '装箱仓库',
    package_place         varchar(128) comment '装箱地点',
    package_principal     bigint(20)   default 0 comment '装箱负责人id',
    ship_order_id         bigint(20) comment '商船预定id',
    fleet_id              bigint(20) comment '车队id',
    status                varchar(16)  default '' comment '集装箱状态',
    # 集装箱过磅信息
    port_pound_num        varchar(32)  default '' comment '港磅编号',
    port_pound_date       datetime comment '港磅称重日期',
    port_pound_weight     varchar(16)  default '' comment '港磅重量',
    port_pound_principal  bigint(20)   default 0 comment '港磅负责人id',
    store_pound_num       varchar(32)  default '' comment '库磅编号',
    store_pound_date      datetime comment '库磅称重日期',
    store_pound_weight    varchar(16)  default '' comment '库磅重量',
    store_pound_principal bigint(20)   default 0 comment '库磅负责人id',
    # 集装箱质检信息
    inspection_date       datetime comment '质检日期',
    car_num               varchar(32)  default '' comment '车号',
    seal_num              varchar(32)  default '' comment '封号',
    inbound_trumpet       varchar(32)  default '' comment '进港小号',
    package_count         varchar(16)  default '0' comment '箱量',
    volume                varchar(16)  default '' comment '箱重',
    moisture              varchar(16)  default '' comment '水分%',
    weight                varchar(16)  default '' comment '容重',
    rotten                varchar(16)  default '' comment '霉变与坏死粒%',
    ext_quality           varchar(128) default '' comment '其他粮质情况',
    quality_type          varchar(16)  default '' comment '粮质分类',
    origin                varchar(64)  default '' comment '产地',
    stick                 varchar(16)  default '' comment '是否粘贴',
    foam_fill             varchar(16)  default '' comment '是否打发泡',
    medic_put             varchar(16)  default '' comment '是否投药',
    vomit                 varchar(16)  default '' comment '呕吐毒素检测',
    gibberella            varchar(16)  default '' comment '赤霉毒素检测',
    # 集装箱卸船信息
    unload_date           datetime comment '卸船日期',
    free_day              varchar(16)  default '0' comment '免堆期',
    unload_principal      bigint(20)   default 0 comment '卸船负责人id',
    # 集装箱费用信息
    sea_transport_fee     varchar(16)  default '0' comment '海运费',
    truck_transport_fee   varchar(16)  default '0' comment '汽运费',
    port_charge_fee       varchar(16)  default '0' comment '港杂费',
    order_fee             varchar(16)  default '0' comment '打单费',
    bill_fee              varchar(16)  default '0' comment '开票费',
    interest              varchar(16)  default '0' comment '利息',
    rent                  varchar(16)  default '0' comment '租金',
    out_pound_fee         varchar(16)  default '0' comment '过磅费',
    store_fee             varchar(16)  default '0' comment '仓储费',
    rail_transport_fee    varchar(16)  default '0' comment '铁路运输费',
    insurance_fee         varchar(16)  default '0' comment '保险费',
    # 表基础数据
    remark                varchar(128) default '' comment '备注',
    create_by             varchar(64)  default '' comment '创建者',
    create_time           datetime comment '创建时间',
    update_by             varchar(64)  default '' comment '更新者',
    update_time           datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '集装箱表';
-- ----------------------------
-- 32、装箱质检表
-- ----------------------------
drop table if exists jiayuhua_ship_package_inspection;
create table jiayuhua_ship_package_inspection
(
    id              bigint(20) not null auto_increment comment '主键id',
    package_id      bigint(20) comment '集装箱id',
    inspection_date datetime comment '质检日期',
    car_num         varchar(32)  default '' comment '车号',
    seal_num        varchar(32)  default '' comment '封号',
    inbound_trumpet varchar(32)  default '' comment '进港小号',
    package_count   varchar(16)  default '0' comment '箱量',
    volume          varchar(16)  default '' comment '箱重',
    moisture        varchar(16)  default '' comment '水分%',
    weight          varchar(16)  default '' comment '容重',
    rotten          varchar(16)  default '' comment '霉变与坏死粒%',
    ext_quality     varchar(128) default '' comment '其他粮质情况',
    quality_type    varchar(16)  default '' comment '粮质分类',
    origin          varchar(64)  default '' comment '产地',
    ship_company_id bigint(20) comment '海运公司id',
    fleet_id        bigint(20) comment '汽运公司id',
    stick           varchar(16)  default '' comment '是否粘贴',
    foam_fill       varchar(16)  default '' comment '是否打发泡',
    medic_put       varchar(16)  default '' comment '是否投药',
    vomit           varchar(16)  default '' comment '呕吐毒素检测',
    gibberella      varchar(16)  default '' comment '赤霉毒素检测',
    remark          varchar(128) default '' comment '备注',
    create_by       varchar(64)  default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64)  default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '装箱质检表';

-- ----------------------------
-- 33、港口过磅表
-- ----------------------------
drop table if exists jiayuhua_port_pound;
create table jiayuhua_port_pound
(
    id                 bigint(20) not null auto_increment comment '主键id',
    transport_panel_id bigint(20) not null comment '运输面板id',
    pound_num          varchar(32)         default '' comment '港磅编号',
    pound_date         datetime comment '称重日期',
    weight             varchar(16)         default '' comment '重量',
    principal          bigint(20) not null default 0 comment '我司负责人id',
    remark             varchar(128)        default '' comment '备注',
    create_by          varchar(64)         default '' comment '创建者',
    create_time        datetime comment '创建时间',
    update_by          varchar(64)         default '' comment '更新者',
    update_time        datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '港口过磅表';


-- ----------------------------
-- 34、关系-集装箱-港口过磅表
-- ----------------------------
drop table if exists jiayuhua_rel_package_port_pound;
create table jiayuhua_rel_package_port_pound
(
    package_id    bigint(20) comment '集装箱id',
    port_pound_id bigint(20) comment '港磅id',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (package_id, port_pound_id)
) engine = innodb
  auto_increment = 1000000 comment = '关系-集装箱-港口过磅表';



-- ----------------------------
-- 35、陆路运输表
-- ----------------------------
drop table if exists jiayuhua_land_transport;
create table jiayuhua_land_transport
(
    id                bigint(20) not null auto_increment comment '主键id',
    package_id        bigint(20) not null comment '集装箱id',
    order_date        datetime comment '订车日期',
    local_area        varchar(32) comment '所在区域',
    fleet_id          bigint(20) comment '车队id',
    principal         bigint(20) not null default 0 comment '我司负责人id',
    status            varchar(16)         default '' comment '状态',
    ship_order_id     bigint(20) comment '商船预定单id',
    start_type        varchar(16) comment '启运地类型',
    start_storage_id  bigint(20) comment '启运仓库id',
    start_port_id     bigint(20) comment '启运港口id',
    target_type       varchar(16) comment '目的地类型',
    target_port_id    bigint(20) comment '目的港口id',
    target_storage_id bigint(20) comment '目的仓库id',
    trailer_fee       varchar(32)         default '0' comment '拖车费用',
    remark            varchar(128)        default '' comment '备注',
    create_by         varchar(64)         default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)         default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '陆路运输表';

-- ----------------------------
-- 36、海运表
-- ----------------------------
drop table if exists jiayuhua_sea_transport;
create table jiayuhua_sea_transport
(
    id             bigint(20) not null auto_increment comment '主键id',
    package_id     bigint(20) not null comment '集装箱id',
    order_date     datetime comment '订船日期',
    local_area     varchar(32) comment '所在区域',
    company_id     bigint(20) comment '船务公司id',
    principal      bigint(20) not null default 0 comment '我司负责人id',
    status         varchar(16)         default '' comment '状态',
    ship_order_id  bigint(20) comment '商船预定单id',
    start_port_id  bigint(20) comment '启运港口id',
    target_port_id bigint(20) comment '目的港口id',
    remark         varchar(128)        default '' comment '备注',
    create_by      varchar(64)         default '' comment '创建者',
    create_time    datetime comment '创建时间',
    update_by      varchar(64)         default '' comment '更新者',
    update_time    datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '海运表';


-- ----------------------------
-- 37、卸船表
-- ----------------------------
drop table if exists jiayuhua_ship_unload;
create table jiayuhua_ship_unload
(
    id          bigint(20) not null auto_increment comment '主键id',
    package_id  bigint(20) not null comment '集装箱id',
    unload_date datetime comment '卸船日期',
    free_day    varchar(16)         default '0' comment '免堆期',
    principal   bigint(20) not null default 0 comment '我司负责人id',
    remark      varchar(128)        default '' comment '备注',
    create_by   varchar(64)         default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)         default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '卸船表';


-- ----------------------------
-- 37、集装箱异常表
-- ----------------------------
drop table if exists jiayuhua_package_exception;
create table jiayuhua_package_exception
(
    id             bigint(20) not null auto_increment comment '主键id',
    package_id     bigint(20) not null comment '集装箱id',
    exception_type varchar(16)  default '' comment '异常类型',
    des            varchar(255) default '' comment '异常说明',
    status         varchar(16)  default '' comment '状态',
    result         varchar(255) default '' comment '处理结果',
    deal_fee       varchar(16)  default '0' comment '异常处理费用',
    create_by      varchar(64)  default '' comment '创建者',
    create_time    datetime comment '创建时间',
    update_by      varchar(64)  default '' comment '更新者',
    update_time    datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '集装箱异常表';

-- ----------------------------
-- 38、关系-陆路运输-集装箱表
-- ----------------------------
drop table if exists jiayuhua_rel_land_transport_package;
create table jiayuhua_rel_land_transport_package
(
    ship_package_id   bigint(20) not null comment '集装箱id',
    land_transport_id bigint(20) not null comment '陆路运输id',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (land_transport_id, ship_package_id)
) engine = innodb
  auto_increment = 1000000 comment = '关系-陆路运输-集装箱表';


-- ----------------------------
-- 39、集装箱费用表
-- ----------------------------
drop table if exists jiayuhua_ship_package_fee;
create table jiayuhua_ship_package_fee
(
    id                  bigint(20) not null auto_increment comment '主键id',
    package_id          bigint(20) comment '集装箱id',
    sea_transport_fee   varchar(16)  default '0' comment '海运费',
    truck_transport_fee varchar(16)  default '0' comment '汽运费',
    port_charge_fee     varchar(16)  default '0' comment '港杂费',
    order_fee           varchar(16)  default '0' comment '打单费',
    bill_fee            varchar(16)  default '0' comment '开票费',
    interest            varchar(16)  default '0' comment '利息',
    rent                varchar(16)  default '0' comment '租金',
    out_pound_fee       varchar(16)  default '0' comment '过磅费',
    store_fee           varchar(16)  default '0' comment '仓储费',
    rail_transport_fee  varchar(16)  default '0' comment '铁路运输费',
    insurance_fee       varchar(16)  default '0' comment '保险费',
    remark              varchar(255) default '' comment '备注',
    create_by           varchar(64)  default '' comment '创建者',
    create_time         datetime comment '创建时间',
    update_by           varchar(64)  default '' comment '更新者',
    update_time         datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '集装箱费用表';

-- ----------------------------
-- 40、销售订单表
-- ----------------------------
drop table if exists jiayuhua_sales_order;
create table jiayuhua_sales_order
(
    id                bigint(20) not null auto_increment comment '主键id',
    order_num         varchar(32)         default '' comment '合同编号',
    order_date        datetime comment '订货日期',
    customer_id       bigint(20)          default 1000000 comment '销售客户',
    product_id        bigint(20)          default 1000000 comment '商品id',
    package_count     varchar(16)         default '0' comment '箱数',
    order_count       varchar(16)         default '0' comment '合同数量',
    order_unit_price  varchar(16)         default '0' comment '合同单价',
    delivery_date     datetime comment '交货日期',
    delivery_port_id  bigint(20)          default 0 comment '交货港口',
    delivery_address  varchar(255)        default '' comment '交货地址',
    pick_type         varchar(16)         default '' comment '提货方式',
    settle_type       varchar(16)         default '' comment '结算方式',
    pre_fund_interest varchar(16)         default '' comment '预提资金利息',
    pre_quality_ris   varchar(16)         default '' comment '预提资粮风险金',
    cover_port_price  varchar(16)         default '0' comment '折算码头价',
    invoice           varchar(16)         default '' comment '开票',
    principal         bigint(20) not null default 0 comment '我司负责人id',
    status            varchar(16)         default '' comment '状态',
    remark            varchar(255)        default '' comment '备注',
    create_by         varchar(64)         default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)         default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '销售订单表';

-- ----------------------------
-- 41、销售订单详情表
-- ----------------------------
drop table if exists jiayuhua_sales_order_detail;
create table jiayuhua_sales_order_detail
(
    id                 bigint(20) not null auto_increment comment '主键id',
    sales_order_id     bigint(20)   default 0 comment '销售订单id',
    ship_package_id    bigint(20)   default 0 comment '集装箱id',
    pick_date          datetime comment '提货日期',
    sales_count        varchar(16)  default '0' comment '销售数量',
    sales_unit_price   varchar(16)  default '0' comment '销售单价',
    transport_fee      varchar(16)  default '0' comment '运输费',
    port_charge_fee    varchar(16)  default '0' comment '港杂费',
    storage_fee        varchar(16)  default '0' comment '堆存费',
    package_over_fee   varchar(16)  default '0' comment '滞箱费',
    package_wash_fee   varchar(16)  default '0' comment '洗箱费',
    package_fix_fee    varchar(16)  default '0' comment '修箱费',
    out_pound_fee      varchar(16)  default '0' comment '过磅费',
    tax_fee            varchar(16)  default '0' comment '税费',
    bill_fee           varchar(16)  default '0' comment '办单费',
    return_fee         varchar(16)  default '0' comment '还柜费',
    thc_fee            varchar(16)  default '0' comment 'thc费用',
    info_service_fee   varchar(16)  default '0' comment '电子信息服务费',
    unbox_fee          varchar(16)  default '0' comment '拆箱费',
    long_transport_fee varchar(16)  default '0' comment '长途运输费',
    ext_fee            varchar(16)  default '0' comment '额外费用',
    remark             varchar(255) default '' comment '备注',
    create_by          varchar(64)  default '' comment '创建者',
    create_time        datetime comment '创建时间',
    update_by          varchar(64)  default '' comment '更新者',
    update_time        datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '销售订单详情表';



-- ----------------------------
-- 42、销售评分表
-- ----------------------------
drop table if exists jiayuhua_sales_rate;
create table jiayuhua_sales_rate
(
    id               bigint(20) not null auto_increment comment '主键id',
    sales_id         bigint(20) not null comment '销售订单id',
    customer_id      bigint(20) comment '销售客户id',
    rate_date        datetime     default current_timestamp() comment '评分日期',
    evaluate         varchar(255) default '' comment '评价',
    evaluate_user_id bigint(20)   default 0 comment '评价人id',
    quality_rate     float        default 0.0 comment '质量评分',
    pick_speed_rate  float        default 0.0 comment '接货速度评分',
    fund_speed_rate  float        default 0.0 comment '资金速度评分',
    contract_rate    float        default 0.0 comment '沟通情况评分',
    execute_rate     float        default 0.0 comment '合同执行率评分',
    remark           varchar(128) default '' comment '备注',
    create_by        varchar(64)  default '' comment '创建者',
    create_time      datetime comment '创建时间',
    update_by        varchar(64)  default '' comment '更新者',
    update_time      datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '销售评分表';



-- ----------------------------
-- 41、我司收款账户表
-- ----------------------------
drop table if exists jiayuhua_company_receive_account;
create table jiayuhua_company_receive_account
(
    id          bigint(20) not null auto_increment comment '主键id',
    name        varchar(32)  default '' comment '名称',
    total_name  varchar(128) default '' comment '全称',
    account     varchar(64)  default '' comment '账户',
    open_bank   varchar(255) default '' comment '开户行',
    remark      varchar(128) default '' comment '备注',
    create_by   varchar(64)  default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)  default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '我司收款账户表';

-- ----------------------------
-- 41、账户明细表
-- ----------------------------
drop table if exists jiayuhua_receive_account_detail;
create table jiayuhua_receive_account_detail
(
    id            bigint(20) not null auto_increment comment '主键id',
    account_id    bigint(20) not null comment '账户id',
    receive_title varchar(64)  default '' comment '明细说明',
    receive       varchar(32)  default '0' comment '收款金额',
    payment       varchar(32)  default '0' comment '付款金额',
    remark        varchar(128) default '' comment '备注',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '账户明细表';
-- ----------------------------
-- 42、入库费用表
-- ----------------------------
drop table if exists jiayuhua_store_storage_fee;
create table jiayuhua_store_storage_fee
(
    id               bigint(20) not null auto_increment comment '主键id',
    store_storage_id bigint(20) not null comment '入库单id',
    fee_date         datetime comment '费用日期',
    remark           varchar(128) default '' comment '备注',
    create_by        varchar(64)  default '' comment '创建者',
    create_time      datetime comment '创建时间',
    update_by        varchar(64)  default '' comment '更新者',
    update_time      datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '入库费用表';
-- ----------------------------
-- 43、付款单表
-- ----------------------------
drop table if exists jiayuhua_payment_bill;
create table jiayuhua_payment_bill
(
    id                bigint(20) not null auto_increment comment '主键id',
    payment_date      datetime comment '日期',
    purchase_order_id bigint(20) comment '采购单id',
    ship_order_id     bigint(20) comment '商船订单id',
    account_id        bigint(20) comment '我司账户id',
    settle_year       varchar(8)   default '' comment '结算年',
    settle_month      varchar(4)   default '' comment '结算月',
    payment_value     varchar(32)  default '0' comment '付款金额',
    bill_status       varchar(16)  default '' comment '发票状态',
    bill_date         datetime comment '发票日期',
    fee_date          datetime comment '费用日期',
    remark            varchar(128) default '' comment '备注',
    create_by         varchar(64)  default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)  default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '付款单表';
-- ----------------------------
-- 44、收款单表
-- ----------------------------
drop table if exists jiayuhua_receive_bill;
create table jiayuhua_receive_bill
(
    id             bigint(20) not null auto_increment comment '主键id',
    payment_date   datetime comment '日期',
    sales_order_id bigint(20) comment '销售订单id',
    account_id     bigint(20) comment '我司账户id',
    payment_value  varchar(32)  default '0' comment '付款金额',
    bill_status    varchar(16)  default '' comment '发票状态',
    bill_date      datetime comment '发票日期',
    fee_date       datetime comment '费用日期',
    remark         varchar(128) default '' comment '备注',
    create_by      varchar(64)  default '' comment '创建者',
    create_time    datetime comment '创建时间',
    update_by      varchar(64)  default '' comment '更新者',
    update_time    datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '收款单表';
-- ----------------------------
-- 45、管理费用表
-- ----------------------------
drop table if exists jiayuhua_manage_fee;
create table jiayuhua_manage_fee
(
    id            bigint(20) not null auto_increment comment '主键id',
    fee_date      datetime comment '费用日期',
    name          varchar(32)  default '' comment '姓名',
    type          varchar(16)  default '' comment '类型',
    payment_value varchar(16)  default '0' comment '应付金额',
    real_payment  varchar(16)  default '0' comment '实付金额',
    remark        varchar(255) default '' comment '摘要',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '管理费用表';
-- ----------------------------
-- 46、财务费用表
-- ----------------------------
drop table if exists jiayuhua_finance_fee;
create table jiayuhua_finance_fee
(
    id            bigint(20) not null auto_increment comment '主键id',
    fee_date      datetime comment '费用日期',
    account_id    bigint(20) comment '我司账户id',
    type          varchar(16)  default '' comment '类型',
    payment_value varchar(16)  default '0' comment '应付金额',
    real_payment  varchar(16)  default '0' comment '实付金额',
    remark        varchar(255) default '' comment '摘要',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '财务费用表';










