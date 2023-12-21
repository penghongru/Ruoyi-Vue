#----------------------------------- 公司表 -----------------------------------------------------------------------------
drop table if exists jiayuhua_company;
create table jiayuhua_company
(
    id                     bigint(20) not null auto_increment comment '主键id',
    type                   varchar(16)  default '' comment '类型',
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
    principal              bigint(20) comment '我司负责人id',
    belong                 varchar(32)  default '' comment '归属',
    start_port_id          bigint(20) comment '起始港口id',
    license_expiry         datetime comment '执照到期时间',
    entrust_expiry         datetime comment '委托到期时间',
    property_right         varchar(32)  default '' comment '物权',
    delivery_port_id       bigint(20) comment '送货片区港口id',
    credit_line            varchar(16)  default '' comment '授信额度',
    sale_area_id           bigint(20) comment '所属销售片区',
    receive_address        varchar(255) default '' comment '客户收货地址',
    port_gate_price        varchar(16) comment '港口到门运价',
    bill_date              varchar(16) comment '账期',
    create_by              varchar(64)  default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)  default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '公司表';
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 附件表 -----------------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 公司附件关联表 -----------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 商品表 -----------------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 销售区域表 --------------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 拜访记录表 --------------------------------------------------------------------------
drop table if exists jiayuhua_company_visit_record;
create table jiayuhua_company_visit_record
(
    id           bigint(20) not null auto_increment comment '主键id',
    type         varchar(16) comment '客户类型',
    company_id   bigint(20) comment '客户id',
    content      varchar(128) default '' comment '拜访内容',
    status       varchar(32)  default '' comment '状态',
    principal    bigint(20) comment '我司负责人id',
    visit_expiry timestamp comment '拜访时间',
    create_by    varchar(64)  default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64)  default '' comment '更新者',
    update_time  datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '拜访记录表';
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 仓储协议表 --------------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 融资协议表 --------------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 融资协议拓展费用表 --------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 采购单融资协议关系表 ------------------------------------------------------------------
drop table if exists jiayuhua_rel_purchase_finance;
create table jiayuhua_rel_purchase_finance
(
    purchase_order_id    bigint(20) comment '采购单id',
    count                varchar(16) default '0' comment '融资采购商品数量',
    finance_agreement_id bigint(20) comment '融资协议id',
    primary key (purchase_order_id, finance_agreement_id)
) engine = innodb
  auto_increment = 1000000 comment = '采购单融资协议关系表';
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 采购单表 ----------------------------------------------------------------------------
drop table if exists jiayuhua_purchase_order;
create table jiayuhua_purchase_order
(
    id                  bigint(20) not null auto_increment comment '主键id',
    order_num           varchar(32) comment '合同号',
    supplier_id         bigint(20) comment '供应商id',
    principal           bigint(20) comment '我司负责人id',
    type                varchar(16)  default '' comment '类型',
    product_id          bigint(20) comment '商品id',
    unit_price          varchar(32)  default '0' comment '单价',
    count               varchar(32)  default '0' comment '数量',
    settle_pound        varchar(16)  default '0' comment '结算磅',
    box_count           varchar(16)  default '0' comment '箱数',
    delivery            varchar(8)   default '' comment '包到港',
    invoicing           varchar(8)   default '' comment '开票',
    delivery_start_date datetime comment '开始交货时间',
    delivery_end_date   datetime comment '截止交货时间',
    payment_date        datetime comment '付款时间',
    belongs             varchar(16)  default '' comment '归属',
    remark              varchar(128) default '' comment '备注',
    create_by           varchar(64)  default '' comment '创建者',
    create_time         datetime comment '创建时间',
    update_by           varchar(64)  default '' comment '更新者',
    update_time         datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '采购单表';
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 采购评分表 --------------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 入库表 -----------------------------------------------------------------------------
drop table if exists jiayuhua_store_storage;
create table jiayuhua_store_storage
(
    id                     bigint(20) not null auto_increment comment '主键id',
    purchase_order_id      bigint(20) comment '采购单id',
    sales_order_id         bigint(20) comment '销售单id',
    num                    varchar(32)  default '' comment '入库单号',
    storage_date           datetime comment '入库日期',
    store_unit_id          bigint(20) comment '仓库id',
    fleet_id               bigint(20) comment '车队id',
    principal              bigint(20) comment '我司负责人id',
    product_id             bigint(20) comment '商品id',
    product_count          varchar(32)  default '0' comment '商品数量',
    purchase_unit_price    varchar(32)  default '0' comment '商品采购单价',
    purchase_invoice_price varchar(32)  default '0' comment '商品开票单价',
    invoice_info           varchar(128) default '' comment '开票信息',
    drop_deduction         varchar(32)  default '0' comment '超掉量扣款',
    inspection_date        datetime comment '检测日期',
    vomit                  varchar(32)  default '' comment '呕吐毒素检测',
    gibberella             varchar(32)  default '' comment '赤霉毒素检测',
    gibberella_principal   bigint(20) comment '赤霉毒素负责人id',
    pound_fee_type         varchar(16)  default '' comment '过磅费用类型',
    pound_fee              varchar(16)  default '0' comment '过磅费用',
    sieve_fee_type         varchar(16)  default '' comment '过筛费用类型',
    sieve_fee              varchar(16)  default '0' comment '过筛费用',
    belongs                varchar(16)  default '' comment '归属',
    remark                 varchar(255) default '' comment '备注',
    create_by              varchar(64)  default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)  default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '入库表';
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 出库表 -----------------------------------------------------------------------------
drop table if exists jiayuhua_store_outbound;
create table jiayuhua_store_outbound
(
    id                   bigint(20) not null auto_increment comment '主键id',
    purchase_order_id    bigint(20) comment '采购单id',
    sales_order_id       bigint(20) comment '销售单id',
    store_unit_id        bigint(20) comment '仓库id',
    num                  varchar(32)  default '' comment '出库单号',
    outbound_date        datetime comment '出库日期',
    outbound_type        varchar(16)  default '' comment '出库形式',
    product_id           bigint(20) comment '商品id',
    product_count        varchar(32)  default '0' comment '商品数量',
    package_count        varchar(32)  default '0' comment '集装箱数量',
    drop_count           varchar(16)  default '0' comment '计提掉量',
    land_transport_fee   varchar(16)  default '0' comment '仓库包到港陆运费',
    sieve_fee_type       varchar(16)  default '' comment '过筛费用类型',
    sieve_fee            varchar(16)  default '0' comment '过筛费用',
    principal            bigint(20) comment '我司负责人id',
    inspection_date      datetime comment '检测日期',
    vomit                varchar(32)  default '' comment '呕吐毒素检测',
    gibberella           varchar(32)  default '' comment '赤霉毒素检测',
    gibberella_principal bigint(20)   default 0 comment '赤霉毒素负责人id',
    belongs              varchar(16)  default '' comment '归属',
    remark               varchar(255) default '' comment '备注',
    create_by            varchar(64)  default '' comment '创建者',
    create_time          datetime comment '创建时间',
    update_by            varchar(64)  default '' comment '更新者',
    update_time          datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '出库表';
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 出入库关系表 ------------------------------------------------------------------------
drop table if exists jiayuhua_rel_outbound_storage;
create table jiayuhua_rel_outbound_storage
(
    storage_id  bigint(20) comment '入库单id',
    outbound_id bigint(20) comment '出库单id',
    count       varchar(16) default '0' comment '出库商品数量',
    primary key (storage_id, outbound_id)
) engine = innodb
  auto_increment = 1000000 comment = '出入关系库表';
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 集装箱表 ---------------------------------------------------------------------------
drop table if exists jiayuhua_container;
create table jiayuhua_container
(
    id                              bigint(20) not null auto_increment comment '主键id',
    parent_id                       bigint(20) comment '父箱id',
    num                             varchar(32)  default '' comment '集装箱编号',
    weather                         varchar(16) comment '天气',
    status                          varchar(16) comment '集装箱状态',
    sea_transport_id                bigint(20) comment '海运id',
    product_id                      bigint(20) comment '商品id',
    product_count                   varchar(16) comment '商品数量',
    product_invoice_price           varchar(16) comment '商品开票价',
    # 出库信息
    outbound_id                     bigint(20) comment '出库单id',
    # 装箱信息
    package_date                    datetime comment '装箱日期',
    package_address                 varchar(128) comment '装箱地址',
    package_principal               bigint(20) comment '装箱负责人id',
    package_remark                  varchar(128) comment '装箱备注',
    # 质检信息
    inspect_date                    datetime comment '质检日期',
    inspect_seal_num                varchar(32) comment '质检封号',
    inspect_package_capacity        varchar(16) comment '集装箱容量',
    inspect_package_weight          varchar(16) comment '集装箱重量',
    inspect_inbound_trumpet         varchar(32) comment '进港小号',
    inspect_moisture_content        varchar(16) comment '水分含量',
    inspect_damage_ratio            varchar(16) comment '霉变与坏死率%',
    inspect_ext_quality_status      varchar(16) comment '其他粮质情况',
    inspect_quality_type            varchar(16) comment '粮质分类',
    inspect_origin                  varchar(128) comment '产地',
    inspect_stick                   varchar(8) comment '是否粘贴',
    inspect_foam                    varchar(8) comment '是否打发泡',
    inspect_medic                   varchar(8) comment '是否投药',
    inspect_vomitoxin               varchar(16) comment '呕吐毒素',
    inspect_gibberellins            varchar(16) comment '赤霉毒素',
    inspect_principal               bigint(20) comment '质检负责人id',
    inspect_remark                  varchar(128) comment '质检备注',
    # 启运港陆运
    start_store_id                  bigint(20) comment '启运仓库id',
    start_land_transport_id         bigint(20) comment '启运仓陆运id',
    # 启运港磅信息
    start_port_pound_date           datetime comment '启运磅重日期',
    start_port_pound_num            varchar(32) comment '启运磅单编号',
    start_port_pound_weight         varchar(16) comment '启运磅重',
    start_port_pound_principal      bigint(20) comment '启运港磅负责人id',
    start_port_pound_remark         varchar(128) comment '启运港磅备注',
    # 启运港费用
    start_port_id                   bigint(20) comment '启运港口id',
    start_port_charge_fee           varchar(16) comment '启运港港杂费',
    start_port_charge_fee_type      varchar(16) comment '启运港港杂费类型',
    start_port_charge_fee_belongs   varchar(16) comment '启运港港杂费归属',
    start_port_bill_fee             varchar(16) comment '启运港打单费',
    start_port_bill_fee_type        varchar(16) comment '启运港打单费类型',
    start_port_bill_fee_belongs     varchar(16) comment '启运港打单费归属',
    start_port_order_fee            varchar(16) comment '启运港办单费',
    start_port_order_fee_type       varchar(16) comment '启运港办单费类型',
    start_port_order_fee_belongs    varchar(16) comment '启运港办单费归属',
    start_port_invoice_fee          varchar(16) comment '启运港开票费',
    start_port_invoice_fee_type     varchar(16) comment '启运港开票费类型',
    start_port_invoice_fee_belongs  varchar(16) comment '启运港开票费归属',
    start_port_pound_fee            varchar(16) comment '启运港过磅费',
    start_port_pound_fee_type       varchar(16) comment '启运港过磅费类型',
    start_port_pound_fee_belongs    varchar(16) comment '启运港过磅费归属',
    start_port_delay_fee            varchar(16) comment '启运港滞箱费',
    start_port_delay_fee_type       varchar(16) comment '启运港滞箱费类型',
    start_port_delay_fee_belongs    varchar(16) comment '启运港滞箱费归属',
    start_port_wash_fee             varchar(16) comment '启运港洗箱费',
    start_port_wash_fee_type        varchar(16) comment '启运港洗箱费类型',
    start_port_wash_fee_belongs     varchar(16) comment '启运港洗箱费归属',
    start_port_fix_fee              varchar(16) comment '启运港修箱费',
    start_port_fix_fee_type         varchar(16) comment '启运港修箱费类型',
    start_port_fix_fee_belongs      varchar(16) comment '启运港修箱费归属',
    start_port_ext_fee              varchar(16) comment '启运港其他费',
    start_port_ext_fee_type         varchar(16) comment '启运港其他费类型',
    start_port_ext_fee_belongs      varchar(16) comment '启运港其他费归属',
    #目的港费用
    target_port_id                  bigint(20) comment '目的港口id',
    target_port_charge_fee          varchar(16) comment '目的港港杂费',
    target_port_charge_fee_type     varchar(16) comment '目的港港杂费类型',
    target_port_charge_fee_belongs  varchar(16) comment '目的港港杂费归属',
    target_port_bill_fee            varchar(16) comment '目的港打单费',
    target_port_bill_fee_type       varchar(16) comment '目的港打单费类型',
    target_port_bill_fee_belongs    varchar(16) comment '目的港打单费归属',
    target_port_order_fee           varchar(16) comment '目的港办单费',
    target_port_order_fee_type      varchar(16) comment '目的港办单费类型',
    target_port_order_fee_belongs   varchar(16) comment '目的港办单费归属',
    target_port_invoice_fee         varchar(16) comment '目的港开票费',
    target_port_invoice_fee_type    varchar(16) comment '目的港开票费类型',
    target_port_invoice_fee_belongs varchar(16) comment '目的港开票费归属',
    target_port_pound_fee           varchar(16) comment '目的港过磅费',
    target_port_pound_fee_type      varchar(16) comment '目的港过磅费类型',
    target_port_pound_fee_belongs   varchar(16) comment '目的港过磅费归属',
    target_port_delay_fee           varchar(16) comment '目的港滞箱费',
    target_port_delay_fee_type      varchar(16) comment '目的港滞箱费类型',
    target_port_delay_fee_belongs   varchar(16) comment '目的港滞箱费归属',
    target_port_wash_fee            varchar(16) comment '目的港洗箱费',
    target_port_wash_fee_type       varchar(16) comment '目的港洗箱费类型',
    target_port_wash_fee_belongs    varchar(16) comment '目的港洗箱费归属',
    target_port_fix_fee             varchar(16) comment '目的港修箱费',
    target_port_fix_fee_type        varchar(16) comment '目的港修箱费类型',
    target_port_fix_fee_belongs     varchar(16) comment '目的港修箱费归属',
    target_port_return_fee          varchar(16) comment '目的港还柜费',
    target_port_return_fee_type     varchar(16) comment '目的港还柜费类型',
    target_port_return_fee_belongs  varchar(16) comment '目的港还柜费归属',
    target_port_thc_fee             varchar(16) comment '目的港thc费',
    target_port_thc_fee_type        varchar(16) comment '目的港thc费类型',
    target_port_thc_fee_belongs     varchar(16) comment '目的港thc费归属',
    target_port_info_fee            varchar(16) comment '目的港电子信息服务费',
    target_port_info_fee_type       varchar(16) comment '目的港电子信息服务费类型',
    target_port_info_fee_belongs    varchar(16) comment '目的港电子信息服务费归属',
    target_port_ext_fee             varchar(16) comment '目的港其他费',
    target_port_ext_fee_type        varchar(16) comment '目的港其他费类型',
    target_port_ext_fee_belongs     varchar(16) comment '目的港其他费归属',
    # 目的港磅信息
    target_port_pound_date          datetime comment '目的磅重日期',
    target_port_pound_num           varchar(32) comment '目的磅单编号',
    target_port_pound_weight        varchar(16) comment '目的磅重',
    target_port_pound_principal     bigint(20) comment '目的港磅负责人id',
    target_port_pound_remark        varchar(128) comment '目的港磅备注',
    # 卸船信息
    unload_date                     datetime comment '卸船日期',
    unload_free_days                varchar(8) comment '免堆期(天)',
    unload_principal                bigint(20) comment '卸船负责人id',
    #目的港陆运
    target_store_id                 bigint(20) comment '目的仓库id',
    target_land_transport_id        bigint(20) comment '目的仓陆运id',
    # 入库信息
    storage_id                      bigint(20) comment '入库单id',
    # 表基础信息
    remark                          varchar(128) default '' comment '备注',
    create_by                       varchar(64)  default '' comment '创建者',
    create_time                     datetime comment '创建时间',
    update_by                       varchar(64)  default '' comment '更新者',
    update_time                     datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '集装箱表';
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 集装箱异常表 ------------------------------------------------------------------------
drop table if exists jiayuhua_package_exception;
create table jiayuhua_package_exception
(
    id             bigint(20) not null auto_increment comment '主键id',
    package_id     bigint(20) not null comment '集装箱id',
    exception_type varchar(16)  default '' comment '异常类型',
    title          varchar(32)  default '' comment '异常标题',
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 陆运表 -----------------------------------------------------------------------------
drop table if exists jiayuhua_land_transport;
create table jiayuhua_land_transport
(
    id                              bigint(20) not null auto_increment comment '主键id',
    num                             varchar(64) comment '运单号',
    purchase_order_id               bigint(20) comment '采购单id',
    sales_order_id                  bigint(20) comment '销售订单id',
    order_date                      datetime comment '订车日期',
    fleet_id                        bigint(20) comment '车队id',
    container_id                    bigint(20) comment '集装箱id',
    principal                       bigint(20) comment '负责人id',
    start_type                      varchar(16) comment '启运点类型',
    start_port_id                   bigint(20) comment '启运港口id',
    start_store_id                  bigint(20) comment '启运仓库id',
    target_type                     varchar(16) comment '目的地类型',
    target_port_id                  bigint(20) comment '目的港口id',
    target_store_id                 bigint(20) comment '目的仓库id',
    area                            varchar(32) comment '所在区域',
    status                          varchar(16) comment '运输状态',
    freight_fee                     varchar(32) comment '运费',
    freight_fee_type                varchar(16) comment '运费类型',
    train_leather                   varchar(32) comment '火车皮费',
    package_fee                     varchar(32) comment '装货费用',
    unload_fee                      varchar(32) comment '卸货费用',
    ext_fee                         varchar(32) comment '其他费用',
    # 垫付启运港费用
    start_port_charge_fee           varchar(16) comment '启运港港杂费',
    start_port_charge_fee_type      varchar(16) comment '启运港港杂费类型',
    start_port_charge_fee_belongs   varchar(16) comment '启运港港杂费归属',
    start_port_bill_fee             varchar(16) comment '启运港打单费',
    start_port_bill_fee_type        varchar(16) comment '启运港打单费类型',
    start_port_bill_fee_belongs     varchar(16) comment '启运港打单费归属',
    start_port_order_fee            varchar(16) comment '启运港办单费',
    start_port_order_fee_type       varchar(16) comment '启运港办单费类型',
    start_port_order_fee_belongs    varchar(16) comment '启运港办单费归属',
    start_port_invoice_fee          varchar(16) comment '启运港开票费',
    start_port_invoice_fee_type     varchar(16) comment '启运港开票费类型',
    start_port_invoice_fee_belongs  varchar(16) comment '启运港开票费归属',
    start_port_pound_fee            varchar(16) comment '启运港过磅费',
    start_port_pound_fee_type       varchar(16) comment '启运港过磅费类型',
    start_port_pound_fee_belongs    varchar(16) comment '启运港过磅费归属',
    start_port_delay_fee            varchar(16) comment '启运港滞箱费',
    start_port_delay_fee_type       varchar(16) comment '启运港滞箱费类型',
    start_port_delay_fee_belongs    varchar(16) comment '启运港滞箱费归属',
    start_port_wash_fee             varchar(16) comment '启运港洗箱费',
    start_port_wash_fee_type        varchar(16) comment '启运港洗箱费类型',
    start_port_wash_fee_belongs     varchar(16) comment '启运港洗箱费归属',
    start_port_fix_fee              varchar(16) comment '启运港修箱费',
    start_port_fix_fee_type         varchar(16) comment '启运港修箱费类型',
    start_port_fix_fee_belongs      varchar(16) comment '启运港修箱费归属',
    start_port_ext_fee              varchar(16) comment '启运港其他费',
    start_port_ext_fee_type         varchar(16) comment '启运港其他费类型',
    start_port_ext_fee_belongs      varchar(16) comment '启运港其他费归属',
    # 垫付目的港费用
    target_port_charge_fee          varchar(16) comment '目的港港杂费',
    target_port_charge_fee_type     varchar(16) comment '目的港港杂费类型',
    target_port_charge_fee_belongs  varchar(16) comment '目的港港杂费归属',
    target_port_bill_fee            varchar(16) comment '目的港打单费',
    target_port_bill_fee_type       varchar(16) comment '目的港打单费类型',
    target_port_bill_fee_belongs    varchar(16) comment '目的港打单费归属',
    target_port_order_fee           varchar(16) comment '目的港办单费',
    target_port_order_fee_type      varchar(16) comment '目的港办单费类型',
    target_port_order_fee_belongs   varchar(16) comment '目的港办单费归属',
    target_port_invoice_fee         varchar(16) comment '目的港开票费',
    target_port_invoice_fee_type    varchar(16) comment '目的港开票费类型',
    target_port_invoice_fee_belongs varchar(16) comment '目的港开票费归属',
    target_port_pound_fee           varchar(16) comment '目的港过磅费',
    target_port_pound_fee_type      varchar(16) comment '目的港过磅费类型',
    target_port_pound_fee_belongs   varchar(16) comment '目的港过磅费归属',
    target_port_delay_fee           varchar(16) comment '目的港滞箱费',
    target_port_delay_fee_type      varchar(16) comment '目的港滞箱费类型',
    target_port_delay_fee_belongs   varchar(16) comment '目的港滞箱费归属',
    target_port_wash_fee            varchar(16) comment '目的港洗箱费',
    target_port_wash_fee_type       varchar(16) comment '目的港洗箱费类型',
    target_port_wash_fee_belongs    varchar(16) comment '目的港洗箱费归属',
    target_port_fix_fee             varchar(16) comment '目的港修箱费',
    target_port_fix_fee_type        varchar(16) comment '目的港修箱费类型',
    target_port_fix_fee_belongs     varchar(16) comment '目的港修箱费归属',
    target_port_return_fee          varchar(16) comment '目的港还柜费',
    target_port_return_fee_type     varchar(16) comment '目的港还柜费类型',
    target_port_return_fee_belongs  varchar(16) comment '目的港还柜费归属',
    target_port_thc_fee             varchar(16) comment '目的港thc费',
    target_port_thc_fee_type        varchar(16) comment '目的港thc费类型',
    target_port_thc_fee_belongs     varchar(16) comment '目的港thc费归属',
    target_port_info_fee            varchar(16) comment '目的港电子信息服务费',
    target_port_info_fee_type       varchar(16) comment '目的港电子信息服务费类型',
    target_port_info_fee_belongs    varchar(16) comment '目的港电子信息服务费归属',
    target_port_ext_fee             varchar(16) comment '目的港其他费',
    target_port_ext_fee_type        varchar(16) comment '目的港其他费类型',
    target_port_ext_fee_belongs     varchar(16) comment '目的港其他费归属',
    remark                          varchar(128) default '' comment '备注',
    create_by                       varchar(64)  default '' comment '创建者',
    create_time                     datetime comment '创建时间',
    update_by                       varchar(64)  default '' comment '更新者',
    update_time                     datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '陆运表';
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 海运表 -----------------------------------------------------------------------------
drop table if exists jiayuhua_sea_transport;
create table jiayuhua_sea_transport
(
    id                bigint(20) not null auto_increment comment '主键id',
    purchase_order_id bigint(20) comment '采购单id',
    voyage            varchar(64) comment '船名航次',
    ship_company_id   bigint(20) comment '商船公司',
    order_date        datetime comment '订船日期',
    sail_date         datetime comment '开航日期',
    start_port_id     bigint(20) comment '启运港id',
    target_port_id    bigint(20) comment '目的港id',
    principal         bigint(20) comment '负责人id',
    proxy             varchar(26) comment '代订',
    freight_fee       varchar(32) comment '运费',
    insurance_fee     varchar(32) comment '保险费',
    proxy_fee         varchar(32) comment '代订操作费',
    free_days         varchar(16) comment '滞箱天数',
    ext_fee           varchar(32) comment '其他费用',
    status            varchar(16) comment '运输状态',
    remark            varchar(128) default '' comment '备注',
    create_by         varchar(64)  default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)  default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '海运表';
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 海运-销售订单关系表 -------------------------------------------------------------------

#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 销售订单表 --------------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 销售订单详情表 -----------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 销售订单评分表 -----------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 我司账户表 --------------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 账户流水表 --------------------------------------------------------------------------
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
  auto_increment = 1000000 comment = '账户流水表';
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 付款表 -----------------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 收款表 -----------------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 管理费用表 --------------------------------------------------------------------------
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
#-----------------------------------------------------------------------------------------------------------------------
#----------------------------------- 财务费用表 --------------------------------------------------------------------------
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


drop table if exists jiayuhua_port;
drop table if exists jiayuhua_ship_company;
drop table if exists jiayuhua_fleet;
drop table if exists jiayuhua_finance_unit;
drop table if exists jiayuhua_store_unit;
drop table if exists jiayuhua_port_related_unit;
drop table if exists jiayuhua_port_related_unit_fee;
drop table if exists jiayuhua_supplier;
drop table if exists jiayuhua_purchase_order_detail;
drop table if exists jiayuhua_store_storage_detail;
drop table if exists jiayuhua_store_storage_inspection;
drop table if exists jiayuhua_store_outbound_detail;
drop table if exists jiayuhua_store_outbound_inspection;
drop table if exists jiayuhua_transport_panel;
drop table if exists jiayuhua_customer;
drop table if exists jiayuhua_customer_visit_record;
drop table if exists jiayuhua_ship;
drop table if exists jiayuhua_ship_order;
drop table if exists jiayuhua_ship_package;
drop table if exists jiayuhua_ship_package_inspection;
drop table if exists jiayuhua_port_pound;
drop table if exists jiayuhua_rel_package_port_pound;
drop table if exists jiayuhua_ship_unload;
drop table if exists jiayuhua_rel_land_transport_package;
drop table if exists jiayuhua_ship_package_fee;
drop table if exists jiayuhua_store_storage_fee;










