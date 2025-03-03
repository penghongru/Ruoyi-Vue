drop table if exists jyh_outbound_order;
create table jyh_outbound_order
(
    id                  bigint(20)  not null auto_increment comment '编号',
    storehouse_id       bigint(20)  not null comment '仓库编号',
    code                varchar(64) not null comment '出库单编码',
    outbound_date       datetime comment '出库日期',
    purchase_order_id   bigint(20) comment '采购单编号',
    outbound_order_code varchar(64) comment '采购单编码',
    sales_order_id      bigint(20) comment '销售单编号',
    sales_order_code    varchar(64) comment '销售单编码',
    status              varchar(64) comment '出库单状态',
    remark              varchar(255) comment '备注',
    del_flag            char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '出库单表';

drop table if exists jyh_outbound_container;
create table jyh_outbound_container
(
    id                  bigint(20)  not null auto_increment comment '编号',
    outbound_order_id   bigint(20)  not null comment '出库单编号',
    outbound_order_code varchar(64) comment '出库单编码',
    container_id        bigint(20)  not null comment '集装箱编号',
    container_code      varchar(64) not null comment '集装箱编码',
    remark              varchar(255) comment '备注',
    del_flag            char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '出库集装箱表';

drop table if exists jyh_outbound_product;
create table jyh_outbound_product
(
    id                  bigint(20)  not null auto_increment comment '编号',
    outbound_order_id   bigint(20)  not null comment '出库单编号',
    outbound_order_code varchar(64) comment '出库单编码',
    pick_record_id      bigint(20)  not null comment '出库商品来源编号',
    product_id          bigint(20)  not null comment '商品编号',
    product_name        varchar(64) not null comment '商品名称',
    product_unit        varchar(64) comment '商品单位',
    purchase_price      double comment '采购价格',
    sale_price          double comment '销售价格',
    product_count       double comment '商品数量',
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
    id                 bigint(20)  not null auto_increment comment '编号',
    storehouse_id      bigint(20)  not null comment '仓库编号',
    code               varchar(64) not null comment '入库单编码',
    storage_date       datetime comment '入库日期',
    purchase_order_id  bigint(20) comment '采购单编号',
    storage_order_code varchar(64) comment '采购单编码',
    sales_order_id     bigint(20) comment '销售单编号',
    sales_order_code   varchar(64) comment '销售单编码',
    status             varchar(64) comment '入库单状态',
    remark             varchar(255) comment '备注',
    del_flag           char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime    default current_timestamp comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '入库单表';

drop table if exists jyh_storage_container;
create table jyh_storage_container
(
    id                 bigint(20)  not null auto_increment comment '编号',
    storage_order_id   bigint(20)  not null comment '入库单编号',
    storage_order_code varchar(64) comment '入库单编码',
    container_id       bigint(20)  not null comment '集装箱编号',
    container_code     varchar(64) not null comment '集装箱编码',
    remark             varchar(255) comment '备注',
    del_flag           char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime    default current_timestamp comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '入库集装箱表';

drop table if exists jyh_storage_product;
create table jyh_storage_product
(
    id                 bigint(20)  not null auto_increment comment '编号',
    storage_order_id   bigint(20)  not null comment '入库单编号',
    storage_order_code varchar(64) comment '入库单编码',
    product_id         bigint(20)  not null comment '商品编号',
    product_name       varchar(64) not null comment '商品名称',
    product_unit       varchar(64) comment '商品单位',
    purchase_price     double comment '采购价格',
    sale_price         double comment '销售价格',
    product_count      double comment '商品数量',
    remark             varchar(255) comment '备注',
    del_flag           char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime    default current_timestamp comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '入库商品表';

drop table if exists jyh_storehouse_record;
create table jyh_storehouse_record
(
    id                  bigint(20)  not null auto_increment comment '编号',
    storehouse_id       bigint(20)  not null comment '仓库编号',
    product_id          bigint(20)  not null comment '商品编号',
    product_name        varchar(64) not null comment '商品名称',
    product_unit        varchar(64) comment '商品单位',
    type                varchar(64) not null comment '类型',
    storage_order_id    bigint(20) comment '入库单编号',
    storage_order_code  varchar(64) comment '入库单编码',
    outbound_order_id   bigint(20) comment '出库单编号',
    outbound_order_code varchar(64) comment '出库单编码',
    product_count       double comment '商品数量',
    purchase_price      double comment '采购价格',
    sale_price          double comment '销售价格',
    remark              varchar(255) comment '备注',
    del_flag            char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '出入库明细表';

drop table if exists jyh_storehouse_product;
create table jyh_storehouse_product
(
    id            bigint(20)  not null auto_increment comment '编号',
    storehouse_id bigint(20)  not null comment '仓库编号',
    product_id    bigint(20)  not null comment '商品编号',
    product_name  varchar(64) not null comment '商品名称',
    stock         double comment '库存数量',
    remark        varchar(255) comment '备注',
    del_flag      char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime    default current_timestamp comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '在库商品表';

drop table if exists jyh_storehouse_container;
create table jyh_storehouse_container
(
    id                 bigint(20)  not null auto_increment comment '编号',
    storehouse_id      bigint(20)  not null comment '仓库编号',
    container_id       bigint(20)  not null comment '集装箱编号',
    container_code     varchar(64) not null comment '集装箱编码',
    storage_date       datetime comment '入库日期',
    storage_order_id   bigint(20) comment '入库单编号',
    storage_order_code varchar(64) comment '入库单编码',
    remark             varchar(255) comment '备注',
    del_flag           char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime    default current_timestamp comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '在库集装箱表';

drop table if exists jyh_container_product;
create table jyh_container_product
(
    id           bigint(20)  not null auto_increment comment '集装箱商品编号',
    container_id bigint(20)  not null comment '集装箱编号',
    product_id   bigint(20)  not null comment '商品编号',
    product_name varchar(64) not null comment '商品名称',
    count        double comment '商品数量',
    unit         varchar(64) comment '单位',
    remark       varchar(255) comment '备注',
    del_flag     char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by    varchar(64) default '' comment '创建者',
    create_time  datetime    default current_timestamp comment '创建时间',
    update_by    varchar(64) default '' comment '更新者',
    update_time  datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '集装箱商品表';

drop table if exists jyh_container_pound;
create table jyh_container_pound
(
    id                 bigint(20) not null auto_increment comment '集装箱商品编号',
    container_id       bigint(20) not null comment '集装箱编号',
    pound_date         datetime comment '称重日期',
    pound_weight       double comment '称重重量',
    pound_type         varchar(64) comment '称重类型',
    pound_unit         varchar(64) comment '称重单位',
    pound_company_id   bigint(20) comment '称重单位编号',
    pound_company_name varchar(64) comment '称重单位名称',
    pound_fee_info     varchar(512) comment '称重费用信息',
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
    id                   bigint(20) not null auto_increment comment '集装箱商品编号',
    container_id         bigint(20) not null comment '集装箱编号',
    quality_date         datetime comment '质检日期',
    quality_type         varchar(64) comment '质检类型',
    quality_fee_info     varchar(512) comment '质检费用信息',
    quality_company_id   bigint(20) comment '质检单位编号',
    quality_company_name varchar(64) comment '质检单位名称',
    quality_result       varchar(512) comment '质检结果',
    remark               varchar(255) comment '备注',
    del_flag             char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by            varchar(64) default '' comment '创建者',
    create_time          datetime    default current_timestamp comment '创建时间',
    update_by            varchar(64) default '' comment '更新者',
    update_time          datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '集装箱质检表';

drop table if exists jyh_container;
create table jyh_container
(
    id                  bigint(20)  not null auto_increment comment '集装箱编号',
    code                varchar(64) not null comment '集装箱编码',
    package_date        datetime comment '装货日期',
    package_address     varchar(64) comment '装货地址',
    car_code            varchar(64) comment '车牌号',
    io_port_code        varchar(64) comment '进出港小号',
    seal_code           varchar(64) comment '封号',
    north_port_pound    double comment '北方港榜重',
    supplier_pound      double comment '(北方出库磅)供应商榜重',
    purchase_price      double comment '采购单价',
    purchase_amount     double comment '采购金额',
    finance_amount      double comment '融资费用',
    sea_transport_id    bigint(20) comment '海运公司编号',
    sea_transport_name  varchar(64) comment '海运公司名称',
    sea_transport_code  varchar(64) comment '海运单单号',
    land_transport_id   bigint(20) comment '陆运公司编号',
    land_transport_name varchar(64) comment '陆运公司名称',
    ship_date           datetime comment '船期',
    ship_name           varchar(64) comment '船名航次',
    target_port_id      bigint(20) comment '目的港编号',
    target_port_name    varchar(64) comment '目的港名称',
    pick_date           datetime comment '提货日期',
    sales_order_id      bigint(20) comment '销售订单编号',
    sales_order_code    varchar(64) comment '销售订单合同号',
    status              varchar(64) comment '状态',
    error_desc          varchar(512) comment '异常描述',
    remark              varchar(255) comment '备注',
    del_flag            char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '集装箱表';

drop table if exists jyh_purchase_order;
create table jyh_purchase_order
(
    id                 bigint(20)  not null auto_increment comment '采购订单编号',
    code               varchar(64) not null comment '采购订单编码',
    supplier_id        bigint(20) comment '供应商编号',
    supplier_name      varchar(64) comment '供应商名称',
    sign_date          datetime comment '合同签订时间',
    unit               varchar(64) comment '计量单位',
    container_count    int comment '箱数',
    contract_count     double comment '合同数量',
    settle_count       double comment '结算数量',
    contract_price     double comment '合同单价',
    delivery_date      datetime comment '交货日期',
    product_id         bigint(20) comment '产品编号',
    product_name       varchar(64) comment '产品名称',
    year               varchar(64) comment '产品年份',
    is_filter          varchar(64) comment '是否过筛',
    is_wind            varchar(64) comment '是否吹风',
    settle_pound_type  varchar(64) comment '结算磅类型',
    production_address varchar(256) comment '产地',
    tax_rate           double comment '税率',
    tax_fee            double comment '税费',
    total_amount       double comment '总金额(不含税)',
    total_tax          double comment '价税合计',
    bill_date          datetime comment '开票时间',
    settle_amount_date datetime comment '结算尾款时间',
    drag_fee_type      double comment '拖车费类型',
    other_fee_info     varchar(512) comment '其他费用信息',
    pay_date           datetime comment '付款时间',
    drag_fee           double comment '拖车费',
    error_status       varchar(64) comment '异常状态',
    error_desc         varchar(512) comment '异常描述',
    is_cover_to_port   varchar(64) comment '是否包到港',
    status             varchar(64) comment '合同状态',
    charge_id          bigint(20) comment '负责人编号',
    charge_name        varchar(64) comment '负责人姓名',
    quality_stand      varchar(512) comment '质量标准',
    deduce_info        varchar(512) comment '扣款信息',
    remark             varchar(255) comment '备注',
    del_flag           char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime    default current_timestamp comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购订单表';

drop table if exists jyh_purchase_order_payment;
create table jyh_purchase_order_payment
(
    id                  bigint(20) not null auto_increment comment '采购订单编号',
    purchase_order_id   bigint(20) comment '采购订单编号',
    purchase_order_code varchar(64) comment '采购订单编号',
    payment_date        datetime comment '付款日期',
    supplier_id         bigint(20) comment '供应商编号',
    supplier_name       varchar(64) comment '供应商名称',
    supplier_code       varchar(64) comment '供应商编号',
    receive_account     varchar(64) comment '收款账户',
    open_bank           varchar(256) comment '开户银行',
    pay_method          varchar(64) comment '付款方式',
    pay_type            varchar(64) comment '付款类型',
    pay_count           double comment '付款数量',
    total_pay_amount    double comment '付款金额',
    actual_pay_amount   double comment '实际付款金额',
    pre_pay_amount      double comment '待付款金额',
    error_deduce        double comment '扣款金额',
    error_deduce_desc   varchar(64) comment '扣款描述',
    dealer_id           bigint(20) comment '操作人编号',
    dealer_name         varchar(64) comment '操作人姓名',
    elc_order_template  varchar(512) comment '付款单通知模板',
    remark              varchar(255) comment '备注',
    del_flag            char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购订单付款明细表';

drop table if exists jyh_purchase_order_container;
create table jyh_purchase_order_container
(
    id                 bigint(20) not null auto_increment comment '采购订单编号',
    purchase_order_id  bigint(20) comment '采购订单编号',
    before_change_data text comment '变更前数据',
    after_change_data  text comment '变更后数据',
    remark             varchar(255) comment '备注',
    del_flag           char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime    default current_timestamp comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购订单变更日志表';

drop table if exists jyh_purchase_order_container;
create table jyh_purchase_order_container
(
    id                  bigint(20) not null auto_increment comment '采购订单编号',
    purchase_order_id   bigint(20) comment '采购订单编号',
    container_id        bigint(20) comment '集装箱编号',
    container_code      varchar(64) comment '集装箱编号',
    package_date        datetime comment '装货日期',
    package_address     varchar(64) comment '装货地址',
    car_code            varchar(64) comment '车牌号',
    io_port_code        varchar(64) comment '进出港小号',
    seal_code           varchar(64) comment '封号',
    north_port_pound    double comment '北方港榜重',
    supplier_pound      double comment '(北方出库磅)供应商榜重',
    purchase_price      double comment '采购单价',
    purchase_amount     double comment '采购金额',
    finance_amount      double comment '融资费用',
    sea_transport_id    bigint(20) comment '海运公司编号',
    sea_transport_name  varchar(64) comment '海运公司名称',
    sea_transport_code  varchar(64) comment '海运单单号',
    land_transport_id   bigint(20) comment '陆运公司编号',
    land_transport_name varchar(64) comment '陆运公司名称',
    ship_date           datetime comment '船期',
    ship_name           varchar(64) comment '船名航次',
    target_port_id      bigint(20) comment '目的港编号',
    target_port_name    varchar(64) comment '目的港名称',
    pick_date           datetime comment '提货日期',
    sales_order_id      bigint(20) comment '销售订单编号',
    sales_order_code    varchar(64) comment '销售订单合同号',
    remark              varchar(255) comment '备注',
    del_flag            char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by           varchar(64) default '' comment '创建者',
    create_time         datetime    default current_timestamp comment '创建时间',
    update_by           varchar(64) default '' comment '更新者',
    update_time         datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购订单集装箱表';

drop table if exists jyh_purchase_order_finance_contract;
create table jyh_purchase_order_finance_contract
(
    id                    bigint(20) not null auto_increment comment '采购订单编号',
    purchase_order_id     bigint(20) comment '采购订单编号',
    finance_id            bigint(20) comment '融资公司编号',
    finance_name          varchar(64) comment '融资公司名称',
    finance_contract_id   bigint(20) comment '融资协议编号',
    finance_contract_code varchar(64) comment '融资协议合同号',
    remark                varchar(255) comment '备注',
    del_flag              char(1)     default '0' comment '删除标志（0代表存在 2代表删除）',
    create_by             varchar(64) default '' comment '创建者',
    create_time           datetime    default current_timestamp comment '创建时间',
    update_by             varchar(64) default '' comment '更新者',
    update_time           datetime    default current_timestamp on update current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购订单融资协议表';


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

drop table if exists jyh_south_land_transport;
create table jyh_south_land_transport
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

drop table if exists jyh_north_land_transport;
create table jyh_north_land_transport
(
    id                    bigint(20)  not null auto_increment comment '北方运输车队编号',
    code                  varchar(64) not null comment '北方运输车队编码',
    name                  varchar(64) not null comment '北方运输车队名称',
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
  auto_increment = 200 comment = '北方运输车队表';

drop table if exists jyh_sea_transport;
create table jyh_sea_transport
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

drop table if exists jyh_sea_transport_fee;
create table jyh_sea_transport_fee
(
    id               bigint(20) not null auto_increment comment '费用编号',
    sea_transport_id bigint(20) comment '海运公司编号',
    port_name        varchar(64) comment '港口名称',
    charge_fee       varchar(64) comment '港杂费',
    bill_fee         varchar(64) comment '打单费',
    extra_1_fee      varchar(64) comment '附加费1',
    extra_2_fee      varchar(64) comment '附加费2',
    extra_3_fee      varchar(64) comment '附加费3',
    extra_4_fee      varchar(64) comment '附加费4',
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