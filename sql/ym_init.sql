-- ----------------------------
-- 1、商品类别表
-- ----------------------------
drop table if exists ym_product_type;
create table ym_product_type
(
    id          bigint(20) not null auto_increment comment '主键id',
    name        varchar(64) default '' comment '类型名称',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '商品类别表';

-- ----------------------------
-- 2、商品分类表
-- ----------------------------
drop table if exists ym_product_category;
create table ym_product_category
(
    id          bigint(20) not null auto_increment comment '主键id',
    name        varchar(64) default '' comment '分类名称',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '商品分类表';

-- ----------------------------
-- 3、商品表
-- ----------------------------
drop table if exists ym_product;
create table ym_product
(
    id            bigint(20)  not null auto_increment comment '主键id',
    store_sku     varchar(64) not null default '' comment '店铺SKU',
    sku           varchar(64) not null default '' comment 'sku',
    product_no    varchar(64) not null default '' comment '商品编号',
    jan           varchar(64) not null default '' comment '正规JAN',
    unit_price    double               default 0.0 comment '单价',
    year          varchar(64)          default '' comment '年份',
    type_id       bigint(20) comment '类别id',
    type_name     varchar(64) comment '类别名称',
    category_id   bigint(20) comment '分类id',
    category_name varchar(64) comment '分类名称',
    img           longtext comment '图片',
    remark        varchar(500)         default '' comment '备注',
    create_by     varchar(64)          default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)          default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '商品表';

-- ----------------------------
-- 4、店铺表
-- ----------------------------
drop table if exists ym_store;
create table ym_store
(
    id              bigint(20)   not null auto_increment comment '主键id',
    name            varchar(64)  not null default '' comment '店名',
    address         varchar(200) not null default '' comment '地址',
    contract_person varchar(64)           default '' comment '联系人',
    contract_phone  varchar(64)           default '' comment '联系人电话',
    type            varchar(4)            default '' comment '类型',
    remark          varchar(500)          default '' comment '备注',
    create_by       varchar(64)           default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64)           default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '店铺表';

-- ----------------------------
-- 5、店铺商品表
-- ----------------------------
drop table if exists ym_store_product;
create table ym_store_product
(
    id            bigint(20)  not null auto_increment comment '主键id',
    store_id      bigint(20)  not null comment '店铺id',
    product_id bigint(20) not null comment '商品id',
    store_sku     varchar(64) not null default '' comment '店铺SKU',
    sku           varchar(64) not null default '' comment 'sku',
    product_no    varchar(64) not null default '' comment '商品编号',
    jan           varchar(64) not null default '' comment '正规JAN',
    unit_price    double               default 0.0 comment '单价',
    year          varchar(64)          default '' comment '年份',
    type_id       bigint(20) comment '类别id',
    type_name     varchar(64) comment '类别名称',
    category_id   bigint(20) comment '分类id',
    category_name varchar(64) comment '分类名称',
    img           longtext comment '图片',
    create_by     varchar(64)          default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)          default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '店铺商品表';

-- ----------------------------
-- 6、供应商表
-- ----------------------------
drop table if exists ym_supplier;
create table ym_supplier
(
    id              bigint(20)   not null auto_increment comment '主键id',
    name            varchar(64)  not null default '' comment '名称',
    address         varchar(200) not null default '' comment '地址',
    contract_person varchar(64)           default '' comment '联系人',
    contract_phone  varchar(64)           default '' comment '联系人电话',
    remark          varchar(500)          default '' comment '备注',
    create_by       varchar(64)           default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64)           default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '供应商表';

-- ----------------------------
-- 7、订单表
-- ----------------------------
drop table if exists ym_order;
create table ym_order
(
    id            bigint(20) not null auto_increment comment '主键id',
    order_date    datetime comment '订单日期',
    order_no      varchar(64)  default '' comment '单号',
    delivery_date datetime comment '交货日期',
    store_id      bigint(20) comment '店铺id',
    store_name    varchar(64) comment '店铺名称',
    response_id   bigint(20) comment '负责人id',
    response_name varchar(64) comment '负责人名称',
    type          varchar(4)   default '' comment '订单类型',
    status        varchar(4)   default '' comment '状态',
    remark        varchar(500) default '' comment '备注',
    create_by     varchar(64)  default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)  default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '订单表';

-- ----------------------------
-- 8、订单详情表
-- ----------------------------
drop table if exists ym_order_detail;
create table ym_order_detail
(
    id            bigint(20)  not null auto_increment comment '主键id',
    order_id      bigint(20)  not null comment '订单id',
    product_id    bigint(20) not null comment '商品id',
    store_sku     varchar(64) not null default '' comment '店铺SKU',
    sku           varchar(64) not null default '' comment 'sku',
    product_no    varchar(64) not null default '' comment '商品编号',
    jan           varchar(64) not null default '' comment '正规JAN',
    unit_price    double               default 0.0 comment '单价',
    year          varchar(64)          default '' comment '年份',
    type_id       bigint(20) comment '类别id',
    type_name     varchar(64) comment '类别名称',
    category_id   bigint(20) comment '分类id',
    category_name varchar(64) comment '分类名称',
    img           longtext comment '图片',
    count         double               default 0.0 comment '数量',
    pre_out_count double default 0.0 comment '待出库数量',
    status        varchar(4)           default '' comment '状态',
    create_by     varchar(64)          default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)          default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '订单详情表';

-- ----------------------------
-- 9、订单冲销表
-- ----------------------------
drop table if exists ym_order_write_off;
create table ym_order_write_off
(
    id             bigint(20)  not null auto_increment comment '主键id',
    order_id       bigint(20)  not null comment '订单id',
    order_no       varchar(64) not null default '' comment '订单编号',
    write_off_date datetime    not null comment '冲销日期',
    product_id bigint(20) not null comment '商品id',
    store_sku      varchar(64) not null default '' comment '店铺SKU',
    sku            varchar(64) not null default '' comment 'sku',
    product_no     varchar(64) not null default '' comment '商品编号',
    jan            varchar(64) not null default '' comment '正规JAN',
    unit_price     double               default 0.0 comment '单价',
    year           varchar(64)          default '' comment '年份',
    type_id        bigint(20) comment '类别id',
    type_name      varchar(64) comment '类别名称',
    category_id    bigint(20) comment '分类id',
    category_name  varchar(64) comment '分类名称',
    img            longtext comment '图片',
    count          double      not null default 0.0 comment '冲销数量',
    remark         varchar(500)         default '' comment '备注',
    create_by      varchar(64)          default '' comment '创建者',
    create_time    datetime comment '创建时间',
    update_by      varchar(64)          default '' comment '更新者',
    update_time    datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '订单冲销表';

-- ----------------------------
-- 10、采购单表
-- ----------------------------
drop table if exists ym_purchase;
create table ym_purchase
(
    id             bigint(20)  not null auto_increment comment '主键id',
    purchase_date  datetime    not null comment '采购日期',
    purchase_order varchar(64) not null default '' comment '采购单号',
    supplier_id    bigint(20)  not null comment '供应商id',
    supplier_name  varchar(64) not null default '' comment '供应商名称',
    status         varchar(4)           default '' comment '状态',
    remark         varchar(500)         default '' comment '备注',
    create_by      varchar(64)          default '' comment '创建者',
    create_time    datetime comment '创建时间',
    update_by      varchar(64)          default '' comment '更新者',
    update_time    datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购单表';

-- ----------------------------
-- 11、采购单详情表
-- ----------------------------
drop table if exists ym_purchase_detail;
create table ym_purchase_detail
(
    id            bigint(20)  not null auto_increment comment '主键id',
    purchase_id   bigint(20)  not null comment '采购单id',
    purchase_no   varchar(64) not null default '' comment '采购单号',
    count         double      not null default 0.0 comment '数量',
    pre_in_count double default 0.0 comment '待入库数量',
    total_price   double      not null default 0.0 comment '总价',
    delivery_date datetime    not null comment '交货日期',
    status        varchar(4)           default '' comment '状态',
    product_id   bigint(20) not null comment '商品id',
    store_sku     varchar(64) not null default '' comment '店铺SKU',
    sku           varchar(64) not null default '' comment 'sku',
    product_no    varchar(64) not null default '' comment '商品编号',
    jan           varchar(64) not null default '' comment '正规JAN',
    unit_price    double               default 0.0 comment '单价',
    year          varchar(64)          default '' comment '年份',
    type_id       bigint(20) comment '类别id',
    type_name     varchar(64) comment '类别名称',
    category_id   bigint(20) comment '分类id',
    category_name varchar(64) comment '分类名称',
    img           longtext comment '图片',
    create_by     varchar(64)          default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)          default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购单详情表';

-- ----------------------------
-- 12、采购冲销表
-- ----------------------------
drop table if exists ym_purchase_write_off;
create table ym_purchase_write_off
(
    id             bigint(20)  not null auto_increment comment '主键id',
    purchase_id    bigint(20)  not null comment '采购单id',
    purchase_no    varchar(64) not null default '' comment '采购单号',
    write_off_date datetime    not null comment '冲销日期',
    product_id bigint(20) not null comment '商品id',
    store_sku      varchar(64) not null default '' comment '店铺SKU',
    sku            varchar(64) not null default '' comment 'sku',
    product_no     varchar(64) not null default '' comment '商品编号',
    jan            varchar(64) not null default '' comment '正规JAN',
    unit_price     double               default 0.0 comment '单价',
    year           varchar(64)          default '' comment '年份',
    type_id        bigint(20) comment '类别id',
    type_name      varchar(64) comment '类别名称',
    category_id    bigint(20) comment '分类id',
    category_name  varchar(64) comment '分类名称',
    img            longtext comment '图片',
    count          double      not null default 0.0 comment '冲销数量',
    remark         varchar(500)         default '' comment '备注',
    create_by      varchar(64)          default '' comment '创建者',
    create_time    datetime comment '创建时间',
    update_by      varchar(64)          default '' comment '更新者',
    update_time    datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '采购冲销表';

-- ----------------------------
-- 13、配货设置表
-- ----------------------------
drop table if exists ym_distribution_settle;
create table ym_distribution_settle
(
    id          bigint(20) not null auto_increment comment '主键id',
    start_day   double     not null default 0.0 comment '订单开始天数',
    end_day     double     not null default 0.0 comment '订单结束天数',
    method      varchar(4) not null default '' comment '配货方式',
    remark      varchar(500)        default '' comment '备注',
    create_by   varchar(64)         default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)         default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '配货设置表';

-- ----------------------------
-- 14、仓库表
-- ----------------------------
drop table if exists ym_storehouse;
create table ym_storehouse
(
    id              bigint(20)   not null auto_increment comment '主键id',
    name            varchar(64)  not null default '' comment '名称',
    address         varchar(200) not null default '' comment '地址',
    contract_person varchar(64)           default '' comment '联系人',
    contract_phone  varchar(64)           default '' comment '联系人电话',
    remark          varchar(500)          default '' comment '备注',
    create_by       varchar(64)           default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64)           default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '仓库表';

-- ----------------------------
-- 15、库存表
-- ----------------------------
drop table if exists ym_storehouse_stock;
create table ym_storehouse_stock
(
    id            bigint(20)  not null auto_increment comment '主键id',
    storehouse_id bigint(20)  not null comment '仓库id',
    product_id    bigint(20)  not null comment '商品id',
    store_sku     varchar(64) not null default '' comment '店铺SKU',
    sku           varchar(64) not null default '' comment 'sku',
    product_no    varchar(64) not null default '' comment '商品编号',
    jan           varchar(64) not null default '' comment '正规JAN',
    unit_price    double               default 0.0 comment '单价',
    year          varchar(64)          default '' comment '年份',
    type_id       bigint(20) comment '类别id',
    type_name     varchar(64) comment '类别名称',
    category_id   bigint(20) comment '分类id',
    category_name varchar(64) comment '分类名称',
    img           longtext comment '图片',
    count         double               default 0.0 comment '数量',
    remark        varchar(500)         default '' comment '备注',
    create_by     varchar(64)          default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)          default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '库存表';

-- ----------------------------
-- 16、配货表
-- ----------------------------
drop table if exists ym_distribution;
create table ym_distribution
(
    id                bigint(20)  not null auto_increment comment '主键id',
    distribution_date datetime not null comment '配货日期',
    storehouse_id     bigint(20)  not null comment '仓库id',
    storehouse_name   varchar(64)          default '' comment '仓库名称',
    order_id          bigint(20)  not null comment '订单id',
    order_no          varchar(64) not null default '' comment '订单编号',
    distribution_type varchar(4)  not null default '' comment '配货方式',
    response_id       bigint(20)  not null comment '负责人id',
    response_name     varchar(64) not null default '' comment '负责人名称',
    product_id        bigint(20)  not null comment '商品id',
    store_sku         varchar(64) not null default '' comment '店铺SKU',
    sku               varchar(64) not null default '' comment 'sku',
    product_no        varchar(64) not null default '' comment '商品编号',
    jan               varchar(64) not null default '' comment '正规JAN',
    unit_price        double               default 0.0 comment '单价',
    year              varchar(64)          default '' comment '年份',
    type_id           bigint(20) comment '类别id',
    type_name         varchar(64) comment '类别名称',
    category_id       bigint(20) comment '分类id',
    category_name     varchar(64) comment '分类名称',
    img               longtext comment '图片',
    count             double      not null default 0.0 comment '数量',
    remark            varchar(500)         default '' comment '备注',
    create_by         varchar(64)          default '' comment '创建者',
    create_time       datetime comment '创建时间',
    update_by         varchar(64)          default '' comment '更新者',
    update_time       datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '配货表';

-- ----------------------------
-- 17、入库表
-- ----------------------------
drop table if exists ym_storage;
create table ym_storage
(
    id              bigint(20)  not null auto_increment comment '主键id',
    storage_no      varchar(64) not null default '' comment '入库单号',
    storehouse_id   bigint(20)  not null comment '仓库id',
    storehouse_name varchar(64) not null default '' comment '仓库名称',
    response_id     bigint(20)  not null comment '负责人id',
    response_name   varchar(64) not null default '' comment '负责人名称',
    supplier_id     bigint(20)  not null comment '供应商id',
    supplier_name   varchar(64) not null default '' comment '供应商名称',
    storage_date    datetime    not null comment '入库日期',
    remark          varchar(500)         default '' comment '备注',
    create_by       varchar(64)          default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64)          default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '入库表';

-- ----------------------------
-- 18、入库详情表
-- ----------------------------
drop table if exists ym_storage_detail;
create table ym_storage_detail
(
    id            bigint(20)  not null auto_increment comment '主键id',
    storage_id    bigint(20)  not null comment '入库id',
    product_id    bigint(20)  not null comment '商品id',
    store_sku     varchar(64) not null default '' comment '店铺SKU',
    sku           varchar(64) not null default '' comment 'sku',
    product_no    varchar(64) not null default '' comment '商品编号',
    jan           varchar(64) not null default '' comment '正规JAN',
    unit_price    double               default 0.0 comment '单价',
    year          varchar(64)          default '' comment '年份',
    type_id       bigint(20) comment '类别id',
    type_name     varchar(64) comment '类别名称',
    category_id   bigint(20) comment '分类id',
    category_name varchar(64) comment '分类名称',
    img           longtext comment '图片',
    count         double      not null default 0.0 comment '数量',
    remark        varchar(500)         default '' comment '备注',
    create_by     varchar(64)          default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)          default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '入库详情表';

-- ----------------------------
-- 19、出库表
-- ----------------------------
drop table if exists ym_outbound;
create table ym_outbound
(
    id              bigint(20)  not null auto_increment comment '主键id',
    outbound_no     varchar(64) not null default '' comment '出库单号',
    package_no      varchar(64)          default '' comment '箱号',
    weight          varchar(64)          default '' comment '重量',
    delivery_type   varchar(4)  not null default '' comment '发货方式',
    storehouse_id   bigint(20)  not null comment '仓库id',
    storehouse_name varchar(64) not null default '' comment '仓库名称',
    response_id     bigint(20)  not null comment '负责人id',
    response_name   varchar(64) not null default '' comment '负责人名称',
    store_id        bigint(20)  not null comment '店铺id',
    store_name      varchar(64) not null default '' comment '店铺名称',
    outbound_date   datetime    not null comment '出库日期',
    remark          varchar(500)         default '' comment '备注',
    create_by       varchar(64)          default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64)          default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '出库表';

-- ----------------------------
-- 20、入库详情表
-- ----------------------------
drop table if exists ym_outbound_detail;
create table ym_outbound_detail
(
    id            bigint(20)  not null auto_increment comment '主键id',
    outbound_id   bigint(20)  not null comment '出库id',
    product_id    bigint(20)  not null comment '商品id',
    store_sku     varchar(64) not null default '' comment '店铺SKU',
    sku           varchar(64) not null default '' comment 'sku',
    product_no    varchar(64) not null default '' comment '商品编号',
    jan           varchar(64) not null default '' comment '正规JAN',
    unit_price    double               default 0.0 comment '单价',
    year          varchar(64)          default '' comment '年份',
    type_id       bigint(20) comment '类别id',
    type_name     varchar(64) comment '类别名称',
    category_id   bigint(20) comment '分类id',
    category_name varchar(64) comment '分类名称',
    img           longtext comment '图片',
    count         double      not null default 0.0 comment '数量',
    remark        varchar(500)         default '' comment '备注',
    create_by     varchar(64)          default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)          default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '入库详情表';

-- ----------------------------
-- 21、装箱表
-- ----------------------------
drop table if exists ym_packing;
create table ym_packing
(
    id              bigint(20)  not null auto_increment comment '主键id',
    packing_no      varchar(64) not null default '' comment '出库单号',
    package_no      varchar(64)          default '' comment '箱号',
    weight          varchar(64)          default '' comment '重量',
    delivery_type   varchar(4)  not null default '' comment '发货方式',
    storehouse_id   bigint(20)  not null comment '仓库id',
    storehouse_name varchar(64) not null default '' comment '仓库名称',
    response_id     bigint(20)  not null comment '负责人id',
    response_name   varchar(64) not null default '' comment '负责人名称',
    store_id        bigint(20)  not null comment '店铺id',
    store_name      varchar(64) not null default '' comment '店铺名称',
    outbound_date   datetime    not null comment '出库日期',
    status          varchar(4)           default '' comment '状态',
    remark          varchar(500)         default '' comment '备注',
    create_by       varchar(64)          default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64)          default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '装箱表';

-- ----------------------------
-- 22、装箱详情表
-- ----------------------------
drop table if exists ym_packing_detail;
create table ym_packing_detail
(
    id            bigint(20)  not null auto_increment comment '主键id',
    packing_id    bigint(20)  not null comment '装箱id',
    product_id    bigint(20)  not null comment '商品id',
    store_sku     varchar(64) not null default '' comment '店铺SKU',
    sku           varchar(64) not null default '' comment 'sku',
    product_no    varchar(64) not null default '' comment '商品编号',
    jan           varchar(64) not null default '' comment '正规JAN',
    unit_price    double               default 0.0 comment '单价',
    year          varchar(64)          default '' comment '年份',
    type_id       bigint(20) comment '类别id',
    type_name     varchar(64) comment '类别名称',
    category_id   bigint(20) comment '分类id',
    category_name varchar(64) comment '分类名称',
    img           longtext comment '图片',
    count         double      not null default 0.0 comment '数量',
    remark        varchar(500)         default '' comment '备注',
    create_by     varchar(64)          default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)          default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '装箱详情表';

-- ----------------------------
-- 23、退货表
-- ----------------------------
drop table if exists ym_returned;
create table ym_returned
(
    id              bigint(20)  not null auto_increment comment '主键id',
    returned_no     varchar(64) not null default '' comment '退货单号',
    storehouse_id   bigint(20)  not null comment '仓库id',
    storehouse_name varchar(64) not null default '' comment '仓库名称',
    response_id     bigint(20)  not null comment '负责人id',
    response_name   varchar(64) not null default '' comment '负责人名称',
    supplier_id     bigint(20)  not null comment '供应商id',
    supplier_name   varchar(64) not null default '' comment '供应商名称',
    returned_date   datetime    not null comment '退货日期',
    remark          varchar(500)         default '' comment '备注',
    create_by       varchar(64)          default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64)          default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '退货表';

-- ----------------------------
-- 24、退货详情表
-- ----------------------------
drop table if exists ym_returned_detail;
create table ym_returned_detail
(
    id            bigint(20)  not null auto_increment comment '主键id',
    returned_id   bigint(20)  not null comment '退货id',
    product_id    bigint(20)  not null comment '商品id',
    store_sku     varchar(64) not null default '' comment '店铺SKU',
    sku           varchar(64) not null default '' comment 'sku',
    product_no    varchar(64) not null default '' comment '商品编号',
    jan           varchar(64) not null default '' comment '正规JAN',
    unit_price    double               default 0.0 comment '单价',
    year          varchar(64)          default '' comment '年份',
    type_id       bigint(20) comment '类别id',
    type_name     varchar(64) comment '类别名称',
    category_id   bigint(20) comment '分类id',
    category_name varchar(64) comment '分类名称',
    img           longtext comment '图片',
    count         double      not null default 0.0 comment '数量',
    remark        varchar(500)         default '' comment '备注',
    create_by     varchar(64)          default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64)          default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 200 comment = '退货详情表';