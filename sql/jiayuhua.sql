# 商品-------------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_product;
create table jiayuhua_product
(
    product_id   bigint(20) not null auto_increment comment '商品ID',
    product_name varchar(128) comment '商品名称',
    remark       blob comment '备注',
    create_by    varchar(64) default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64) default '' comment '更新者',
    update_time  datetime comment '更新时间',
    primary key (product_id)
) engine = innodb
  auto_increment = 1000000 comment = '商品表';
#-----------------------------------------------------------------------------------------------------------------------
# 销售区域----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_sale_area;
create table jiayuhua_sale_area
(
    sale_area_id   bigint(20) not null auto_increment comment '销售区域ID',
    sale_area_name varchar(128) comment '销售区域名称',
    remark         blob comment '备注',
    create_by      varchar(64) default '' comment '创建者',
    create_time    datetime comment '创建时间',
    update_by      varchar(64) default '' comment '更新者',
    update_time    datetime comment '更新时间',
    primary key (sale_area_id)
) engine = innodb
  auto_increment = 1000000 comment = '销售区域表';
#-----------------------------------------------------------------------------------------------------------------------
# 公司表-----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_company;
create table jiayuhua_company
(
    company_id                 bigint(20) not null auto_increment comment '公司ID',
    company_type               varchar(4) comment '公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户',
    company_nature             varchar(4) comment '公司性质: 0-民办;1-国企;2-个人',
    # 收款账户
    bank_account               varchar(256) comment '收款账户',
    bank_name                  varchar(256) comment '收款账户名称',
    bank_create                varchar(256) comment '收款账户开户行',
    # 统一社会信用代码/税号
    tax_id                     varchar(128) comment '税号',
    # 注册信息
    company_name               varchar(128) comment '公司名称',
    available_type             varchar(2) comment '有效期类型: 0-到期失效;1-长期',
    available_date             datetime comment '到期时间',
    register_capital           varchar(32) comment '注册资金',
    legal_person               varchar(32) comment '法人',
    register_address           varchar(512) comment '注册地址',
    register_time              datetime comment '注册时间',
    # 对方联系方式
    business_contract          varchar(32) comment '业务联系人',
    business_phone             varchar(32) comment '业务联系电话',
    finance_contract           varchar(32) comment '财务联系人',
    finance_phone              varchar(32) comment '财务联系电话',
    email                      varchar(128) comment '邮箱',
    main_address               varchar(512) comment '邮寄地址',
    fax                        varchar(32) comment '传真',
    response_person_id         bigint(20) comment '我司负责人id',
    response_person_name       varchar(64) comment '我司负责人名称',
    # 公司所属
    belong                     varchar(2) comment '所属: 0-北方;1-南方',
    sale_area_id               bigint(20) comment '所属销售片区id',
    sale_area_name             varchar(64) comment '所属销售片区名称',
    # 合同/协议
    agreement_available_date   datetime comment '协议有效期',
    payment_available_date     datetime comment '付款委托有效期',
    # 车队信息
    road_transport_permit      varchar(256) comment '道路运输许可',
    # 粮食收购
    grain_purchase_permit      varchar(256) comment '粮食收购许可',
    grain_purchase_permit_date datetime comment '粮食收购许可有效期',
    # 销售客户信息
    credits_amount             double comment '销售客户授信额度',
    port_id                    bigint(20) comment '销售客户所属区域港口id',
    port_name                  varchar(64) comment '销售客户所属区域港口名称',
    # 附件信息
    extra                      text comment '附件信息',
    remark                     blob comment '备注',
    create_by                  varchar(64) default '' comment '创建者',
    create_time                datetime comment '创建时间',
    update_by                  varchar(64) default '' comment '更新者',
    update_time                datetime comment '更新时间',
    primary key (company_id)
) engine = innodb
  auto_increment = 1000000 comment = '公司表';
#-----------------------------------------------------------------------------------------------------------------------
# 拜访记录----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_visit;
create table jiayuhua_visit
(
    storage_agreement_id bigint(20) not null auto_increment comment '拜访记录ID',
    company_id           bigint(20) comment '客户id',
    company_name         varchar(128) comment '客户名称',
    visit_status         varchar(2) comment '拜访状态: 0-未拜访;1-已拜访',
    response_person_id   bigint(20) comment '我司负责人id',
    response_person_name varchar(64) comment '我司负责人名称',
    visit_date           datetime comment '拜访时间',
    remark               blob comment '备注',
    create_by            varchar(64) default '' comment '创建者',
    create_time          datetime comment '创建时间',
    update_by            varchar(64) default '' comment '更新者',
    update_time          datetime comment '更新时间',
    primary key (storage_agreement_id)
) engine = innodb
  auto_increment = 1000000 comment = '拜访记录表';
