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
-- 17、采购评分表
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











