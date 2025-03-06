drop table if exists jyh_tax_fee;
create table jyh_tax_fee
(
    id                bigint(20) not null auto_increment comment '编号',
    bill_code         varchar(64) comment '单据编号',
    business_date     datetime comment '业务日期',
    type              varchar(64) comment '费用类型',
    business_name     varchar(64) comment '费用项目',
    deal_company_id   bigint(20) comment '结算单位编号',
    deal_company_name varchar(64) comment '结算单位名称',
    bill_status       varchar(64) comment '单据状态',
    pay_date          datetime comment '付款日期',
    pay_method        varchar(64) comment '付款方式',
    amount            double comment '费用金额',
    remark            varchar(255) comment '备注',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime    default current_timestamp comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '税费表';

drop table if exists jyh_finance_fee;
create table jyh_finance_fee
(
    id                bigint(20) not null auto_increment comment '编号',
    bill_code         varchar(64) comment '单据编号',
    business_date     datetime comment '业务日期',
    type              varchar(64) comment '费用类型',
    business_name     varchar(64) comment '费用项目',
    deal_company_id   bigint(20) comment '结算单位编号',
    deal_company_name varchar(64) comment '结算单位名称',
    bill_status       varchar(64) comment '单据状态',
    pay_date          datetime comment '付款日期',
    pay_method        varchar(64) comment '付款方式',
    amount            double comment '费用金额',
    remark            varchar(255) comment '备注',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime    default current_timestamp comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '财务费用表';

drop table if exists jyh_manage_fee;
create table jyh_manage_fee
(
    id                bigint(20) not null auto_increment comment '编号',
    bill_code         varchar(64) comment '单据编码',
    business_date     datetime comment '业务日期',
    type              varchar(64) comment '费用类型',
    business_name     varchar(64) comment '费用项目',
    deal_company_id   bigint(20) comment '结算单位编号',
    deal_company_name varchar(64) comment '结算单位名称',
    bill_status       varchar(64) comment '单据状态',
    pay_date          datetime comment '付款日期',
    pay_method        varchar(64) comment '付款方式',
    amount            double comment '费用金额',
    remark            varchar(255) comment '备注',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime    default current_timestamp comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '管理费用表';

drop table if exists jyh_bank_account;
create table jyh_bank_account
(
    id           bigint(20) not null auto_increment comment '编号',
    code         varchar(64) comment '账户编码',
    name         varchar(64) comment '账户名称',
    open_bank    varchar(64) comment '开户银行',
    bank_account varchar(64) comment '银行账号',
    bank_code    varchar(64) comment '行号',
    type         varchar(64) comment '类型',
    remark       varchar(255) comment '备注',
    create_by    varchar(64) default '' comment '创建者',
    create_time  datetime    default current_timestamp comment '创建时间',
    update_by    varchar(64) default '' comment '更新者',
    update_time  datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '账户信息表';

drop table if exists jyh_container_status;
create table jyh_container_status
(
    container_code varchar(64) unique not null comment '集装箱号',
    status         varchar(64) default '可用' comment '状态',
    create_by      varchar(64) default '' comment '创建者',
    create_time    datetime    default current_timestamp comment '创建时间',
    update_by      varchar(64) default '' comment '更新者',
    update_time    datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (container_code)
) engine = innodb
  auto_increment = 200 comment = '集装箱状态表';

drop table if exists jyh_storehouse_record;
create table jyh_storehouse_record
(
    id                  bigint(20)  not null auto_increment comment '编号',
    storehouse_id       bigint(20)  not null comment '仓库编号',
    storehouse_name     varchar(64) not null comment '仓库名称',
    product_id          bigint(20)  not null comment '商品编号',
    product_name        varchar(64) not null comment '商品名称',
    container_code      varchar(64) not null comment '集装箱号',
    purchase_order_id   bigint(20) comment '采购订单编号',
    purchase_order_code varchar(64) comment '采购订单号',
    sales_order_id      bigint(20) comment '销售订单编号',
    sales_order_code    varchar(64) comment '销售订单号',
    supplier_id         bigint(20) comment '供应商编号',
    supplier_name       varchar(64) comment '供应商名称',
    customer_id         bigint(20) comment '客户编号',
    customer_name       varchar(64) comment '客户名称',
    count               double      default 0.0 comment '出入库数量,入库为正数，出库为负数',
    unit                varchar(64) default '吨' comment '单位',
    remark              varchar(255) comment '备注',
    del_flag            char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '出入库明细表';

drop table if exists jyh_product;
create table jyh_product
(
    id              bigint(20)  not null auto_increment comment '商品编号',
    code            varchar(64) not null comment '商品编码',
    name            varchar(64) not null comment '商品名称',
    production_date varchar(64) comment '年份',
    remark          varchar(255) comment '备注',
    del_flag        char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by       varchar(64) default '' comment '创建者',
    create_time     datetime    default current_timestamp comment '创建时间',
    update_by       varchar(64) default '' comment '更新者',
    update_time     datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '商品表';

drop table if exists jyh_storehouse;
create table jyh_storehouse
(
    id                    bigint(20)  not null auto_increment comment '仓库编号',
    code                  varchar(64) not null comment '仓库编码',
    name                  varchar(64) not null comment '仓库名称',
    business_charger      varchar(64) comment '业务联系人',
    business_phone        varchar(64) comment '业务联系电话',
    entrust_expire_time   datetime comment '委托到期时间',
    unit_charger_id       bigint(20) comment '单位负责人编号',
    unit_charger_name     varchar(64) comment '单位负责人姓名',
    appendix              text comment '附件',
    receive_name          varchar(64) comment '收款账户名称',
    receive_account       varchar(64) comment '收款账户',
    open_bank             varchar(64) comment '开户银行',
    ledge_person          varchar(64) comment '法人',
    tax_id                varchar(64) comment '税号,统一社会信用代码（或身份证号）',
    register_address      varchar(64) comment '注册地址',
    register_capital      varchar(64) comment '注册资金',
    paid_register_capital varchar(64) comment '实缴资金',
    license_expire_time   datetime comment '营业执照过期时间',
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
  auto_increment = 200 comment = '仓库表';

drop table if exists jyh_storehouse_contract;
create table jyh_storehouse_contract
(
    id              bigint(20) not null auto_increment comment '编号',
    storehouse_id   bigint(20) not null comment '仓库编号',
    storehouse_name varchar(64) comment '仓库名称',
    code            varchar(64) comment '协议编码',
    start_time      datetime comment '协议有效期开始时间',
    end_time        datetime comment '协议有效期结束时间',
    available       varchar(64) comment '协议是否过期',
    contract_type   varchar(64) comment '合作形式',
    capacity        varchar(64) comment '容量',
    appendix        text comment '附件',
    location        varchar(128) comment '位置',
    is_arrive_port  varchar(64) comment '是否包到港',
    fee_info        varchar(512) comment '收费标准',
    remark          varchar(255) comment '备注',
    del_flag        char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by       varchar(64) default '' comment '创建者',
    create_time     datetime    default current_timestamp comment '创建时间',
    update_by       varchar(64) default '' comment '更新者',
    update_time     datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '仓库协议表';

drop table if exists jyh_south_logistics;
create table jyh_south_logistics
(
    id                    bigint(20)  not null auto_increment comment '南方物流公司编号',
    code                  varchar(64) not null comment '南方物流公司编码',
    name                  varchar(64) not null comment '南方物流公司名称',
    business_charger      varchar(64) comment '业务联系人',
    business_phone        varchar(64) comment '业务联系电话',
    entrust_expire_time   datetime comment '委托到期时间',
    unit_charger_id       bigint(20) comment '单位负责人编号',
    unit_charger_name     varchar(64) comment '单位负责人姓名',
    appendix              text comment '附件',
    receive_name          varchar(64) comment '收款账户名称',
    receive_account       varchar(64) comment '收款账户',
    open_bank             varchar(64) comment '开户银行',
    ledge_person          varchar(64) comment '法人',
    tax_id                varchar(64) comment '税号,统一社会信用代码（或身份证号）',
    register_address      varchar(64) comment '注册地址',
    register_capital      varchar(64) comment '注册资金',
    paid_register_capital varchar(64) comment '实缴资金',
    license_expire_time   datetime comment '营业执照过期时间',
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
  auto_increment = 200 comment = '南方物流公司表';

drop table if exists jyh_port;
create table jyh_port
(
    id                    bigint(20)  not null auto_increment comment '港口编号',
    code                  varchar(64) not null comment '港口编码',
    name                  varchar(64) not null comment '港口名称',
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
  auto_increment = 200 comment = '港口表';

drop table if exists jyh_customer;
create table jyh_customer
(
    id                    bigint(20)  not null auto_increment comment '销售客户编号',
    code                  varchar(64) not null comment '销售客户编码',
    name                  varchar(64) not null comment '销售客户名称',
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
  auto_increment = 200 comment = '销售客户表';

drop table if exists jyh_finance;
create table jyh_finance
(
    id                    bigint(20)  not null auto_increment comment '融资公司编号',
    code                  varchar(64) not null comment '融资公司编码',
    name                  varchar(64) not null comment '融资公司名称',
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
  auto_increment = 200 comment = '融资公司表';

drop table if exists jyh_finance_contract;
create table jyh_finance_contract
(
    id           bigint(20) not null auto_increment comment '编号',
    finance_id   bigint(20) not null comment '融资公司编号',
    finance_name varchar(64) comment '融资公司名称',
    code         varchar(64) comment '协议编码',
    start_time   datetime comment '协议有效期开始时间',
    end_time     datetime comment '协议有效期结束时间',
    fee_info     varchar(512) comment '收费标准',
    plan_count   varchar(64) comment '单位计划量',
    remark       varchar(255) comment '备注',
    del_flag     char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by    varchar(64) default '' comment '创建者',
    create_time  datetime    default current_timestamp comment '创建时间',
    update_by    varchar(64) default '' comment '更新者',
    update_time  datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '融资协议表';

drop table if exists jyh_common_partner;
create table jyh_common_partner
(
    id                    bigint(20)  not null auto_increment comment '其他合作商编号',
    code                  varchar(64) not null comment '其他合作商编码',
    name                  varchar(64) not null comment '其他合作商名称',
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
  auto_increment = 200 comment = '其他合作商表';

drop table if exists jyh_common_partner_contract;
create table jyh_common_partner_contract
(
    id             bigint(20) not null auto_increment comment '编号',
    partner_id     bigint(20) comment '合作商编号',
    partner_name   varchar(64) comment '合作商名称',
    code           varchar(64) comment '协议编码',
    available_time datetime comment '协议有效期',
    business_type  varchar(64) comment '业务项目',
    fee_info       varchar(512) comment '收费标准',
    port_id        bigint(20) comment '港口编号',
    port_name      varchar(64) comment '港口名称',
    remark         varchar(255) comment '备注',
    del_flag       char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by      varchar(64) default '' comment '创建者',
    create_time    datetime    default current_timestamp comment '创建时间',
    update_by      varchar(64) default '' comment '更新者',
    update_time    datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '其他合作商协议表';

drop table if exists jyh_north_logistics;
create table jyh_north_logistics
(
    id                    bigint(20)  not null auto_increment comment '北方物流公司编号',
    code                  varchar(64) not null comment '北方物流公司编码',
    name                  varchar(64) not null comment '北方物流公司名称',
    business_charger      varchar(64) comment '业务联系人',
    business_phone        varchar(64) comment '业务联系电话',
    entrust_expire_time   datetime comment '委托到期时间',
    unit_charger_id       bigint(20) comment '单位负责人编号',
    unit_charger_name     varchar(64) comment '单位负责人姓名',
    appendix              text comment '附件',
    receive_name          varchar(64) comment '收款账户名称',
    receive_account       varchar(64) comment '收款账户',
    open_bank             varchar(64) comment '开户银行',
    ledge_person          varchar(64) comment '法人',
    tax_id                varchar(64) comment '税号,统一社会信用代码（或身份证号）',
    register_address      varchar(64) comment '注册地址',
    register_capital      varchar(64) comment '注册资金',
    paid_register_capital varchar(64) comment '实缴资金',
    license_expire_time   datetime comment '营业执照过期时间',
    bill_type             varchar(64) comment '开票类型',
    bill_tax_rate         double comment '开票税点',
    bill_rec_tax_rate     double comment '开票收取税点',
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
  auto_increment = 200 comment = '北方物流公司表';

drop table if exists jyh_ship_company;
create table jyh_ship_company
(
    id                    bigint(20)  not null auto_increment comment '海运公司编号',
    code                  varchar(64) not null comment '海运公司编码',
    name                  varchar(64) not null comment '海运公司名称',
    business_charger      varchar(64) comment '业务联系人',
    business_phone        varchar(64) comment '业务联系电话',
    entrust_expire_time   datetime comment '委托到期时间',
    unit_charger_id       bigint(20) comment '单位负责人编号',
    unit_charger_name     varchar(64) comment '单位负责人姓名',
    appendix              text comment '附件',
    receive_name          varchar(64) comment '收款账户名称',
    receive_account       varchar(64) comment '收款账户',
    open_bank             varchar(64) comment '开户银行',
    ledge_person          varchar(64) comment '法人',
    tax_id                varchar(64) comment '税号,统一社会信用代码（或身份证号）',
    register_address      varchar(64) comment '注册地址',
    register_capital      varchar(64) comment '注册资金',
    paid_register_capital varchar(64) comment '实缴资金',
    license_expire_time   datetime comment '营业执照过期时间',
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

drop table if exists jyh_ship_company_fee;
create table jyh_ship_company_fee
(
    id                bigint(20) not null auto_increment comment '费用编号',
    ship_company_id   bigint(20) comment '海运公司编号',
    ship_company_name varchar(64) comment '海运公司名称',
    port_id           bigint(20) comment '港口编号',
    port_name         varchar(64) comment '港口名称',
    charge_fee        varchar(64) comment '港杂费',
    bill_fee          varchar(64) comment '打单费',
    extra_1_fee       varchar(64) comment '附加费1',
    extra_2_fee       varchar(64) comment '附加费2',
    extra_3_fee       varchar(64) comment '附加费3',
    extra_4_fee       varchar(64) comment '附加费4',
    remark            varchar(255) comment '备注',
    del_flag          char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime    default current_timestamp comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime    default current_timestamp on update current_timestamp comment '更新时间',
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
    entrust_expire_time   datetime comment '委托到期时间',
    unit_charger_id       bigint(20) comment '单位负责人编号',
    unit_charger_name     varchar(64) comment '单位负责人姓名',
    appendix              text comment '附件',
    receive_name          varchar(64) comment '收款账户名称',
    receive_account       varchar(64) comment '收款账户',
    open_bank             varchar(64) comment '开户银行',
    ledge_person          varchar(64) comment '法人',
    tax_id                varchar(64) comment '税号,统一社会信用代码（或身份证号）',
    register_address      varchar(64) comment '注册地址',
    register_capital      varchar(64) comment '注册资金',
    paid_register_capital varchar(64) comment '实缴资金',
    license_expire_time   datetime comment '营业执照过期时间',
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