#-----------------------------------------------------------------------------------------------------------------------
# 集装箱-----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_container;
create table jiayuhua_container
(
    container_id           bigint(20) not null auto_increment comment '集装箱ID',
    container_no           varchar(64) comment '集装箱编号',
    container_type         varchar(8) comment '集装箱状态: 0-待装箱;1-运输;2-异常;3-废弃;4-结束',
    product_id             bigint(20) comment '商品id',
    product_name           varchar(64) comment '商品名称',
    product_count          double comment '商品数量',
    product_purchase_price double comment '商品采购价',
    product_sales_price    double comment '商品销售价',
    feeInfo                text comment '费用信息',
    remark                 blob comment '备注',
    create_by              varchar(64) default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64) default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (container_id)
) engine = innodb
  auto_increment = 1000000 comment = '集装箱表';
#-----------------------------------------------------------------------------------------------------------------------
# 销售单-入库单关系表--------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_rel_sales_storage;
create table jiayuhua_rel_sales_storage
(
    storage_id  bigint(20) comment '入库单id',
    sales_id    bigint(20) comment '销售单id',
    create_time datetime comment '创建时间',
    primary key (storage_id, sales_id)

) engine = innodb
  auto_increment = 1000000 comment = '销售单-入库单关系表';
#-----------------------------------------------------------------------------------------------------------------------
# 销售单-出库库单关系表--------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_rel_sales_outbound;
create table jiayuhua_rel_sales_outbound
(
    outbound_id bigint(20) comment '出库单id',
    sales_id    bigint(20) comment '销售单id',
    create_time datetime comment '创建时间',
    primary key (outbound_id, sales_id)

) engine = innodb
  auto_increment = 1000000 comment = '销售单-出库库单关系表';
#-----------------------------------------------------------------------------------------------------------------------
# 采购单-入库单关系表--------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_rel_purchase_storage;
create table jiayuhua_rel_purchase_storage
(
    storage_id  bigint(20) comment '集装箱id',
    purchase_id bigint(20) comment '采购id',
    create_time datetime comment '创建时间',
    primary key (storage_id, purchase_id)

) engine = innodb
  auto_increment = 1000000 comment = '采购单-入库单关系表';
#-----------------------------------------------------------------------------------------------------------------------
# 集装箱-运输关系表--------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_rel_container_purchase;
create table jiayuhua_rel_container_purchase
(
    container_id bigint(20) comment '集装箱id',
    purchase_id  bigint(20) comment '采购id',
    create_time  datetime comment '创建时间',
    primary key (container_id, purchase_id)

) engine = innodb
  auto_increment = 1000000 comment = '集装箱-运输表关系';
#-----------------------------------------------------------------------------------------------------------------------
# 集装箱-运输关系表--------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_rel_container_transport;
create table jiayuhua_rel_container_transport
(
    container_id bigint(20) comment '集装箱id',
    transport_id bigint(20) comment '运输id',
    create_time  datetime comment '创建时间',
    primary key (container_id, transport_id)

) engine = innodb
  auto_increment = 1000000 comment = '集装箱-运输表关系';
#-----------------------------------------------------------------------------------------------------------------------
# 集装箱-入库关系表--------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_rel_container_storage;
create table jiayuhua_rel_container_storage
(
    container_id bigint(20) comment '集装箱id',
    storage_id   bigint(20) comment '入库id',
    create_time  datetime comment '创建时间',
    primary key (container_id, storage_id)

) engine = innodb
  auto_increment = 1000000 comment = '集装箱-入库关系表';
#-----------------------------------------------------------------------------------------------------------------------
# 集装箱-出库关系表--------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_rel_container_outbound;
create table jiayuhua_rel_container_outbound
(
    container_id bigint(20) comment '集装箱id',
    outbound_id  bigint(20) comment '出库id',
    create_time  datetime comment '创建时间',
    primary key (container_id, outbound_id)

) engine = innodb
  auto_increment = 1000000 comment = '集装箱-出库关系表';
