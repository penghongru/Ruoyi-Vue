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
-- 2、商品表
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
-- 3、店铺表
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
-- 3、店铺商品表
-- ----------------------------
drop table if exists ym_store_product;
create table ym_store_product
(
    id            bigint(20)  not null auto_increment comment '主键id',
    store_id      bigint(20)  not null comment '店铺id',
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
-- 3、供应商表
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