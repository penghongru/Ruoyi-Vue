drop table if exists jyh_payment_flow;
create table jyh_payment_flow
(
    id                     bigint(20) not null auto_increment comment '编号',
    business_date          datetime comment '业务日期',
    receive_order_code     varchar(64) comment '收款单号',
    receive_amount         decimal(10, 2) comment '收款金额',
    payer                  varchar(64) comment '付款人',
    pay_account            varchar(64) comment '付款账户',
    receive_type           varchar(64) comment '收款类型',
    receive_project        varchar(64) comment '收款项目',
    pay_amount             decimal(10, 2) comment '付款金额',
    target_receiver_name   varchar(64) comment '对方收款人名称',
    target_receive_account varchar(64) comment '对方收款账户',
    target_receive_bank    varchar(64) comment '对方收款银行',
    pay_type               varchar(64) comment '付款类型',
    bank_account_id        bigint(20) comment '账户编号',
    bank_account_name      varchar(64) comment '账户名称',
    bank_account           varchar(64) comment '账户卡号',
    bank_balance           decimal(10, 2) comment '账户余额',
    remark                 varchar(255) comment '备注',
    del_flag               char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by              varchar(64) default '' comment '创建者',
    create_time            datetime    default current_timestamp comment '创建时间',
    update_by              varchar(64) default '' comment '更新者',
    update_time            datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '收付流水表';

drop table if exists jyh_sales_order;
create table jyh_sales_order
(
    id                     bigint(20) not null auto_increment comment '编号',
    code                   varchar(64) comment '销售单号',
    sales_date             datetime comment '销售日期',
    customer_id            bigint(20) comment '客户编号',
    customer_name          varchar(64) comment '客户名称',
    product_id             bigint(20) comment '商品编号',
    product_name           varchar(64) comment '商品名称',
    valuate_unit           varchar(64) comment '计量单位',
    container_count        int comment '箱数',
    contract_count         int comment '合同数量',
    contract_unit_price    decimal(10, 2) comment '合同单价',
    total_amount           decimal(10, 2) comment '总金额',
    out_tax_amount         decimal(10, 2) comment '不含税金额',
    tax_amount             decimal(10, 2) comment '税额',
    contract_delivery_date datetime comment '合同交货日期',
    appendix               text comment '附件',
    settle_method          varchar(64) comment '结算方式',
    pre_pay_interest       decimal(10, 2) comment '预付款利息',
    pre_quality_deduce     decimal(10, 2) comment '预付款质量扣除',
    pay_days               int comment '付款天数',
    execute_count          int comment '商品执行数量',
    sales_pound_sum        decimal(10, 2) comment '销售结算重量合计',
    transport_fee          decimal(10, 2) comment '运费',
    discount_transport_fee decimal(10, 2) comment '折算运费',
    port_fee               decimal(10, 2) comment '码头价',
    actual_port_fee        decimal(10, 2) comment '实际码头价',
    pre_moisture           varchar(64) comment '预水分差',
    pre_vomit              varchar(64) comment '预毒素差',
    pre_loss               varchar(64) comment '预损耗',
    charger_id             bigint(20) comment '负责人编号',
    charger_name           varchar(64) comment '负责人名称',
    execute_status         varchar(64) comment '执行状态',
    sales_product_amount   decimal(10, 2) comment '销售货款金额',
    total_deduce_amount    decimal(10, 2) comment '总扣款金额',
    receive_amount         decimal(10, 2) comment '应收款金额',
    reconciliation_status  varchar(64) comment '对账状态',
    bill_status            varchar(64) comment '开票状态',
    remark                 varchar(255) comment '备注',
    del_flag               char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by              varchar(64) default '' comment '创建者',
    create_time            datetime    default current_timestamp comment '创建时间',
    update_by              varchar(64) default '' comment '更新者',
    update_time            datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '销售单表';

drop table if exists jyh_sales_order_execute;
create table jyh_sales_order_execute
(
    id                  bigint(20) not null auto_increment comment '编号',
    sales_order_id      bigint(20) comment '销售单编号',
    sales_order_code    varchar(64) comment '销售单号',
    container_code      varchar(64) comment '箱号',
    south_outbound_code varchar(64) comment '南方出库单号',
    voyage_code         varchar(64) comment '船名航次',
    target_port_id      bigint(20) comment '目的港编号',
    target_port_name    varchar(64) comment '目的港名称',
    sea_transport_code  varchar(64) comment '运单号',
    supplier_name       varchar(64) comment '供货人',
    purchase_order_code varchar(64) comment '采购单号',
    install_supervisor  varchar(64) comment '监装人',
    north_port_pound    decimal(10, 2) comment '北方港磅',
    arrive_target_date  datetime comment '到达目的港日期',
    delivery_date       datetime comment '交货日期',
    container_count     int comment '箱数',
    car_count           int comment '车数',
    customer_pound      decimal(10, 2) comment '客户磅',
    south_pound         decimal(10, 2) comment '南方港/库磅',
    sales_settle_pound  decimal(10, 2) comment '销售结算磅',
    sales_unit_price    decimal(10, 2) comment '销售单价',
    total_sales_amount  decimal(10, 2) comment '销售金额',
    deduct_amount       decimal(10, 2) comment '扣款金额',
    loss_count          decimal(10, 2) comment '损耗',
    loss_percent        decimal(10, 2) comment '损耗百分比',
    loss_desc           varchar(64) comment '损耗描述',
    error_status        varchar(64) comment '异常状态',
    error_type          varchar(64) comment '异常类型',
    error_desc          varchar(64) comment '异常描述',
    remark              varchar(255) comment '备注',
    del_flag            char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '销售单执行表';

drop table if exists jyh_sales_order_execute_fee;
create table jyh_sales_order_execute_fee
(
    id                     bigint(20) not null auto_increment comment '编号',
    sales_order_execute_id bigint(20) comment '销售单执行编号',
    fee_name               varchar(64) comment '费用名称',
    amount                 decimal(10, 2) comment '金额',
    fee_type               varchar(64) comment '费用类型',
    deal_company_id        bigint(20) comment ' 结算单位编号',
    deal_company_name      varchar(64) comment '结算单位名称',
    remark                 varchar(255) comment '备注',
    del_flag               char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by              varchar(64) default '' comment '创建者',
    create_time            datetime    default current_timestamp comment '创建时间',
    update_by              varchar(64) default '' comment '更新者',
    update_time            datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '销售执行费用表';

drop table if exists jyh_land_transport_order;
create table jyh_land_transport_order
(
    id               bigint(20) not null auto_increment comment '编号',
    code             varchar(64) comment '陆运单号',
    logistics_id     bigint(20) comment '物流公司编号',
    logistics_name   varchar(64) comment '物流公司名称',
    load_address     varchar(128) comment '装货地',
    start_address    varchar(128) comment '目的地',
    is_bill          varchar(64) comment '是否开票',
    valuate_unit     varchar(64) comment '计价单位',
    unit_price       decimal(10, 2) comment '费用单价',
    close_pound_type varchar(64) comment '结算磅类型',
    close_pound      decimal(10, 2) comment '结算磅',
    remark           varchar(255) comment '备注',
    del_flag         char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by        varchar(64) default '' comment '创建者',
    create_time      datetime    default current_timestamp comment '创建时间',
    update_by        varchar(64) default '' comment '更新者',
    update_time      datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '陆运单表';

drop table if exists jyh_land_transport_fee;
create table jyh_land_transport_fee
(
    id                        bigint(20) not null auto_increment comment '编号',
    land_transport_order_id   bigint(20) comment '陆运单编号',
    land_transport_order_code varchar(64) comment '陆运单号',
    fee                       decimal(10, 2) comment '费用',
    deal_company_id           bigint(20) comment '计算单位编号',
    deal_company_name         varchar(64) comment '计算单位名称',
    fee_name                  varchar(64) comment '费用名称',
    fee_type                  varchar(64) comment '费用类型,每单位/每箱',
    remark                    varchar(255) comment '备注',
    del_flag                  char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by                 varchar(64) default '' comment '创建者',
    create_time               datetime    default current_timestamp comment '创建时间',
    update_by                 varchar(64) default '' comment '更新者',
    update_time               datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '陆运单费用表';

drop table if exists jyh_land_transport_product;
create table jyh_land_transport_product
(
    id                        bigint(20) not null auto_increment comment '编号',
    land_transport_order_id   bigint(20) comment '陆运单编号',
    land_transport_order_code varchar(64) comment '陆运单号',
    container_code            varchar(64) comment '集装箱箱号',
    load_date                 datetime comment '装箱日期',
    load_address              varchar(64) comment '装货地址',
    target_type               varchar(64) comment '目的地类型',
    target_port_id            bigint(20) comment '目的港编号',
    target_port_name          varchar(64) comment '目的港名称',
    target_storehouse_id      bigint(20) comment '目的仓库编号',
    target_storehouse_name    varchar(64) comment '目的仓库名称',
    car_code                  varchar(64) comment '车牌号',
    title_code                varchar(64) comment '封号',
    north_port_pound          double comment '北方港磅',
    north_storehouse_pound    double comment '北方库磅',
    purchase_price            double comment '采购价格',
    finance_amount            double comment '融资费用',
    ship_company_id           bigint(20) comment '船公司编号',
    ship_company_name         varchar(64) comment '船公司名称',
    logistics_id              bigint(20) comment '物流公司编号',
    logistics_name            varchar(64) comment '物流公司名称',
    ship_date                 datetime comment '船期',
    voyage_code               varchar(64) comment '船名航次',
    pick_date                 datetime comment '提货日期',
    sales_order_id            bigint(20) comment '销售订单编号',
    sales_order_code          varchar(64) comment '销售订单编码',
    remark                    varchar(255) comment '备注',
    del_flag                  char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by                 varchar(64) default '' comment '创建者',
    create_time               datetime    default current_timestamp comment '创建时间',
    update_by                 varchar(64) default '' comment '更新者',
    update_time               datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '陆运单商品表';

drop table if exists jyh_sea_transport_order;
create table jyh_sea_transport_order
(
    id                bigint(20) not null auto_increment comment '编号',
    code              varchar(64) comment '海运单号',
    ship_company_id   bigint(20) comment '船公司编号',
    ship_company_name varchar(64) comment '船公司名称',
    start_port        varchar(64) comment '起始港',
    order_cabin_date  datetime comment '订舱日期',
    order_cabin_count integer comment '订舱数量',
    load_cabin_count  integer comment '实际装舱数量',
    is_price_protect  char(1)     default '0' comment '是否价格保护',
    moor_price        decimal(10, 2) comment '驳点基础价格',
    remark            varchar(255) comment '备注',
    del_flag          char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime    default current_timestamp comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '海运单表';

drop table if exists jyh_sea_transport_fee;
create table jyh_sea_transport_fee
(
    id                       bigint(20) not null auto_increment comment '编号',
    sea_transport_order_id   bigint(20) comment '海运单编号',
    sea_transport_order_code varchar(64) comment '海运单号',
    target_port              varchar(64) comment '目的港',
    fee                      decimal(10, 2) comment '费用',
    deal_company_id          bigint(20) comment '计算单位编号',
    deal_company_name        varchar(64) comment '计算单位名称',
    fee_name                 varchar(64) comment '费用名称',
    fee_type                 varchar(64) comment '费用类型,每单位/每箱',
    remark                   varchar(255) comment '备注',
    del_flag                 char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by                varchar(64) default '' comment '创建者',
    create_time              datetime    default current_timestamp comment '创建时间',
    update_by                varchar(64) default '' comment '更新者',
    update_time              datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '海运单费用表';

drop table if exists jyh_sea_transport_product;
create table jyh_sea_transport_product
(
    id                       bigint(20) not null auto_increment comment '编号',
    sea_transport_order_id   bigint(20) comment '海运单编号',
    sea_transport_order_code varchar(64) comment '海运单号',
    container_code           varchar(64) comment '集装箱箱号',
    load_date                datetime comment '装箱日期',
    load_address             varchar(64) comment '装货地址',
    car_code                 varchar(64) comment '车牌号',
    in_port_code             varchar(64) comment '进港小号',
    title_code               varchar(64) comment '封号',
    north_port_pound         double comment '北方港磅',
    north_storehouse_pound   double comment '北方库磅',
    purchase_price           double comment '采购价格',
    finance_amount           double comment '融资费用',
    ship_company_id          bigint(20) comment '船公司编号',
    ship_company_name        varchar(64) comment '船公司名称',
    logistics_id             bigint(20) comment '物流公司编号',
    logistics_name           varchar(64) comment '物流公司名称',
    ship_date                datetime comment '船期',
    voyage_code              varchar(64) comment '船名航次',
    ship_transport_code      varchar(64) comment '海运运单编号',
    target_port_id           bigint(20) comment '目的港编号',
    target_port_name         varchar(64) comment '目的港名称',
    pick_date                datetime comment '提货日期',
    sales_order_id           bigint(20) comment '销售订单编号',
    sales_order_code         varchar(64) comment '销售订单编码',
    remark                   varchar(255) comment '备注',
    del_flag                 char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by                varchar(64) default '' comment '创建者',
    create_time              datetime    default current_timestamp comment '创建时间',
    update_by                varchar(64) default '' comment '更新者',
    update_time              datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '海运单商品表';

drop table if exists jyh_outbound_order;
create table jyh_outbound_order
(
    id                   bigint(20) not null auto_increment comment '编号',
    code                 varchar(64) comment '出库单号',
    storehouse_id        bigint(20) comment '仓库编号',
    storehouse_name      varchar(64) comment '仓库名称',
    outbound_date        datetime comment '出库日期',
    purchase_order_codes varchar(512) comment '采购订单编号,逗号分隔',
    sales_order_codes    varchar(512) comment '销售订单编号,逗号分隔',
    land_transport_codes varchar(512) comment '陆运单号,逗号分隔',
    sea_transport_codes  varchar(512) comment '海运单号,逗号分隔',
    ship_company_names   varchar(512) comment '船公司名称,逗号分隔',
    logistics_names      varchar(512) comment '物流公司名称,逗号分隔',
    supplier_id          bigint(20) comment '供应商编号',
    supplier_name        varchar(64) comment '供应商名称',
    customer_id          bigint(20) comment '客户编号',
    customer_name        varchar(64) comment '客户名称',
    outbound_type        varchar(64) comment '出库方式',
    remark               varchar(255) comment '备注',
    del_flag             char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by            varchar(64) default '' comment '创建者',
    create_time          datetime    default current_timestamp comment '创建时间',
    update_by            varchar(64) default '' comment '更新者',
    update_time          datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '出库单表';

drop table if exists jyh_outbound_order_product;
create table jyh_outbound_order_product
(
    id                  bigint(20)  not null auto_increment comment '编号',
    outbound_order_id   bigint(20)  not null comment '出库单编号',
    outbound_order_code varchar(64) not null comment '出库单号',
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
    product_stock_id    bigint(20)  not null comment '商品库存明细编号',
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
  auto_increment = 200 comment = '出库商品表';

drop table if exists jyh_storage_order;
create table jyh_storage_order
(
    id                   bigint(20) not null auto_increment comment '编号',
    code                 varchar(64) comment '入库单号',
    storehouse_id        bigint(20) comment '仓库编号',
    storehouse_name      varchar(64) comment '仓库名称',
    storage_date         datetime comment '入库日期',
    purchase_order_codes varchar(512) comment '采购订单编号,逗号分隔',
    sales_order_codes    varchar(512) comment '销售订单编号,逗号分隔',
    land_transport_codes varchar(512) comment '陆运单号,逗号分隔',
    sea_transport_codes  varchar(512) comment '海运单号,逗号分隔',
    ship_company_names   varchar(512) comment '船公司名称,逗号分隔',
    logistics_names      varchar(512) comment '物流公司名称,逗号分隔',
    supplier_id          bigint(20) comment '供应商编号',
    supplier_name        varchar(64) comment '供应商名称',
    customer_id          bigint(20) comment '客户编号',
    customer_name        varchar(64) comment '客户名称',
    storage_type         varchar(64) comment '入库方式',
    remark               varchar(255) comment '备注',
    del_flag             char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by            varchar(64) default '' comment '创建者',
    create_time          datetime    default current_timestamp comment '创建时间',
    update_by            varchar(64) default '' comment '更新者',
    update_time          datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '入库单表';

drop table if exists jyh_storage_order_product;
create table jyh_storage_order_product
(
    id                  bigint(20)  not null auto_increment comment '编号',
    storage_order_id    bigint(20)  not null comment '入库单编号',
    storage_order_code  varchar(64) not null comment '入库单号',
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
  auto_increment = 200 comment = '入库商品表';

drop table if exists jyh_container_pound;
create table jyh_container_pound
(
    id                 bigint(20) not null auto_increment comment '编号',
    container_codes    varchar(512) comment '集装箱号,逗号分隔',
    pound_date         datetime comment '称重日期',
    pound_type         varchar(64) comment '称重类型',
    pound_weight       double comment '称重重量',
    pound_person       varchar(64) comment '称重人',
    pound_company_id   bigint(20) comment '称重单位编号',
    pound_company_name varchar(64) comment '称重单位名称',
    remark             varchar(255) comment '备注',
    del_flag           char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime    default current_timestamp comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '集装箱称重表';

drop table if exists jyh_container_quality;
create table jyh_container_quality
(
    id                  bigint(20) not null auto_increment comment '编号',
    container_codes     varchar(512) comment '集装箱号,逗号分隔',
    moisture_result     varchar(64) comment '水分检测结果',
    vomit_result        varchar(64) comment '呕吐毒素检测结果',
    mildew_result       varchar(64) comment '霉变检测结果',
    gibberellins_result varchar(64) comment '赤霉素毒素检测结果',
    ext_result_info     varchar(512) comment '其他质量检测结果信息',
    check_person        varchar(64) comment '质量检测人',
    check_type          varchar(64) comment '质量检测类型',
    check_company_id    bigint(20) comment '质量检测单位编号',
    check_company_name  varchar(64) comment '质量检测单位名称',
    check_date          datetime comment '质量检测日期',
    remark              varchar(255) comment '备注',
    del_flag            char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '集装箱质检表';

drop table if exists jyh_purchase_order;
create table jyh_purchase_order
(
    id                     bigint(20) not null auto_increment comment '编号',
    contract_code          varchar(64) comment '合同号',
    supplier_id            bigint(20) comment '供应商编号',
    supplier_name          varchar(64) comment '供应商名称',
    sign_date              datetime comment '合同签订日期',
    count_unit             varchar(64) comment '计量单位',
    container_count        integer comment '箱数',
    contract_count         double comment '合同数量',
    close_count            double comment '结算吨数',
    contract_unit_price    double comment '合同单价',
    contract_delivery_date datetime comment '合同交货日期',
    charger_id             bigint(20) comment '本单位负责人编号',
    charger_name           varchar(64) comment '本单位负责人名称',
    product_id             bigint(20) comment '产品编号',
    product_name           varchar(64) comment '产品名称',
    product_year           varchar(64) comment '年份',
    production_address     varchar(128) comment '产地',
    tax_rate               double comment '税率',
    tax_amount             double comment '税额',
    tax_out_amount         double comment '不含税额金额',
    total_amount           double comment '总金额',
    capacity               double comment '容量',
    finance_id             bigint(20) comment '融资公司编号',
    finance_name           varchar(64) comment '融资公司名称',
    finance_contract_id    bigint(20) comment '融资合同编号',
    finance_contract_code  varchar(64) comment '融资合同编码',
    status                 varchar(64) comment '状态',
    payed_amount           double comment '已付款金额',
    moisture_stand         varchar(64) comment '水分标准',
    vomit_stand            varchar(64) comment '呕吐毒素标准',
    mildew_stand           varchar(64) comment '霉变标准',
    gibberellins_stand     varchar(64) comment '赤霉素毒素标准',
    ext_stand_info         varchar(512) comment '其他质量标准信息',
    is_filter              varchar(64) comment '是否过筛',
    is_dray                varchar(64) comment '是否吹风',
    is_arrive_port         varchar(64) comment '是否包到港',
    drag_fee               double comment '拖车费',
    other_fee              varchar(512) comment '其他费用信息',
    pay_date               datetime comment '付款日期',
    close_pound_type       varchar(64) comment '结算磅类型',
    deduce_info            varchar(512) comment '扣款情况',
    remark                 varchar(255) comment '备注',
    create_by              varchar(64) default '' comment '创建者',
    create_time            datetime    default current_timestamp comment '创建时间',
    update_by              varchar(64) default '' comment '更新者',
    update_time            datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购单表';

drop table if exists jyh_purchase_order_product;
create table jyh_purchase_order_product
(
    id                     bigint(20) not null auto_increment comment '编号',
    purchase_order_id      bigint(20) comment '采购单编号',
    purchase_order_code    varchar(64) comment '采购单编码',
    container_code         varchar(64) comment '集装箱箱号',
    load_date              datetime comment '装箱日期',
    load_address           varchar(64) comment '装货地址',
    car_code               varchar(64) comment '车牌号',
    in_port_code           varchar(64) comment '进港小号',
    title_code             varchar(64) comment '封号',
    north_port_pound       double comment '北方港磅',
    north_storehouse_pound double comment '北方库磅',
    purchase_price         double comment '采购价格',
    finance_amount         double comment '融资费用',
    ship_company_id        bigint(20) comment '船公司编号',
    ship_company_name      varchar(64) comment '船公司名称',
    logistics_id           bigint(20) comment '物流公司编号',
    logistics_name         varchar(64) comment '物流公司名称',
    ship_date              datetime comment '船期',
    voyage_code            varchar(64) comment '船名航次',
    ship_transport_code    varchar(64) comment '海运运单编号',
    target_port_id         bigint(20) comment '目的港编号',
    target_port_name       varchar(64) comment '目的港名称',
    pick_date              datetime comment '提货日期',
    sales_order_id         bigint(20) comment '销售订单编号',
    sales_order_code       varchar(64) comment '销售订单编码',
    remark                 varchar(255) comment '备注',
    create_by              varchar(64) default '' comment '创建者',
    create_time            datetime    default current_timestamp comment '创建时间',
    update_by              varchar(64) default '' comment '更新者',
    update_time            datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购单商品表';

drop table if exists jyh_purchase_order_payment;
create table jyh_purchase_order_payment
(
    id                  bigint(20) not null auto_increment comment '编号',
    purchase_order_id   bigint(20) comment '采购单编号',
    purchase_order_code varchar(64) comment '采购单编码',
    payment_date        datetime comment '付款日期',
    supplier_id         bigint(20) comment '供应商编号',
    supplier_name       varchar(64) comment '供应商名称',
    open_bank           varchar(64) comment '开户行',
    pay_method          varchar(64) comment '付款方式',
    pay_type            varchar(64) comment '付款类型',
    pay_count           double comment '付款商品数量',
    total_amount        double comment '应付金额合计',
    actual_amount       double comment '实际付款金额',
    pre_pay_amount      double comment '未收金额',
    error_deduct_amount double comment '扣款金额',
    error_deduct_reason varchar(64) comment '扣款原因',
    notify_template     varchar(64) comment '付款通知单模板',
    recorder_id         bigint(20) comment '录入人编号',
    recorder_name       varchar(64) comment '录入人名称',
    remark              varchar(255) comment '备注',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购单付款明细表';

drop table if exists jyh_purchase_change;
create table jyh_purchase_change
(
    id                  bigint(20) not null auto_increment comment '编号',
    purchase_order_id   bigint(20) comment '采购单编号',
    purchase_order_code varchar(64) comment '采购单编码',
    before_info         text comment '变更前信息',
    after_info          text comment '变更后信息',
    change_date         datetime comment '变更日期',
    changer             varchar(64) comment '变更人',
    remark              varchar(255) comment '备注',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购单变更表';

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

drop table if exists jyh_container_use_count;
create table jyh_container_use_count
(
    container_code varchar(64) unique not null comment '集装箱号',
    use_count      int         default 0 comment '使用次数',
    create_by      varchar(64) default '' comment '创建者',
    create_time    datetime    default current_timestamp comment '创建时间',
    update_by      varchar(64) default '' comment '更新者',
    update_time    datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (container_code)
) engine = innodb
  auto_increment = 200 comment = '集装箱使用次数表';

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