#-----------------------------------------------------------------------------------------------------------------------
# 集装箱-销售关系表--------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_rel_container_sales;
create table jiayuhua_rel_container_sales
(
    container_id bigint(20) comment '集装箱id',
    sales_id     bigint(20) comment '销售id',
    create_time  datetime comment '创建时间',
    primary key (container_id, sales_id)

) engine = innodb
  auto_increment = 1000000 comment = '集装箱-销售关系表';
#-----------------------------------------------------------------------------------------------------------------------
# 采购单-----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_purchase_order;
create table jiayuhua_purchase_order
(
    purchase_order_id      bigint(20) not null auto_increment comment '采购单ID',
    purchase_order_no      varchar(64) comment '采购单号',
    delivery_type          varchar(8) comment '交付类型:0-装箱;1-散粮入库',
    purchase_fee           varchar(512) comment '采购费用信息',
    # 供应商信息
    supplier_id            bigint(20) comment '供应商ID',
    supplier_name          varchar(64) comment '供应商名称',
    # 商品信息
    product_id             bigint(20) comment '商品ID',
    product_price          double comment '商品采购价',
    product_name           varchar(64) comment '商品名称',
    product_location       varchar(64) comment '商品产地',
    product_date           datetime comment '商品生产日期',
    air_dry                varchar(8) comment '吹风: 0-否;1-是',
    filter_pass            varchar(8) comment '过筛: 0-否;1-是',
    # 时间信息
    sign_date              datetime comment '签约时间',
    delivery_date          datetime comment '交货时间',
    bill_date              datetime comment '开票时间',
    payment_date           datetime comment '付款时间',
    settle_date            datetime comment '结算时间',
    supplier_outbound_date datetime comment '供应商出库时间',
    storage_date           datetime comment '我司入库时间',
    deduction              double comment '不符合质量标准扣费',
    # 采购评分
    rank_info              text comment '评分信息',
    rank_person_id         bigint(20) comment '评价人ID',
    rank_person_name       varchar(64) comment '评价人名称',
    # 费用信息
    fee_info               text comment '费用信息',
    # 基础信息
    remark                 blob comment '备注',
    create_by              varchar(64) default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64) default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (purchase_order_id)
) engine = innodb
  auto_increment = 1000000 comment = '采购单表';
#-----------------------------------------------------------------------------------------------------------------------
# 融资协议----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_finance_agreement;
create table jiayuhua_finance_agreement
(
    finance_agreement_id bigint(20) not null auto_increment comment '协议ID',
    agreement_no         varchar(64) comment '融资协议号',
    company_id           bigint(20) comment '融资公司id',
    company_name         varchar(64) comment '融资公司名称',
    agreement_start_date datetime comment '协议开始时间',
    agreement_end_date   datetime comment '协议结束时间',
    fee_detail           text comment '融资费用信息',
    remark               blob comment '备注',
    create_by            varchar(64) default '' comment '创建者',
    create_time          datetime comment '创建时间',
    update_by            varchar(64) default '' comment '更新者',
    update_time          datetime comment '更新时间',
    primary key (finance_agreement_id)
) engine = innodb
  auto_increment = 1000000 comment = '融资协议表';
#-----------------------------------------------------------------------------------------------------------------------
# 采购单_融资协议关系表-----------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_rel_purchase_finance;
create table jiayuhua_rel_purchase_finance
(
    purchase_order_id    bigint(20) comment '采购单ID',
    finance_agreement_id bigint(20) comment '融资协议id',
    create_time          datetime comment '创建时间',
    primary key (purchase_order_id, finance_agreement_id)
) engine = innodb
  auto_increment = 1000000 comment = '采购单_融资协议关系表';
#-----------------------------------------------------------------------------------------------------------------------
# 仓储协议----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_storage_agreement;
create table jiayuhua_storage_agreement
(
    storage_agreement_id bigint(20) not null auto_increment comment '协议ID',
    company_id           bigint(20) comment '仓库公司id',
    company_name         varchar(64) comment '仓库名称',
    agreement_start_date datetime comment '协议开始时间',
    agreement_end_date   datetime comment '协议结束时间',
    cover_to_port        varchar(2) comment '包到港: 0-否;1-是',
    agreement_type       varchar(2) comment '协议类型: 0-租赁;1-周转',
    fee_detail           text comment '仓储协议费用信息',
    remark               blob comment '备注',
    create_by            varchar(64) default '' comment '创建者',
    create_time          datetime comment '创建时间',
    update_by            varchar(64) default '' comment '更新者',
    update_time          datetime comment '更新时间',
    primary key (storage_agreement_id)
) engine = innodb
  auto_increment = 1000000 comment = '仓储协议表';
