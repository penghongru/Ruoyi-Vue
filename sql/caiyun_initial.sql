-- ----------------------------
-- 8、订单产品表
-- ----------------------------
drop table if exists cy_order_product;
create table cy_order_product
(
    id           bigint(20)  not null auto_increment comment '编号',
    order_id     bigint(20)  not null comment '订单编号',
    product_id   bigint(20)  not null comment '产品编号',
    spec_modal varchar(512) not null default '' comment '规格模版',
    product_name varchar(64) not null default '' comment '产品名称',
    name         varchar(64) not null default '' comment '名称',
    settle       varchar(1024)        default '' comment '配置',
    price        double               default 0.0 comment '价格',
    unit_weight  double               default 0.0 comment '单重',
    count        double               default 0.0 comment '数量',
    weight       double               default 0.0 comment '重量',
    volume       double               default 0.0 comment '体积',
    total_amount double               default 0.0 comment '总价',
    create_by    varchar(64)          default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64)          default '' comment '更新者',
    update_time  datetime comment '更新时间',
    remark       varchar(500)         default null comment '备注',
    primary key (id)
) engine = innodb comment = '订单产品表';

-- ----------------------------
-- 7、订单表
-- ----------------------------
drop table if exists cy_order;
create table cy_order
(
    id                  bigint(20) not null auto_increment comment '编号',
    type                varchar(64)  default '' comment '订单类型',
    serial_number       varchar(64)  default '' comment '单号',
    customer_id         bigint(20) comment '客户编号',
    customer_name       varchar(64)  default '' comment '客户',
    phone               varchar(64)  default '' comment '电话',
    address             varchar(256) default '' comment '地址',
    business_id         bigint(20) comment '业务员编号',
    business_name       varchar(64)  default '' comment '业务员',
    order_people        varchar(64)  default '' comment '下单人',
    order_date          datetime comment '下单日期',
    delivery_date       datetime comment '出货日期',
    install_date        datetime comment '安装日期',
    payment_certificate longtext comment '付款凭证',
    trans_fee           double       default 0.0 comment '运费',
    install_fee         double       default 0.0 comment '安装费',
    tax                 double       default 0.0 comment '税金',
    extra_fee           double       default 0.0 comment '其他费用',
    profit              double       default 0.0 comment '利润',
    total_amount        double       default 0.0 comment '合同总价',
    refund              varchar(64)  default '' comment '回单',
    delivery_method     varchar(64)  default '' comment '出货方式',
    weight              double       default 0.0 comment '重量',
    volume              double       default 0.0 comment '体积',
    shelves_type        varchar(64)  default '' comment '货架类型',
    status              varchar(64)  default '' comment '订单状态',
    remark              longtext comment '备注',
    create_by           varchar(64)  default '' comment '创建者',
    create_time         datetime comment '创建时间',
    update_by           varchar(64)  default '' comment '更新者',
    update_time         datetime comment '更新时间',
    primary key (id)
) engine = innodb comment = '订单表';

-- ----------------------------
-- 6、客户回访表
-- ----------------------------
drop table if exists cy_customer_refund;
create table cy_customer_refund
(
    id            bigint(20) not null auto_increment comment '编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64)  default '' comment '客户名称',
    refund_date   datetime comment '售后时间',
    title         varchar(64)  default '' comment '标题',
    content       longtext comment '售后内容',
    charge_id     bigint(20) comment '负责人编号',
    charge_name   varchar(64)  default '' comment '负责人',
    status        varchar(64)  default '' comment '状态',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    remark        varchar(500) default null comment '备注',
    primary key (id)
) engine = innodb comment = '客户回访表';

-- ----------------------------
-- 5、客户售后表
-- ----------------------------
drop table if exists cy_customer_after;
create table cy_customer_after
(
    id            bigint(20) not null auto_increment comment '编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64)  default '' comment '客户名称',
    after_date    datetime comment '售后时间',
    title         varchar(64)  default '' comment '标题',
    content       longtext comment '售后内容',
    charge_id     bigint(20) comment '负责人编号',
    charge_name   varchar(64)  default '' comment '负责人',
    status        varchar(64)  default '' comment '状态',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    remark        varchar(500) default null comment '备注',
    primary key (id)
) engine = innodb comment = '客户售后表';

-- ----------------------------
-- 4、客户跟进表
-- ----------------------------
drop table if exists cy_customer_follow;
create table cy_customer_follow
(
    id            bigint(20) not null auto_increment comment '编号',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64)  default '' comment '客户名称',
    follow_date   datetime comment '跟进时间',
    title         varchar(64)  default '' comment '标题',
    content       longtext comment '跟进内容',
    charge_id     bigint(20) comment '负责人编号',
    charge_name   varchar(64)  default '' comment '负责人',
    status        varchar(64)  default '' comment '状态',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    remark        varchar(500) default null comment '备注',
    primary key (id)
) engine = innodb comment = '客户跟进表';

-- ----------------------------
-- 3、客户表
-- ----------------------------
drop table if exists cy_customer;
create table cy_customer
(
    id            bigint(20) not null auto_increment comment '编号',
    name          varchar(64)  default '' comment '名称',
    phone         varchar(64)  default '' comment '电话',
    address       varchar(512) default '' comment '地址',
    product_id    bigint(20) comment '咨询产品编号',
    product_name  varchar(64)  default '' comment '咨询产品',
    store_name    varchar(64)  default '' comment '店铺',
    wang_name     varchar(64)  default '' comment '旺旺',
    order_no      varchar(64)  default '' comment '单号',
    deal_status   varchar(64)  default '' comment '交易状态',
    status_remark varchar(64)  default '' comment '备注',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    remark        varchar(500) default null comment '备注',
    primary key (id)
) engine = innodb comment = '客户表';

-- ----------------------------
-- 2、产品规格表
-- ----------------------------
drop table if exists cy_product_spec;
create table cy_product_spec
(
    id           bigint(20)  not null auto_increment comment '编号',
    product_id   bigint(20)  not null comment '产品编号',
    product_name varchar(64) not null default '' comment '产品名称',
    name         varchar(64) not null default '' comment '名称',
    settle       varchar(1024)        default '' comment '配置',
    price        double               default 0.0 comment '价格',
    unit_weight  double               default 0.0 comment '单重',
    create_by    varchar(64)          default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64)          default '' comment '更新者',
    update_time  datetime comment '更新时间',
    remark       varchar(500)         default null comment '备注',
    primary key (id)
) engine = innodb comment = '产品规格表';

-- ----------------------------
-- 1、产品表
-- ----------------------------
drop table if exists cy_product;
create table cy_product
(
    id                bigint(20)   not null auto_increment comment '编号',
    name              varchar(64)  not null default '' comment '名称',
    spec_modal        varchar(512) not null default '' comment '规格模版',
    operation_formula varchar(1024)         default '' comment '运算公式',
    create_by         varchar(64)           default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)           default '' comment '更新者',
    update_time       datetime comment '更新时间',
    remark            varchar(500)          default null comment '备注',
    primary key (id)
) engine = innodb comment = '产品表';