#-----------------------------------------------------------------------------------------------------------------------
# 入库单-----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_storage_order;
create table jiayuhua_storage_order
(
    storage_order_id bigint(20) not null auto_increment comment '入库单ID',
    company_id       bigint(20) comment '仓库id',
    company_name     varchar(64) comment '仓库名称',
    product_id       bigint(20) comment '商品id',
    product_name     varchar(64) comment '商品名称',
    product_total    double comment '商品总量',
    storage_date     datetime comment '入库日期',
    order_status     varchar(8) comment '入库单状态:0-待入库;1-已入库;2-已出清',
    fee_info         text comment '费用信息',
    loss             double comment '损耗',
    remark           blob comment '备注',
    create_by        varchar(64) default '' comment '创建者',
    create_time      datetime comment '创建时间',
    update_by        varchar(64) default '' comment '更新者',
    update_time      datetime comment '更新时间',
    primary key (storage_order_id)
) engine = innodb
  auto_increment = 1000000 comment = '入库单表';
#-----------------------------------------------------------------------------------------------------------------------
# 出库单_入库单关系表-----------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_rel_outbound_storage;
create table jiayuhua_rel_outbound_storage
(
    storage_order_id  bigint(20) comment '入库单id',
    outbound_order_id bigint(20) comment '出库单id',
    product_count     double comment '产品数量',
    create_time       datetime comment '创建时间',
    primary key (storage_order_id, outbound_order_id)
) engine = innodb
  auto_increment = 1000000 comment = '出库单_入库单关系表';
#-----------------------------------------------------------------------------------------------------------------------
# 出库单-----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_outbound_order;
create table jiayuhua_outbound_order
(
    outbound_order_id bigint(20) not null auto_increment comment '出库单ID',
    company_id        bigint(20) comment '仓库id',
    company_name      varchar(64) comment '仓库名称',
    product_id        bigint(20) comment '商品id',
    product_name      varchar(64) comment '商品名称',
    product_total     double comment '商品总量',
    outbound_date     datetime comment '出库日期',
    order_status      varchar(8) comment '入库单状态:0-待入库;1-已入库;2-已出清',
    fee_info          text comment '费用信息',
    remark            blob comment '备注',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (outbound_order_id)
) engine = innodb
  auto_increment = 1000000 comment = '出库单表';
#-----------------------------------------------------------------------------------------------------------------------
# 磅单-------------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_pound;
create table jiayuhua_pound
(
    pound_id              bigint(20) not null auto_increment comment '磅单ID',
    container_id          bigint(20) comment '集装箱ID',
    container_no          varchar(64) comment '集装箱箱号',
    pound_no              varchar(64) comment '磅单编号',
    pound_container_count int         default 1 comment '磅重集装箱数量',
    pound_date            datetime comment '称重时间',
    pound_weight          double comment '磅重数量',
    pound_exception       varchar(64) comment '磅重异常',
    pound_type            varchar(8) comment '磅单类型: 0-库磅;1-港磅;',
    exception_status      varchar(8) comment '异常状态: 0-未处理;1-已处理',
    principal_id          bigint(20) comment '负责人id',
    principle_name        varchar(64) comment '负责人名称',
    remark                blob comment '备注',
    create_by             varchar(64) default '' comment '创建者',
    create_time           datetime comment '创建时间',
    update_by             varchar(64) default '' comment '更新者',
    update_time           datetime comment '更新时间',
    primary key (pound_id)
) engine = innodb
  auto_increment = 1000000 comment = '磅单表';
#-----------------------------------------------------------------------------------------------------------------------
# 质量-------------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_quality;
create table jiayuhua_quality
(
    quality_id   bigint(20) not null auto_increment comment '质量ID',
    container_id bigint(20) comment '集装箱id',
    container_no varchar(64) comment '集装箱编号',
    moisture     double comment '水分',
    test_weight  double comment '容重',
    mildew       double comment '霉变',
    toxin        varchar(512) comment '毒素',
    fee_info     text comment '费用信息',
    remark       blob comment '备注',
    create_by    varchar(64) default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64) default '' comment '更新者',
    update_time  datetime comment '更新时间',
    primary key (quality_id)
) engine = innodb
  auto_increment = 1000000 comment = '质量表';
#-----------------------------------------------------------------------------------------------------------------------
# 运输-------------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_transport;
create table jiayuhua_transport
(
    transport_id     bigint(20) not null auto_increment comment '运输ID',
    transport_type   varchar(8) comment '运输类型: 0-陆运;1-海运',
    transport_status varchar(8) comment '运输状态: 0-装货;1-运输;2-卸货',
    transport_no     varchar(64) comment '运输编号',
    start_point      varchar(64) comment '起点',
    end_point        varchar(64) comment '终点',
    company_id       bigint(20) comment '运输公司id',
    company_name     varchar(64) comment '运输公司名称',
    fee_info         text comment '费用信息',
    remark           blob comment '备注',
    create_by        varchar(64) default '' comment '创建者',
    create_time      datetime comment '创建时间',
    update_by        varchar(64) default '' comment '更新者',
    update_time      datetime comment '更新时间',
    primary key (transport_id)
) engine = innodb
  auto_increment = 1000000 comment = '陆运表';
#-----------------------------------------------------------------------------------------------------------------------
# 集装箱异常--------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_container_exception;
create table jiayuhua_container_exception
(
    container_exception_id bigint(20) not null auto_increment comment '集装箱异常ID',
    container_id           bigint(20) comment '集装箱id',
    container_no           varchar(64) comment '集装箱编号',
    exception_title        varchar(64) comment '异常说明',
    exception_status       varchar(8) comment '异常状态: 0-未处理;1-已处理;',
    remark                 blob comment '备注',
    create_by              varchar(64) default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64) default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (container_exception_id)
) engine = innodb
  auto_increment = 1000000 comment = '集装箱异常表';
#-----------------------------------------------------------------------------------------------------------------------
# 销售订单----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_sales_order;
create table jiayuhua_sales_order
(
    sales_order_id bigint(20) not null auto_increment comment '销售订单id',
    company_id     bigint(20) comment '销售客户id',
    company_name   varchar(64) comment '销售客户名称',
    order_status   varchar(8) comment '销售订单状态',
    fee_info       text comment '费用信息',
    sales_fee_info text comment '销售费用信息',
    rank_info      text comment '评分信息',
    remark         blob comment '备注',
    create_by      varchar(64) default '' comment '创建者',
    create_time    datetime comment '创建时间',
    update_by      varchar(64) default '' comment '更新者',
    update_time    datetime comment '更新时间',
    primary key (sales_order_id)
) engine = innodb
  auto_increment = 1000000 comment = '销售订单表';
#-----------------------------------------------------------------------------------------------------------------------
# 我司收款账户-------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_receive_account;
create table jiayuhua_receive_account
(
    receive_account_id bigint(20) not null auto_increment comment '收款账户ID',
    account            varchar(64) comment '收款账户',
    account_name       varchar(64) comment '账户名称',
    full_name          varchar(128) comment '账户全称',
    open_bank          varchar(128) comment '开户行',
    amount             double comment '当前金额',
    remark             blob comment '备注',
    create_by          varchar(64) default '' comment '创建者',
    create_time        datetime comment '创建时间',
    update_by          varchar(64) default '' comment '更新者',
    update_time        datetime comment '更新时间',
    primary key (receive_account_id)
) engine = innodb
  auto_increment = 1000000 comment = '我司收款账户表';
#-----------------------------------------------------------------------------------------------------------------------
# 账户明细----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_account_detail;
create table jiayuhua_account_detail
(
    account_detail_id bigint(20) not null auto_increment comment '账户明细ID',
    payment_account   varchar(64) comment '付款账户',
    payment_name      varchar(64) comment '付款账户名称',
    receive_account   varchar(64) comment '收款账户',
    receive_name      varchar(64) comment '收款账户名称',
    amount            double      default 0.0 comment '金额',
    remark            blob comment '备注',
    create_by         varchar(64) default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64) default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (account_detail_id)
) engine = innodb
  auto_increment = 1000000 comment = '账户明细表';
#-----------------------------------------------------------------------------------------------------------------------
# 收款单-----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_receive_bill;
create table jiayuhua_receive_bill
(
    receive_bill_id bigint(20) not null auto_increment comment '收款单ID',
    origin_id       bigint(20) comment '来源id',
    origin_name     varchar(64) comment '来源名称',
    company_id      bigint(20) comment '收款公司id',
    company_name    varchar(64) comment '收款公司名称',
    total_amount    double      default 0.0 comment '总金额',
    receive_amount  double      default 0.0 comment '已收款金额',
    bill_status     varchar(2) comment '发票状态: 0-未开票;1-已开票',
    bill_date       datetime comment '开票日期',
    end_date        datetime comment '收款截止日期',
    remark          blob comment '备注',
    create_by       varchar(64) default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64) default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (receive_bill_id)
) engine = innodb
  auto_increment = 1000000 comment = '收款单表';
#-----------------------------------------------------------------------------------------------------------------------
# 付款单-----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_payment_bill;
create table jiayuhua_payment_bill
(
    payment_bill_id bigint(20) not null auto_increment comment '收款单ID',
    company_id      bigint(20) comment '付款公司id',
    company_name    varchar(64) comment '付款公司名称',
    payment_type    varchar(2) comment '付款类型: 0-采购费用;1-仓库租金;2-入库费用;3-出库费用;4-陆运费用;5-海运费用;6-代订费用;7-港口费用',
    origin_id       bigint(20) comment '来源id',
    origin_name     varchar(64) comment '来源名称',
    total_amount    double      default 0.0 comment '总金额',
    receive_amount  double      default 0.0 comment '已付款金额',
    bill_status     varchar(2) comment '发票状态: 0-未开票;1-已开票',
    bill_date       datetime comment '开票日期',
    end_date        datetime comment '付款截止日期',
    remark          blob comment '备注',
    create_by       varchar(64) default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64) default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (payment_bill_id)
) engine = innodb
  auto_increment = 1000000 comment = '付款单表';
#-----------------------------------------------------------------------------------------------------------------------
# 管理费用----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_manage_fee;
create table jiayuhua_manage_fee
(
    manage_fee_id   bigint(20) not null auto_increment comment '管理费用ID',
    title           varchar(64) comment '费用名称',
    manage_fee_type varchar(2) comment '费用类型: 0-工资;1-报销',
    total_amount    double      default 0.0 comment '总金额',
    payment_amount  double      default 0.0 comment '实付金额',
    fee_date        datetime comment '费用日期',
    remark          blob comment '备注',
    create_by       varchar(64) default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64) default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (manage_fee_id)
) engine = innodb
  auto_increment = 1000000 comment = '管理费用表';
#-----------------------------------------------------------------------------------------------------------------------
# 税费表----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_tax_fee;
create table jiayuhua_tax_fee
(
    manage_fee_id   bigint(20) not null auto_increment comment '税费ID',
    title           varchar(64) comment '税费名称',
    manage_fee_type varchar(2) comment '费用类型: 0-企业所得税;1-增值税;2-印花税',
    total_amount    double      default 0.0 comment '总金额',
    payment_amount  double      default 0.0 comment '实付金额',
    fee_date        datetime comment '费用日期',
    remark          blob comment '备注',
    create_by       varchar(64) default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64) default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (manage_fee_id)
) engine = innodb
  auto_increment = 1000000 comment = '税费表';
#-----------------------------------------------------------------------------------------------------------------------
# 财务费用----------------------------------------------------------------------------------------------------------------
drop table if exists jiayuhua_finance_fee;
create table jiayuhua_finance_fee
(
    finance_fee_id   bigint(20) not null auto_increment comment '财务费用ID',
    title            varchar(64) comment '费用名称',
    finance_fee_type varchar(2) comment '费用类型: 0-利息;1-手续费;2-其他',
    account          varchar(64) comment '我司账户',
    account_name     varchar(64) comment '我司账户名称',
    total_amount     double      default 0.0 comment '总金额',
    payment_amount   double      default 0.0 comment '实付金额',
    fee_date         datetime comment '费用日期',
    remark           blob comment '备注',
    create_by        varchar(64) default '' comment '创建者',
    create_time      datetime comment '创建时间',
    update_by        varchar(64) default '' comment '更新者',
    update_time      datetime comment '更新时间',
    primary key (finance_fee_id)
) engine = innodb
  auto_increment = 1000000 comment = '财务费用表';
#-----------------------------------------------------------------------------------------------------------------------
